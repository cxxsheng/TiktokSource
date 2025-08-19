package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRelatedCardFitPadExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RelatedSearchSmallCardViewHolder;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.RsExtraInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.abtest.experiment.DoubleColumnRSOptExperiment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ygm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884890Ygm extends MixBaseViewHolderCard {
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    public final void LJLJJL(final SearchMixFeed mixFeed) {
        boolean z;
        String hideWords;
        List<RelatedSearchWordItem> listSubList;
        LinearLayout linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        RsExtraInfo rsExtraInfo;
        RecyclerView.ViewHolder holder = getHolder();
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RelatedSearchSmallCardViewHolder");
        final RelatedSearchSmallCardViewHolder relatedSearchSmallCardViewHolder = (RelatedSearchSmallCardViewHolder) holder;
        Intrinsics.checkNotNull(mixFeed);
        SearchResultParam searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(LJJLJ());
        relatedSearchSmallCardViewHolder.getClass();
        Intrinsics.checkNotNullParameter(mixFeed, "mixFeed");
        relatedSearchSmallCardViewHolder.h = mixFeed;
        if (mixFeed.getDoubleColumnLayoutType() == 3) {
            z = true;
        } else {
            z = false;
        }
        relatedSearchSmallCardViewHolder.u = z;
        relatedSearchSmallCardViewHolder.i = mixFeed.getRecommendWordMob();
        relatedSearchSmallCardViewHolder.k = relatedSearchSmallCardViewHolder.j;
        relatedSearchSmallCardViewHolder.j = searchResultParamLJIIIZ;
        String imprId = null;
        if (SearchRelatedCardFitPadExperiment.LIZ() && C1211300hW9.LIZLLL()) {
            relatedSearchSmallCardViewHolder.f9446t = null;
        }
        int i = RelatedSearchSmallCardViewHolder.x;
        if (!C884900Ygn.LIZ(mixFeed)) {
            relatedSearchSmallCardViewHolder.x2();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check data failed, rs small card won't show, imprId = ");
            LogPbBean lobPb = mixFeed.getLobPb();
            if (lobPb != null) {
                imprId = lobPb.getImprId();
            }
            sb.append(imprId);
            C1181130gjU.LIZJ("RelatedSearchSmallCardViewHolder", StringBuilderCache.release(sb));
            return;
        }
        Data data = mixFeed.getData();
        if (data != null && (rsExtraInfo = data.getRsExtraInfo()) != null) {
            hideWords = rsExtraInfo.getHideWords();
        } else {
            hideWords = null;
        }
        if (Intrinsics.areEqual(hideWords, ProfileManager.VERSION)) {
            relatedSearchSmallCardViewHolder.x2();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("is masked type, rs small card won't show, imprId = ");
            LogPbBean lobPb2 = mixFeed.getLobPb();
            if (lobPb2 != null) {
                imprId = lobPb2.getImprId();
            }
            sb2.append(imprId);
            C1181130gjU.LIZJ("RelatedSearchSmallCardViewHolder", StringBuilderCache.release(sb2));
            return;
        }
        if (!relatedSearchSmallCardViewHolder.u) {
            IMExtKt.setHeight(relatedSearchSmallCardViewHolder.itemView, relatedSearchSmallCardViewHolder.t2(relatedSearchSmallCardViewHolder.u2(null)));
        }
        List<RelatedSearchWordItem> relatedWordList = mixFeed.getRelatedWordList();
        if (relatedWordList != null) {
            listSubList = relatedWordList.subList(0, DoubleColumnRSOptExperiment.LIZ());
        } else {
            listSubList = null;
        }
        relatedSearchSmallCardViewHolder.l = listSubList;
        if (listSubList == null) {
            return;
        }
        final int i2 = 0;
        for (Object obj : listSubList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final RelatedSearchWordItem relatedSearchWordItem = (RelatedSearchWordItem) obj;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(relatedSearchSmallCardViewHolder.n, i2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 == null) {
                Lazy lazy = SearchPerformanceHelper.LIZ;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d2c50, relatedSearchSmallCardViewHolder.n);
                IMExtKt.setHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, relatedSearchSmallCardViewHolder.v2(null));
                Integer numLIZLLL = DoubleColumnRSOptExperiment.LIZIZ().LIZLLL();
                if (numLIZLLL != null) {
                    int iIntValue = numLIZLLL.intValue();
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, R.id.wkw);
                    if (textView != null && Math.floor(relatedSearchSmallCardViewHolder.v2(null) / textView.getLineHeight()) >= iIntValue) {
                        textView.setMaxLines(iIntValue);
                    }
                }
                C864730XpM.LJII((int) C850710XIs.LIZIZ(8), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                relatedSearchSmallCardViewHolder.n.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, i2);
            }
            if (SearchRelatedCardFitPadExperiment.LIZ() && C1211300hW9.LIZLLL() && (linearLayout = relatedSearchSmallCardViewHolder.n) != null) {
                int childCount = linearLayout.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    LinearLayout linearLayout2 = relatedSearchSmallCardViewHolder.n;
                    if (linearLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i4)) != null) {
                        IMExtKt.setHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, relatedSearchSmallCardViewHolder.v2(null));
                    }
                }
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, R.id.wkw);
            if (textView2 != null) {
                textView2.setText(relatedSearchWordItem.getRelatedWord());
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, new AbstractC1070060dqL() { // from class: X.0gfa
                /* JADX WARN: Removed duplicated region for block: B:45:0x0600  */
                @Override // X.AbstractC1070060dqL
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL(android.view.MotionEvent r180, android.view.View r181) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 1593
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1178710gfa.LIZLLL(android.view.MotionEvent, android.view.View):void");
                }
            });
            i2 = i3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C884890Ygm(ViewGroup parent, CachalotContext cachalotContext) {
        super(cachalotContext, parent, null);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
        int i;
        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
        int i2 = RelatedSearchSmallCardViewHolder.x;
        ViewGroup parent = this.z;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Lazy lazy = SearchPerformanceHelper.LIZ;
        if (Intrinsics.areEqual(DoubleColumnRSOptExperiment.LIZIZ().LIZJ(), Boolean.TRUE)) {
            i = R.layout.__res_0x7f0d2c4f;
        } else {
            i = R.layout.__res_0x7f0d2c4e;
        }
        return new RelatedSearchSmallCardViewHolder(SearchPerformanceHelper.LIZJ(i, parent));
    }
}
