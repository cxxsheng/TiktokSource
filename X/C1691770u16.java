package X;

import Y.ACListenerS1S0310000_6;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0300000_6;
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
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.SeriesFeedAds2BtnDisableUtils;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCurrent$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCurrent$4;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToManualUnlockDouble$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToManualUnlockSingle$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToWaitForCurrentAds$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegateStatus;
import com.ss.android.ugc.aweme.payment.experiment.FeedAdsPaymentBlockCardSettings;
import com.ss.android.ugc.aweme.payment.experiment.FeedAutoUnlockWithSmartExperiment;
import com.ss.android.ugc.aweme.payment.experiment.HarWithSeriesVipExperiment;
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

/* renamed from: X.0u16, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691770u16 extends SeriesVipWithIaaBottomActionDelegate {
    public final C1692060u1Z LJIILJJIL;
    public final C1691990u1S LJIILL;
    public FragmentManager LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycle = lifecycleOwnerLJ.getLifecycle()) != null) {
            lifecycle.removeObserver(this.LJIILJJIL);
        }
        FragmentManager fragmentManager = this.LJIILLIIL;
        if (fragmentManager != null) {
            fragmentManager.removeFragmentOnAttachListener(this.LJIILL);
        }
        this.LJIILLIIL = null;
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        this.LJIIZILJ = 0;
        this.LJIJ = 0;
        this.LJIJI = 0;
        super.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, X.InterfaceC1691260u0H
    public final void LIZIZ() {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        if (this.LJIIJ == SeriesVipWithIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            Aweme aweme = this.LIZLLL;
            if (aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && list.size() >= 2) {
                LJJIIZ();
            } else {
                LJJIIZI();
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
            LJJIIJ();
        }
    }

    public final void LJJIIJ() {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        if (seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            return;
        }
        Aweme aweme = this.LIZLLL;
        if (aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && list.size() >= 2) {
            LJJIIZ();
        } else {
            LJJIIZI();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, X.InterfaceC1691260u0H
    public final void LIZLLL() {
        if (this.LJIIJ == SeriesVipWithIaaBottomActionDelegateStatus.NONE) {
            if (!LJJIFFI() && !LJJIII()) {
                LJJII();
            }
            SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
            if (seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL) {
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1g
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJII();
                    }
                }, 1000L);
            } else {
                if ((seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE) || C1693090u3E.LJ(this.LIZLLL) || FeedAdsPaymentBlockCardSettings.LIZ() == 0) {
                    return;
                }
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1t
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJIIJZLJL();
                    }
                }, 1000L);
            }
        }
    }

    public final void LJJIIZ() {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        if (seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            return;
        }
        LJJI(SeriesVipWithIaaBottomActionDelegateStatus.MANUAL_UNLOCK_DOUBLE);
        C1691750u14 c1691750u142 = this.LJIIIIZZ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIIIZZ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToManualUnlockDouble$1(this, null), 3, null);
        }
        Aweme aweme = this.LIZLLL;
        if (aweme != null && (entertainmentUIConfig2 = aweme.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && (entertainmentButtonInfo2 = list2.get(0)) != null) {
            LJIL(entertainmentButtonInfo2, false);
        }
        Aweme aweme2 = this.LIZLLL;
        if (aweme2 != null && (entertainmentUIConfig = aweme2.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = list.get(1)) != null) {
            LJIL(entertainmentButtonInfo, true);
        }
    }

    public final void LJJIIZI() {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        if (seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            return;
        }
        LJJI(SeriesVipWithIaaBottomActionDelegateStatus.MANUAL_UNLOCK_SINGLE);
        C1691750u14 c1691750u142 = this.LJIIIIZZ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIIIZZ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToManualUnlockSingle$1(this, null), 3, null);
        }
        Aweme aweme = this.LIZLLL;
        if (aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            LJIL(entertainmentButtonInfo, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILLIIL() {
        String eventType;
        Aweme aweme;
        Map<String, String> map;
        Map<String, String> map2;
        if (C1690800tzX.LIZIZ(this.LIZLLL) && C1692470u2E.LJFF(this.LIZLLL)) {
            C1691750u14 c1691750u14 = this.LJIIIIZZ;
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
                C1691750u14 c1691750u142 = this.LJIIIIZZ;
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
                C1691750u14 c1691750u143 = this.LJIIIIZZ;
                if (c1691750u143 != null) {
                    c1691750u143.d = null;
                }
                this.LJI.post(new Runnable() { // from class: X.0u1V
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIL().LJIJJ(str2, str);
                    }
                });
                return;
            }
            if (!LJJIFFI() && !LJJIII()) {
                LJJII();
            }
            SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
            if (seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL) {
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1f
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJII();
                    }
                }, 1000L);
                return;
            }
            if ((seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE) || C1693090u3E.LJ(this.LIZLLL) || FeedAdsPaymentBlockCardSettings.LIZ() == 0) {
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
            C1691750u14 c1691750u144 = this.LJIIIIZZ;
            VideoItemParams videoItemParams3 = this.LJ;
            if (videoItemParams3 != null) {
                fragment = videoItemParams3.fragment;
            }
            if (C1691420u0X.LIZ(eventType, aweme, c1691750u144, fragment, 0)) {
                return;
            }
            this.LJI.postDelayed(new Runnable() { // from class: X.0u1s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIIJZLJL();
                }
            }, 1000L);
        }
    }

    public final void LJJIIJZLJL() {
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
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        if (seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.NONE && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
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
            C1691750u14 c1691750u142 = this.LJIIIIZZ;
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
                C1691750u14 c1691750u143 = this.LJIIIIZZ;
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
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus2 = this.LJIIJ;
        if (seriesVipWithIaaBottomActionDelegateStatus2 != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL && seriesVipWithIaaBottomActionDelegateStatus2 != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT && seriesVipWithIaaBottomActionDelegateStatus2 != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE) {
            if (seriesVipWithIaaBottomActionDelegateStatus2 == SeriesVipWithIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
                int i3 = this.LJIJ - 1;
                this.LJIJ = i3;
                if (i3 > 0) {
                    LifecycleOwner lifecycleOwnerLJ = LJ();
                    if (lifecycleOwnerLJ != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCurrent$4(this, null), 3, null);
                    }
                    this.LJI.postDelayed(new Runnable() { // from class: X.0u1v
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJJIIJZLJL();
                        }
                    }, 1000L);
                    return;
                }
                BaseIaaBottomActionAbility.LJIIIZ(LJIIL(), new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIIIZ(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true), CeButtonClickType.AUTO, null, 4);
                LJJIJ(true);
                return;
            }
            return;
        }
        int i4 = this.LJIIZILJ;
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
        this.LJIJ = i2;
        this.LJIJI = i2;
        if (!z && i2 > 0) {
            LJJI(SeriesVipWithIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT);
            this.LJIIZILJ++;
            LifecycleOwner lifecycleOwnerLJ2 = LJ();
            if (lifecycleOwnerLJ2 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ2)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCurrent$1(this, null), 3, null);
            }
            C1691750u14 c1691750u144 = this.LJIIIIZZ;
            if (c1691750u144 != null && (mutableLiveData = c1691750u144.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && (c1691750u14 = this.LJIIIIZZ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
                mutableLiveData2.postValue(Boolean.TRUE);
            }
            this.LJI.postDelayed(new Runnable() { // from class: X.0u1u
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIIJZLJL();
                }
            }, 1000L);
            C1691350u0Q c1691350u0Q = new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIIIZ(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true);
            LJIIL().LJIIJJI(c1691350u0Q);
            LJIIL().LJIIIIZZ(LJIIIZ());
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
            LJJIIJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0u1Z] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0u1S] */
    public C1691770u16(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIILJJIL = new ByteXGenericLifecycleObserver() { // from class: X.0u1Z
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LJJIIJ();
            }
        };
        this.LJIILL = new InterfaceC790590Ut4() { // from class: X.0u1S
            @Override // X.InterfaceC790590Ut4
            public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
                Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (!(fragment instanceof InterfaceC1056080dTn)) {
                    this.a.LJJIIJ();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        boolean z;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus2 = SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL;
        if ((seriesVipWithIaaBottomActionDelegateStatus == seriesVipWithIaaBottomActionDelegateStatus2 || seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT || seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.MANUAL_UNLOCK_SINGLE) && duxTextView != null && (aweme = this.LIZLLL) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            if (this.LJIIJ != seriesVipWithIaaBottomActionDelegateStatus2) {
                z = true;
            } else {
                z = false;
            }
            String str = entertainmentButtonInfo.text;
            if (str == null) {
                str = "看广告解锁本集";
            }
            duxTextView.setText(str);
            if (HarWithSeriesVipExperiment.LIZ().length() > 0 && entertainmentButtonInfo.type == 2 && C1696440u8d.LIZ()) {
                duxTextView.setText(HarWithSeriesVipExperiment.LIZ());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS1S0310000_6(duxTextView, this, entertainmentButtonInfo, z, 1));
        }
    }

    public final void LJJIJ(boolean z) {
        CeButtonClickType ceButtonClickType;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJIIJ != SeriesVipWithIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
            return;
        }
        LJJI(SeriesVipWithIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS);
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToWaitForCurrentAds$1(this, null), 3, null);
        }
        C1691350u0Q c1691350u0Q = new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIIIZ(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true);
        BaseIaaBottomActionAbility baseIaaBottomActionAbilityLJIIL = LJIIL();
        if (z) {
            ceButtonClickType = CeButtonClickType.AUTO;
        } else {
            ceButtonClickType = CeButtonClickType.CLICK;
        }
        baseIaaBottomActionAbilityLJIIL.LJIJ(c1691350u0Q, ceButtonClickType, this.LJIJI, this.LJIJ);
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJJ(FeedPlayProgressParam param, String str) {
        long j;
        int i;
        boolean z;
        Aweme aweme;
        Aweme aweme2;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig2;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        PreviewConfig previewConfigLJIJI;
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJIJJ(param, str);
        Aweme aweme3 = this.LIZLLL;
        if (aweme3 != null && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme3)) != null) {
            j = previewConfigLJIJI.endTime;
        } else {
            j = 0;
        }
        Aweme aweme4 = this.LIZLLL;
        boolean z2 = false;
        if (aweme4 != null && (adChargePassiveUnlockConfig2 = aweme4.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig = adChargePassiveUnlockConfig2.trialBtnConfig) != null) {
            i = passiveUnlockBtnConfig.btnShowSecond;
        } else {
            i = 0;
        }
        long j2 = j - ((i + 1) * 1000);
        if (C1692470u2E.LJFF(aweme4) && C1690800tzX.LIZIZ(this.LIZLLL) && (aweme = this.LIZLLL) != null && aweme.isSeriesAweme() && (aweme2 = this.LIZLLL) != null && (adChargePassiveUnlockConfig = aweme2.adChargePassiveUnlockConfig) != null && adChargePassiveUnlockConfig.trialBtnConfig != null) {
            z = true;
        } else {
            z = false;
        }
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        if (seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL || seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT || seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE) {
            z2 = true;
        }
        if (z && z2 && param.LJ() >= j2) {
            LJJIIJZLJL();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2) {
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        Aweme aweme2;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        String str;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        if (this.LJIIJ == SeriesVipWithIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
            if (duxTextView != null) {
                duxTextView.setText("取消");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(this, duxTextView, 78));
            }
            if (duxTextView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIJ);
                Aweme aweme3 = this.LIZLLL;
                if (aweme3 == null || (adChargePassiveUnlockConfig = aweme3.adChargePassiveUnlockConfig) == null || (passiveUnlockBtnConfig = adChargePassiveUnlockConfig.trialBtnConfig) == null || (str = passiveUnlockBtnConfig.btnText) == null) {
                    str = "秒后解锁本集";
                }
                sb.append(str);
                duxTextView2.setText(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS37S0200000_24(this, duxTextView2, 79));
            }
        }
        if (this.LJIIJ == SeriesVipWithIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            if (duxTextView != null) {
                duxTextView.setText("取消");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(duxTextView, 3327));
            }
            if (duxTextView2 != null) {
                duxTextView2.setText("即将进入广告");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(duxTextView2, 3326));
            }
        }
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        if (seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE || seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.MANUAL_UNLOCK_DOUBLE) {
            if (duxTextView != null && (aweme2 = this.LIZLLL) != null && (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && (entertainmentButtonInfo2 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                duxTextView.setText(entertainmentButtonInfo2.text);
                if (HarWithSeriesVipExperiment.LIZ().length() > 0 && entertainmentButtonInfo2.type == 2 && C1696440u8d.LIZ()) {
                    duxTextView.setText(HarWithSeriesVipExperiment.LIZ());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo2, 44));
            }
            if (duxTextView2 != null && (aweme = this.LIZLLL) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = list.get(1)) != null) {
                duxTextView2.setText(entertainmentButtonInfo.text);
                if (HarWithSeriesVipExperiment.LIZ().length() > 0 && entertainmentButtonInfo.type == 2 && C1696440u8d.LIZ()) {
                    duxTextView2.setText(HarWithSeriesVipExperiment.LIZ());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS7S0300000_6(duxTextView2, this, entertainmentButtonInfo, 45));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        this.LJIIZILJ = 0;
        this.LJIJ = 0;
        this.LJIJI = 0;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycle = lifecycleOwnerLJ.getLifecycle()) != null) {
            lifecycle.addObserver(this.LJIILJJIL);
        }
        FragmentManager supportFragmentManager = qContext.activity().getSupportFragmentManager();
        this.LJIILLIIL = supportFragmentManager;
        if (supportFragmentManager != null) {
            supportFragmentManager.addFragmentOnAttachListener(this.LJIILL);
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }
}
