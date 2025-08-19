package X;

import Y.ACListenerS7S0300000_6;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.FeedNewIAAClickFreeStatus;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.NewFeedNewIAAClickFree2BtnBottomActionDelegate$tryMoveToDoubleButton$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.NewFeedNewIAAClickFree2BtnBottomActionDelegate$tryMoveToSingleButton$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.experiment.IAAWithStandByPaidWayExperiment;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentUICombineType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.service.RecommendSeriesFlowVMService;
import com.ss.android.ugc.aweme.widget.CenterImageSpan;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0u0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691610u0q extends SeriesIaaBottomActionDelegate {
    public ViewModel LJIIL;
    public FeedNewIAAClickFreeStatus LJIILIIL;

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        super.LIZ();
        this.LJIILIIL = FeedNewIAAClickFreeStatus.NONE;
        this.LJIIL = null;
    }

    public final List<EntertainmentButtonInfo> LJJI() {
        EntertainmentUIConfig entertainmentUIConfig;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list;
        if (IAAWithStandByPaidWayExperiment.LIZ()) {
            Aweme aweme = this.LIZLLL;
            if (aweme != null && (entertainmentUIConfig2 = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig2.flowBottomButtons) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((EntertainmentButtonInfo) obj).combineType == EntertainmentUICombineType.DEFAULT_MODE.getValue()) {
                        arrayList.add(obj);
                    }
                }
                return CollectionsKt___CollectionsKt.toList(arrayList);
            }
            return null;
        }
        Aweme aweme2 = this.LIZLLL;
        if (aweme2 != null && (entertainmentUIConfig = aweme2.entertainmentUiConfig) != null) {
            return entertainmentUIConfig.flowBottomButtons;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILLIIL() {
        List<EntertainmentButtonInfo> listLJJI;
        EntertainmentButtonInfo entertainmentButtonInfo;
        LifecycleCoroutineScope lifecycleScope;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        EntertainmentButtonInfo entertainmentButtonInfo3;
        LifecycleCoroutineScope lifecycleScope2;
        if (C1692470u2E.LJFF(this.LIZLLL) && (listLJJI = LJJI()) != null && !listLJJI.isEmpty()) {
            FeedNewIAAClickFreeStatus feedNewIAAClickFreeStatus = this.LJIILIIL;
            FeedNewIAAClickFreeStatus feedNewIAAClickFreeStatus2 = FeedNewIAAClickFreeStatus.NONE;
            if (feedNewIAAClickFreeStatus != feedNewIAAClickFreeStatus2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryMoveToSingleButton: fail, currentUnlockStatus=");
                sb.append(this.LJIIIZ);
                ALog.i("NewFeedNewIAAClickFree2BtnBottomActionDelegate", StringBuilderCache.release(sb));
            } else {
                List<EntertainmentButtonInfo> listLJJI2 = LJJI();
                if (listLJJI2 != null && listLJJI2.size() == 1) {
                    this.LJIILIIL = FeedNewIAAClickFreeStatus.SINGLE_BUTTON;
                    LifecycleOwner lifecycleOwnerLJ = LJ();
                    if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new NewFeedNewIAAClickFree2BtnBottomActionDelegate$tryMoveToSingleButton$1(this, null), 3, null);
                    }
                    List<EntertainmentButtonInfo> listLJJI3 = LJJI();
                    if (listLJJI3 != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJI3)) != null) {
                        LJJIFFI(entertainmentButtonInfo, true);
                    }
                }
                PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIILIIL(this.LJ);
            }
            if (this.LJIILIIL != feedNewIAAClickFreeStatus2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryMoveToDoubleButton: fail, currentUnlockStatus=");
                sb2.append(this.LJIIIZ);
                ALog.i("NewFeedNewIAAClickFree2BtnBottomActionDelegate", StringBuilderCache.release(sb2));
            } else {
                List<EntertainmentButtonInfo> listLJJI4 = LJJI();
                if (listLJJI4 != null && listLJJI4.size() == 2) {
                    this.LJIILIIL = FeedNewIAAClickFreeStatus.DOUBLE_BUTTON;
                    LifecycleOwner lifecycleOwnerLJ2 = LJ();
                    if (lifecycleOwnerLJ2 != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ2)) != null) {
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new NewFeedNewIAAClickFree2BtnBottomActionDelegate$tryMoveToDoubleButton$1(this, null), 3, null);
                    }
                    List<EntertainmentButtonInfo> listLJJI5 = LJJI();
                    if (listLJJI5 != null && (entertainmentButtonInfo3 = listLJJI5.get(0)) != null) {
                        LJJIFFI(entertainmentButtonInfo3, false);
                    }
                    List<EntertainmentButtonInfo> listLJJI6 = LJJI();
                    if (listLJJI6 != null && (entertainmentButtonInfo2 = listLJJI6.get(1)) != null) {
                        LJJIFFI(entertainmentButtonInfo2, true);
                    }
                }
            }
            PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIILIIL(this.LJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691610u0q(IFeedBottomBtnAbility ability) {
        super(ability);
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LJIILIIL = FeedNewIAAClickFreeStatus.NONE;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
        List<EntertainmentButtonInfo> listLJJI;
        EntertainmentButtonInfo entertainmentButtonInfo;
        if (this.LJIILIIL == FeedNewIAAClickFreeStatus.SINGLE_BUTTON && (listLJJI = LJJI()) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJI)) != null) {
            if (duxTextView != null) {
                duxTextView.setText(entertainmentButtonInfo.text);
            }
            LJJIII(duxTextView, entertainmentButtonInfo);
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo, 54));
            }
        }
    }

    public final void LJJIFFI(EntertainmentButtonInfo entertainmentButtonInfo, boolean z) {
        CeButtonStatus ceButtonStatus;
        if (z) {
            ceButtonStatus = CeButtonStatus.EMPHASIZE;
        } else {
            ceButtonStatus = CeButtonStatus.TRANSPARENT;
        }
        int i = entertainmentButtonInfo.type;
        if (i == CeButtonType.BUTTON_TYPE_AD_CHARGE.getValue()) {
            LJIJJLI().LJIIJJI(new C1691350u0Q(ceButtonStatus, LJIIL(), CePaidEntrance.TRY_BUTTON, true));
        } else {
            if (i != CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
                return;
            }
            LJIJJLI().LJIILL();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2) {
        EntertainmentButtonInfo entertainmentButtonInfo;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        if (this.LJIILIIL == FeedNewIAAClickFreeStatus.DOUBLE_BUTTON) {
            List<EntertainmentButtonInfo> listLJJI = LJJI();
            if (listLJJI != null && (entertainmentButtonInfo2 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJI)) != null) {
                if (duxTextView != null) {
                    duxTextView.setText(entertainmentButtonInfo2.text);
                }
                LJJIII(duxTextView, entertainmentButtonInfo2);
                if (duxTextView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo2, 52));
                }
            }
            List<EntertainmentButtonInfo> listLJJI2 = LJJI();
            if (listLJJI2 != null && (entertainmentButtonInfo = listLJJI2.get(1)) != null) {
                if (duxTextView2 != null) {
                    duxTextView2.setText(entertainmentButtonInfo.text);
                }
                LJJIII(duxTextView2, entertainmentButtonInfo);
                if (duxTextView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS7S0300000_6(duxTextView2, this, entertainmentButtonInfo, 53));
                }
            }
        }
    }

    public final void LJJIII(DuxTextView duxTextView, EntertainmentButtonInfo entertainmentButtonInfo) {
        Context context;
        Drawable drawable;
        QContext qContext = this.LJFF;
        if (qContext == null || (context = qContext.context()) == null || entertainmentButtonInfo.type != CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue() || (drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0813f5)) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(entertainmentButtonInfo.text);
        sb.append(' ');
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CenterImageSpan(drawable), spannableString.length() - 1, spannableString.length(), 33);
        if (duxTextView != null) {
            duxTextView.setText(spannableString);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        ViewModel viewModelLIZIZ;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        this.LJIILIIL = FeedNewIAAClickFreeStatus.NONE;
        IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ();
        if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
            viewModelLIZIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZIZ(videoItemParams.fragment);
        } else {
            viewModelLIZIZ = null;
        }
        this.LJIIL = viewModelLIZIZ;
    }

    public final void LJJII(EntertainmentButtonInfo entertainmentButtonInfo, boolean z, BtnUnitType btnUnitType) {
        CeButtonStatus ceButtonStatus;
        Context context;
        if (z) {
            ceButtonStatus = CeButtonStatus.EMPHASIZE;
        } else {
            ceButtonStatus = CeButtonStatus.TRANSPARENT;
        }
        int i = entertainmentButtonInfo.type;
        String eventType = null;
        if (i == CeButtonType.BUTTON_TYPE_AD_CHARGE.getValue()) {
            C1691350u0Q c1691350u0Q = new C1691350u0Q(ceButtonStatus, LJIIL(), CePaidEntrance.TRY_BUTTON, true);
            LJIJJLI().LJIIZILJ(c1691350u0Q);
            BaseIaaBottomActionAbility.LJIIIZ(LJIJJLI(), c1691350u0Q, null, btnUnitType, 2);
        } else {
            if (i != CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
                return;
            }
            String str = entertainmentButtonInfo.schema;
            QContext qContext = this.LJFF;
            if (qContext != null) {
                context = qContext.context();
            } else {
                context = null;
            }
            LifecycleOwner lifecycleOwnerLJ = LJ();
            Aweme aweme = this.LIZLLL;
            VideoItemParams videoItemParams = this.LJ;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            }
            NewIAAClickFreeUtil.LIZIZ(str, context, lifecycleOwnerLJ, aweme, eventType, this.LJIIJ, this.LJIIL, "new_iaa_click_free_watch_btn", null);
            LJIJJLI().LJIIL(btnUnitType);
        }
    }
}
