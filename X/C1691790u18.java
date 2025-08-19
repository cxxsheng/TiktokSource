package X;

import Y.ACListenerS37S0200000_24;
import Y.ACListenerS40S0100000_2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.exp.PlayletInnerFpsOptExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.SeriesFeedAds2BtnDisableUtils;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.AutoUnlockCurrentSeriesIaaBottomActionDelegate$tryMoveToAutoUnlockCurrent$2;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.AutoUnlockCurrentSeriesIaaBottomActionDelegate$tryMoveToAutoUnlockCurrent$5;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.AutoUnlockCurrentSeriesIaaBottomActionDelegate$tryMoveToManualUnlock$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.AutoUnlockCurrentSeriesIaaBottomActionDelegate$tryMoveToWaitForCurrentAds$2;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegateStatus;
import com.ss.android.ugc.aweme.payment.experiment.FeedAdsPaymentBlockCardSettings;
import com.ss.android.ugc.aweme.payment.experiment.FeedAutoUnlockWithSmartExperiment;
import com.ss.android.ugc.aweme.payment.experiment.IAASlideAndPassiveFix;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.util.PreloadAdUtils;
import com.ss.android.ugc.aweme.smart.FeedSmartAutoUnlockService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AdChargePassiveUnlockConfig;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PassiveUnlockBtnConfig;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0u18, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691790u18 extends SeriesIaaBottomActionDelegate {
    public final C1692050u1Y LJIIL;
    public final C1691980u1R LJIILIIL;
    public FragmentManager LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, X.InterfaceC1691260u0H
    public final void LIZIZ() {
        if (this.LJIIIZ == SeriesIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            LJJII();
        }
    }

    public final void LJJI() {
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = this.LJIIIZ;
        if (seriesIaaBottomActionDelegateStatus != SeriesIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT && seriesIaaBottomActionDelegateStatus != SeriesIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            return;
        }
        LJJII();
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycle = lifecycleOwnerLJ.getLifecycle()) != null) {
            lifecycle.removeObserver(this.LJIIL);
        }
        FragmentManager fragmentManager = this.LJIILJJIL;
        if (fragmentManager != null) {
            fragmentManager.removeFragmentOnAttachListener(this.LJIILIIL);
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        this.LJIILJJIL = null;
        this.LJIILL = 0;
        this.LJIILLIIL = 0;
        this.LJIIZILJ = 0;
        super.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, X.InterfaceC1691260u0H
    public final void LIZLLL() {
        if (this.LJIIIZ == SeriesIaaBottomActionDelegateStatus.NONE) {
            if (!LJIL()) {
                LJJ();
            }
            SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = this.LJIIIZ;
            if (seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT) {
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1e
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJ();
                    }
                }, 1000L);
            } else {
                if (seriesIaaBottomActionDelegateStatus != SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT || C1693090u3E.LJ(this.LIZLLL) || FeedAdsPaymentBlockCardSettings.LIZ() == 0) {
                    return;
                }
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1o
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJIFFI();
                    }
                }, 1000L);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILIIL() {
        String eventType;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedParam feedParamP;
        VideoItemParams videoItemParams = this.LJ;
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (eventType = feedParamP.getEventType()) == null) {
            eventType = "";
        }
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_fresh", "homepage_follow", "homepage_playlet_stream", "playlet_center_page_stream", "homepage_familiar"}).contains(eventType)) {
            LJJI();
        }
    }

    public final void LJJII() {
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = this.LJIIIZ;
        if (seriesIaaBottomActionDelegateStatus != SeriesIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT && seriesIaaBottomActionDelegateStatus != SeriesIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            return;
        }
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus2 = SeriesIaaBottomActionDelegateStatus.MANUAL_UNLOCK;
        Intrinsics.checkNotNullParameter(seriesIaaBottomActionDelegateStatus2, "<set-?>");
        this.LJIIIZ = seriesIaaBottomActionDelegateStatus2;
        C1691750u14 c1691750u142 = this.LJIIJ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIJ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AutoUnlockCurrentSeriesIaaBottomActionDelegate$tryMoveToManualUnlock$1(this, null), 3, null);
        }
        LJIJJLI().LJIIJJI(new C1691350u0Q(LJIIIZ(), LJIIL(), CePaidEntrance.TRY_BUTTON, false));
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILLIIL() {
        String eventType;
        Aweme aweme;
        Map<String, String> map;
        Map<String, String> map2;
        if (!C1692470u2E.LJFF(this.LIZLLL)) {
            return;
        }
        if (LJIIIIZZ()) {
            ALog.i("AutoUnlockCurrentSeriesIaaBottomActionDelegate", "afterPageSelected delay");
            this.LJI.postDelayed(new Runnable() { // from class: X.0u1c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILLIIL();
                }
            }, PlayletInnerFpsOptExperiment.LIZ());
            return;
        }
        C1691750u14 c1691750u14 = this.LJIIJ;
        Fragment fragment = null;
        if (c1691750u14 != null && c1691750u14.d != null) {
            if (c1691750u14 != null) {
                map = c1691750u14.d;
            } else {
                map = null;
            }
            Intrinsics.checkNotNull(map);
            final String str = map.get("pre_total");
            final String str2 = "";
            if (str == null) {
                str = "";
            }
            C1691750u14 c1691750u142 = this.LJIIJ;
            if (c1691750u142 != null) {
                map2 = c1691750u142.d;
            } else {
                map2 = null;
            }
            Intrinsics.checkNotNull(map2);
            String str3 = map2.get("pre_watch_status");
            if (str3 != null) {
                str2 = str3;
            }
            C1691750u14 c1691750u143 = this.LJIIJ;
            if (c1691750u143 != null) {
                c1691750u143.d = null;
            }
            this.LJI.post(new Runnable() { // from class: X.0u1U
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIJJLI().LJIJJ(str2, str);
                }
            });
            return;
        }
        if (!LJIL()) {
            LJJ();
        }
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = this.LJIIIZ;
        if (seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT) {
            this.LJI.postDelayed(new Runnable() { // from class: X.0u1d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJ();
                }
            }, 1000L);
            return;
        }
        if (seriesIaaBottomActionDelegateStatus != SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT || C1693090u3E.LJ(this.LIZLLL) || FeedAdsPaymentBlockCardSettings.LIZ() == 0) {
            return;
        }
        VideoItemParams videoItemParams = this.LJ;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.LJ;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        C1691750u14 c1691750u144 = this.LJIIJ;
        VideoItemParams videoItemParams3 = this.LJ;
        if (videoItemParams3 != null) {
            fragment = videoItemParams3.fragment;
        }
        if (C1691420u0X.LIZ(eventType, aweme, c1691750u144, fragment, 0)) {
            return;
        }
        this.LJI.postDelayed(new Runnable() { // from class: X.0u1n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIFFI();
            }
        }, 1000L);
    }

    public final void LJJIFFI() {
        String eventType;
        FeedParam feedParamLJJ;
        int i;
        boolean z;
        int i2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        LifecycleCoroutineScope lifecycleScope;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig2;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig2;
        LifecycleCoroutineScope lifecycleScope2;
        String str;
        String aid;
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        String aid2;
        String eventType2;
        FeedParam feedParamLJJ2;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = this.LJIIIZ;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus2 = SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT;
        if (seriesIaaBottomActionDelegateStatus != seriesIaaBottomActionDelegateStatus2 && seriesIaaBottomActionDelegateStatus != SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT && seriesIaaBottomActionDelegateStatus != SeriesIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
            return;
        }
        if (FeedAutoUnlockWithSmartExperiment.LIZ()) {
            List<String> list = FeedSmartAutoUnlockService.LIZ;
            VideoItemParams videoItemParams = this.LJ;
            if (videoItemParams != null && (feedParamLJJ2 = videoItemParams.LJJ()) != null) {
                eventType2 = feedParamLJJ2.getEventType();
            } else {
                eventType2 = null;
            }
            if (!FeedSmartAutoUnlockService.LIZ(eventType2)) {
                return;
            }
        } else {
            List<String> list2 = SeriesFeedAds2BtnDisableUtils.LIZ;
            VideoItemParams videoItemParams2 = this.LJ;
            if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                eventType = feedParamLJJ.getEventType();
            } else {
                eventType = null;
            }
            if (!SeriesFeedAds2BtnDisableUtils.LIZ(eventType)) {
                return;
            }
        }
        if (IAASlideAndPassiveFix.LIZ()) {
            C1691750u14 c1691750u142 = this.LJIIJ;
            if (c1691750u142 != null) {
                str = c1691750u142.j;
            } else {
                str = null;
            }
            Aweme aweme = this.LIZLLL;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(str, aid)) {
                C1691750u14 c1691750u143 = this.LJIIJ;
                if (c1691750u143 != null && (concurrentHashMap = c1691750u143.i) != null) {
                    Aweme aweme2 = this.LIZLLL;
                    if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                        aid2 = "";
                    }
                    if (Intrinsics.areEqual(concurrentHashMap.get(aid2), Boolean.TRUE)) {
                        return;
                    }
                }
            } else {
                return;
            }
        }
        if (LJIIIIZZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToAutoUnlockCurrent: delay, currentUnlockStatus=");
            sb.append(this.LJIIIZ);
            ALog.i("AutoUnlockCurrentSeriesIaaBottomActionDelegate", StringBuilderCache.release(sb));
            this.LJI.postDelayed(new Runnable() { // from class: X.0u1p
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIFFI();
                }
            }, PlayletInnerFpsOptExperiment.LIZ());
            return;
        }
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus3 = this.LJIIIZ;
        if (seriesIaaBottomActionDelegateStatus3 != seriesIaaBottomActionDelegateStatus2 && seriesIaaBottomActionDelegateStatus3 != SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT) {
            if (seriesIaaBottomActionDelegateStatus3 == SeriesIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
                int i3 = this.LJIILLIIL - 1;
                this.LJIILLIIL = i3;
                if (i3 > 0) {
                    LifecycleOwner lifecycleOwnerLJ = LJ();
                    if (lifecycleOwnerLJ != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new AutoUnlockCurrentSeriesIaaBottomActionDelegate$tryMoveToAutoUnlockCurrent$5(this, null), 3, null);
                    }
                    this.LJI.postDelayed(new Runnable() { // from class: X.0u1r
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJJIFFI();
                        }
                    }, 1000L);
                    return;
                }
                BaseIaaBottomActionAbility.LJIIIZ(LJIJJLI(), new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIIL(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true), CeButtonClickType.AUTO, null, 4);
                LJJIII(true);
                return;
            }
            return;
        }
        int i4 = this.LJIILL;
        Aweme aweme3 = this.LIZLLL;
        if (aweme3 != null && (adChargePassiveUnlockConfig2 = aweme3.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig2 = adChargePassiveUnlockConfig2.trialBtnConfig) != null) {
            i = passiveUnlockBtnConfig2.btnShowFrequency;
        } else {
            i = 0;
        }
        if (i4 >= i) {
            z = true;
        } else {
            z = false;
        }
        if (aweme3 != null && (adChargePassiveUnlockConfig = aweme3.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig = adChargePassiveUnlockConfig.trialBtnConfig) != null) {
            i2 = passiveUnlockBtnConfig.btnShowSecond;
        } else {
            i2 = 0;
        }
        this.LJIILLIIL = i2;
        this.LJIIZILJ = i2;
        if (!z && i2 > 0) {
            SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus4 = SeriesIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT;
            Intrinsics.checkNotNullParameter(seriesIaaBottomActionDelegateStatus4, "<set-?>");
            this.LJIIIZ = seriesIaaBottomActionDelegateStatus4;
            this.LJIILL++;
            LifecycleOwner lifecycleOwnerLJ2 = LJ();
            if (lifecycleOwnerLJ2 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ2)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AutoUnlockCurrentSeriesIaaBottomActionDelegate$tryMoveToAutoUnlockCurrent$2(this, null), 3, null);
            }
            C1691750u14 c1691750u144 = this.LJIIJ;
            if (c1691750u144 != null && (mutableLiveData = c1691750u144.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && (c1691750u14 = this.LJIIJ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
                mutableLiveData2.postValue(Boolean.TRUE);
            }
            this.LJI.postDelayed(new Runnable() { // from class: X.0u1q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIFFI();
                }
            }, 1000L);
            C1691350u0Q c1691350u0Q = new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIIL(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true);
            LJIJJLI().LJIIJJI(c1691350u0Q);
            LJIJJLI().LJIIIIZZ(LJIIL());
            VideoItemParams videoItemParams3 = this.LJ;
            if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null) {
                PreloadAdUtils.LJI(interfaceC1659530tB6, c1691350u0Q);
            }
        }
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1) {
            LJJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0u1Y] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0u1R] */
    public C1691790u18(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIIL = new ByteXGenericLifecycleObserver() { // from class: X.0u1Y
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LJJI();
            }
        };
        this.LJIILIIL = new InterfaceC790590Ut4() { // from class: X.0u1R
            @Override // X.InterfaceC790590Ut4
            public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
                Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (!(fragment instanceof InterfaceC1056080dTn)) {
                    this.a.LJJI();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
        String str;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = this.LJIIIZ;
        if ((seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT || seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT || seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.MANUAL_UNLOCK) && duxTextView != null) {
            Aweme aweme = this.LIZLLL;
            if (aweme == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null || (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (str = entertainmentButtonInfo.text) == null) {
                str = "看广告解锁本集";
            }
            duxTextView.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(this, duxTextView, 77));
        }
    }

    public final void LJJIII(final boolean z) {
        CeButtonClickType ceButtonClickType;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJIIIZ != SeriesIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
            return;
        }
        if (LJIIIIZZ() && !z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToWaitForCurrentAds: delay, currentUnlockStatus=");
            sb.append(this.LJIIIZ);
            ALog.i("AutoUnlockCurrentSeriesIaaBottomActionDelegate", StringBuilderCache.release(sb));
            this.LJI.postDelayed(new Runnable() { // from class: X.0cvJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIII(z);
                }
            }, PlayletInnerFpsOptExperiment.LIZ());
            return;
        }
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = SeriesIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS;
        Intrinsics.checkNotNullParameter(seriesIaaBottomActionDelegateStatus, "<set-?>");
        this.LJIIIZ = seriesIaaBottomActionDelegateStatus;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AutoUnlockCurrentSeriesIaaBottomActionDelegate$tryMoveToWaitForCurrentAds$2(this, null), 3, null);
        }
        C1691350u0Q c1691350u0Q = new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIIL(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true);
        BaseIaaBottomActionAbility baseIaaBottomActionAbilityLJIJJLI = LJIJJLI();
        if (z) {
            ceButtonClickType = CeButtonClickType.AUTO;
        } else {
            ceButtonClickType = CeButtonClickType.CLICK;
        }
        baseIaaBottomActionAbilityLJIJJLI.LJIJ(c1691350u0Q, ceButtonClickType, this.LJIIZILJ, this.LJIILLIIL);
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2) {
        String str;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        if (this.LJIIIZ == SeriesIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
            if (duxTextView != null) {
                duxTextView.setText("取消");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(this, duxTextView, 75));
            }
            if (duxTextView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIILLIIL);
                Aweme aweme = this.LIZLLL;
                if (aweme == null || (adChargePassiveUnlockConfig = aweme.adChargePassiveUnlockConfig) == null || (passiveUnlockBtnConfig = adChargePassiveUnlockConfig.trialBtnConfig) == null || (str = passiveUnlockBtnConfig.btnText) == null) {
                    str = "秒后解锁本集";
                }
                sb.append(str);
                duxTextView2.setText(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS37S0200000_24(this, duxTextView2, 76));
            }
        }
        if (this.LJIIIZ == SeriesIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            if (duxTextView != null) {
                duxTextView.setText("取消");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(duxTextView, 3324));
            }
            if (duxTextView2 != null) {
                duxTextView2.setText("即将进入广告");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(duxTextView2, 3325));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJJ(FeedPlayProgressParam param, String str) {
        long j;
        int i;
        Aweme aweme;
        Aweme aweme2;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig2;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        PreviewConfig previewConfigLJIJI;
        Intrinsics.checkNotNullParameter(param, "param");
        Aweme aweme3 = this.LIZLLL;
        if (aweme3 != null && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme3)) != null) {
            j = previewConfigLJIJI.endTime;
        } else {
            j = 0;
        }
        Aweme aweme4 = this.LIZLLL;
        if (aweme4 != null && (adChargePassiveUnlockConfig2 = aweme4.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig = adChargePassiveUnlockConfig2.trialBtnConfig) != null) {
            i = passiveUnlockBtnConfig.btnShowSecond;
        } else {
            i = 0;
        }
        long j2 = j - ((i + 1) * 1000);
        if (C1692470u2E.LJFF(aweme4) && (aweme = this.LIZLLL) != null && aweme.isSeriesAweme() && (aweme2 = this.LIZLLL) != null && (adChargePassiveUnlockConfig = aweme2.adChargePassiveUnlockConfig) != null && adChargePassiveUnlockConfig.trialBtnConfig != null) {
            SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = this.LJIIIZ;
            if ((seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT || seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT) && param.LJ() >= j2) {
                LJJIFFI();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        this.LJIILL = 0;
        this.LJIILLIIL = 0;
        this.LJIIZILJ = 0;
        FragmentManager supportFragmentManager = qContext.activity().getSupportFragmentManager();
        this.LJIILJJIL = supportFragmentManager;
        if (supportFragmentManager != null) {
            supportFragmentManager.addFragmentOnAttachListener(this.LJIILIIL);
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycle = lifecycleOwnerLJ.getLifecycle()) != null) {
            lifecycle.addObserver(this.LJIIL);
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }
}
