package X;

import android.content.Context;
import android.text.format.DateUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardCommonExperiment;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardDebugToastExperiment;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardFrequencyManager;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFriendsFeedCardCommonExperiment;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.DisableFamiliarFrequencyControlStrategy;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677020tdJ {
    public static final /* synthetic */ C1677020tdJ LIZ = new C1677020tdJ();

    public static CreationFeedCardFrequencyManager LIZ(final InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
        FeedParam feedParamP = feedContext.getFeedParamP();
        alienCardTemplateManager.getClass();
        if (AlienCardTemplateManager.LJIL(feedParamP)) {
            return new CreationFeedCardFrequencyManager(feedContext) { // from class: X.1CaA
                public final String LJ;

                @Override // com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardFrequencyManager
                public final String LJFF() {
                    return this.LJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(feedContext, C1350260l8H.LJ, CreationFeedCardCommonExperiment.LIZ);
                    Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                    this.LJ = "CreationCommonFeedCard";
                }
            };
        }
        if (Intrinsics.areEqual(feedContext.getFeedParamP().getEventType(), "homepage_familiar")) {
            return new CreationFeedCardFrequencyManager(feedContext) { // from class: X.1Ca9
                public final String LJ;

                @Override // com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardFrequencyManager
                public final String LJFF() {
                    return this.LJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(feedContext, C1332490kfc.LJ, CreationFriendsFeedCardCommonExperiment.LIZ);
                    Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                    this.LJ = "CreationFriendsFeedCard";
                }

                @Override // com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardFrequencyManager, X.InterfaceC1677010tdI
                public final int LIZ(List<? extends Aweme> list) {
                    boolean z;
                    int iIntValue;
                    if (list != null && !list.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        return -2;
                    }
                    if (!DisableFamiliarFrequencyControlStrategy.LIZ() && !this.LIZJ.LIZJ()) {
                        return -2;
                    }
                    if (CreationFeedCardFrequencyManager.LJI(list)) {
                        return 2;
                    }
                    if (CreationFeedCardFrequencyManager.LJII(list)) {
                        return 3;
                    }
                    CreationFeedCardFrequencyManager.LIZIZ(list);
                    String str = this.LJ;
                    Integer numLIZLLL = LIZLLL();
                    if (numLIZLLL != null) {
                        iIntValue = numLIZLLL.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    if (C500300Jcv.LIZ(iIntValue, str)) {
                        this.LIZJ.LJ();
                        return 4;
                    }
                    final Map<String, Object> mapLJ = LJ();
                    int iLJIJI = this.LIZLLL.LJIJI();
                    LJIIIZ(iLJIJI, mapLJ);
                    AlienCardTemplateManager.LIZ.LJ(BusinessIdModel.CREATION.getBusinessId(), iLJIJI, iLJIJI, this.LIZIZ, mapLJ, new InterfaceC1676680tcl() { // from class: X.1Ca2
                        @Override // X.InterfaceC1676680tcl
                        public final void LIZ(C1030540cob result) {
                            Aweme aweme;
                            FeedEventCardInfo feedEventCardInfo;
                            FeedCardTemplateInfo feedCardTemplateInfo;
                            String str2;
                            Intrinsics.checkNotNullParameter(result, "result");
                            LJIIJ(result.LIZIZ, 0, result.LIZ, mapLJ);
                            JSONObject jSONObject = null;
                            C2236831CZy c2236831CZy = new C2236831CZy(0, 0, null, 15);
                            int i = 1;
                            if (result.LIZ == 1) {
                                i = 0;
                            }
                            c2236831CZy.LIZ = i;
                            AlienCardFetchResponse alienCardFetchResponse = result.LIZJ;
                            if (alienCardFetchResponse != null) {
                                List<Aweme> awemeList = alienCardFetchResponse.getAwemeList();
                                if (awemeList != null && (aweme = awemeList.get(0)) != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str2 = feedCardTemplateInfo.serverData) != null) {
                                    jSONObject = new JSONObject(str2);
                                }
                                c2236831CZy.LIZLLL = jSONObject;
                            }
                            c2236831CZy.LIZIZ = result.LIZ;
                            String str3 = result.LIZIZ;
                            Intrinsics.checkNotNullParameter(str3, "<set-?>");
                            c2236831CZy.LIZJ = str3;
                            LJIIJJI(c2236831CZy);
                        }

                        @Override // X.InterfaceC1676680tcl
                        public final void LJIIIIZZ(C1030540cob result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            C2236941Ca9 c2236941Ca9 = this.LIZ;
                            Map<String, Object> map = mapLJ;
                            c2236941Ca9.LJIIJ(result.LIZIZ, 1, result.LIZ, map);
                            if (result.LIZ == 6) {
                                this.LIZ.LIZJ.LJ();
                                AbstractC2236911Ca6 abstractC2236911Ca6 = this.LIZ.LIZJ;
                                if (!DateUtils.isToday(abstractC2236911Ca6.LIZ())) {
                                    abstractC2236911Ca6.LIZIZ().storeInt("card_null_or_empty_count", 0);
                                }
                                abstractC2236911Ca6.LIZIZ().storeInt("card_null_or_empty_count", abstractC2236911Ca6.LIZIZ().getInt("card_null_or_empty_count", 0) + 1);
                                AbstractC2236911Ca6 abstractC2236911Ca62 = this.LIZ.LIZJ;
                                if (!DateUtils.isToday(abstractC2236911Ca62.LIZ())) {
                                    abstractC2236911Ca62.LIZIZ().storeInt("card_null_or_empty_count", 0);
                                }
                                int i = abstractC2236911Ca62.LIZIZ().getInt("card_null_or_empty_count", 0);
                                int iLJIJJ = this.LIZ.LIZLLL.LJIJJ();
                                if (i >= iLJIJJ) {
                                    LJIILJJIL(true, null);
                                    if (((Boolean) CreationFeedCardDebugToastExperiment.LIZIZ.getValue()).booleanValue()) {
                                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("促投稿卡片 above ");
                                        sb.append(iLJIJJ);
                                        sb.append(" times empty");
                                        DuxToast.showText(applicationContext, StringBuilderCache.release(sb));
                                    }
                                }
                            }
                            LJIIJJI(new C2236831CZy(1, result.LIZ, result.LIZIZ, 8));
                        }
                    }, null);
                    return -1;
                }
            };
        }
        return null;
    }
}
