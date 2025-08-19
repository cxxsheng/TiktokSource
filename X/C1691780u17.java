package X;

import Y.ACListenerS37S0200000_24;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0300000_6;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.experiment.NewAutoUnlockExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCountDown$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCountDown$3;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToManualUnlockDouble$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToManualUnlockSingle$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToWaitForAds$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegateStatus;
import com.ss.android.ugc.aweme.payment.experiment.FeedAdsPaymentBlockCardSettings;
import com.ss.android.ugc.aweme.payment.experiment.HarWithSeriesVipExperiment;
import com.ss.android.ugc.aweme.payment.experiment.IAASlideAndPassiveFix;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.util.PreloadAdUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AdChargePassiveUnlockConfig;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PassiveUnlockBtnConfig;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0u17, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691780u17 extends SeriesVipWithIaaBottomActionDelegate {
    public final C1692070u1a LJIILJJIL;
    public final C1692000u1T LJIILL;
    public FragmentManager LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public C1681250tk8 LJIJJ;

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
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        this.LJIIIIZZ = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = 0;
        this.LJIJ = 0;
        this.LJIJI = 0;
        super.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, X.InterfaceC1691260u0H
    public final void LIZIZ() {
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

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, X.InterfaceC1691210u0C
    public final void LIZJ() {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        if (this.LJIIJ == SeriesVipWithIaaBottomActionDelegateStatus.OPEN_BUY_SERIES_VIP_PANEL) {
            if (NewAutoUnlockExperiment.LIZ() == 1) {
                LJJIIJZLJL();
                return;
            }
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

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, X.InterfaceC1691260u0H
    public final void LIZLLL() {
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        if (this.LJIIJ == SeriesVipWithIaaBottomActionDelegateStatus.NONE) {
            if (!LJJIFFI() && !LJJIII()) {
                LJJII();
            }
            SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
            if (seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL) {
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1i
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
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                Aweme aweme = this.LIZLLL;
                if (aweme != null && (adChargePassiveUnlockConfig = aweme.adChargePassiveUnlockConfig) != null && adChargePassiveUnlockConfig.trialBtnConfig != null) {
                    this.LJI.postDelayed(new Runnable() { // from class: X.0u1M
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AdChargePassiveUnlockConfig adChargePassiveUnlockConfig2;
                            PassiveUnlockBtnConfig passiveUnlockBtnConfig;
                            C1691780u17 c1691780u17 = this.a;
                            Aweme aweme2 = c1691780u17.LIZLLL;
                            if (aweme2 != null && (adChargePassiveUnlockConfig2 = aweme2.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig = adChargePassiveUnlockConfig2.trialBtnConfig) != null) {
                                c1691780u17.LJJIJ(passiveUnlockBtnConfig.vipBuySchema);
                            }
                        }
                    }, 1000L);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    }

    public final void LJJIIZ() {
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        int i = C1691910u1K.LIZ[this.LJIIJ.ordinal()];
        if (i != 3 && i != 4) {
            return;
        }
        C1691750u14 c1691750u142 = this.LJIIIIZZ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIIIZZ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        LJJI(SeriesVipWithIaaBottomActionDelegateStatus.MANUAL_UNLOCK_DOUBLE);
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToManualUnlockDouble$1(this, null), 3, null);
    }

    public final void LJJIIZI() {
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        int i = C1691910u1K.LIZ[this.LJIIJ.ordinal()];
        if (i != 3 && i != 4) {
            return;
        }
        C1691750u14 c1691750u142 = this.LJIIIIZZ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIIIZZ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        LJJI(SeriesVipWithIaaBottomActionDelegateStatus.MANUAL_UNLOCK_SINGLE);
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToManualUnlockSingle$1(this, null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILLIIL() {
        String eventType;
        Aweme aweme;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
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
                this.LJI.post(new Runnable() { // from class: X.0u1W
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
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1h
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
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 != null && (adChargePassiveUnlockConfig = aweme2.adChargePassiveUnlockConfig) != null && adChargePassiveUnlockConfig.trialBtnConfig != null) {
                    this.LJI.postDelayed(new Runnable() { // from class: X.0u1J
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String eventType2;
                            FragmentActivity activity;
                            C1691780u17 c1691780u17;
                            Aweme aweme3;
                            AdChargePassiveUnlockConfig adChargePassiveUnlockConfig2;
                            PassiveUnlockBtnConfig passiveUnlockBtnConfig;
                            Fragment fragment2;
                            C1691780u17 c1691780u172 = this.a;
                            Aweme aweme4 = c1691780u172.LIZLLL;
                            VideoItemParams videoItemParams4 = c1691780u172.LJ;
                            if (videoItemParams4 == null || (eventType2 = videoItemParams4.getEventType()) == null) {
                                eventType2 = "";
                            }
                            VideoItemParams videoItemParams5 = this.a.LJ;
                            if (videoItemParams5 != null && (fragment2 = videoItemParams5.fragment) != null) {
                                activity = fragment2.getActivity();
                            } else {
                                activity = null;
                            }
                            C1691780u17 c1691780u173 = this.a;
                            if (!PreloadAdUtils.LIZLLL(aweme4, eventType2, activity, c1691780u173.LJIJJ, c1691780u173.LJIIIIZZ) && (aweme3 = (c1691780u17 = this.a).LIZLLL) != null && (adChargePassiveUnlockConfig2 = aweme3.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig = adChargePassiveUnlockConfig2.trialBtnConfig) != null) {
                                c1691780u17.LJJIJ(passiveUnlockBtnConfig.vipBuySchema);
                            }
                        }
                    }, 1000L);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    }

    public final void LJJIIJZLJL() {
        int i;
        boolean z;
        int i2;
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
        int i3 = C1691910u1K.LIZ[this.LJIIJ.ordinal()];
        if (i3 != 1) {
            if (i3 != 3) {
                if (i3 != 5 && i3 != 6 && i3 != 7 && i3 != 8) {
                    return;
                }
            } else {
                int i4 = this.LJIJ - 1;
                this.LJIJ = i4;
                if (i4 > 0) {
                    LifecycleOwner lifecycleOwnerLJ = LJ();
                    if (lifecycleOwnerLJ != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCountDown$3(this, null), 3, null);
                    }
                    this.LJI.postDelayed(new Runnable() { // from class: X.0u20
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJJIIJZLJL();
                        }
                    }, 1000L);
                    return;
                }
                BaseIaaBottomActionAbility.LJIIIZ(LJIIL(), new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIIIZ(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true), CeButtonClickType.AUTO, null, 4);
                LJJIJIIJI(true);
                return;
            }
        }
        int i5 = this.LJIIZILJ;
        Aweme aweme3 = this.LIZLLL;
        if (aweme3 != null && (adChargePassiveUnlockConfig2 = aweme3.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig2 = adChargePassiveUnlockConfig2.trialBtnConfig) != null) {
            i = passiveUnlockBtnConfig2.btnShowFrequency;
        } else {
            i = 0;
        }
        if (i5 >= i) {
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
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToAutoUnlockCountDown$1(this, null), 3, null);
            }
            C1691750u14 c1691750u144 = this.LJIIIIZZ;
            if (c1691750u144 != null && (mutableLiveData = c1691750u144.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && (c1691750u14 = this.LJIIIIZZ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
                mutableLiveData2.postValue(Boolean.TRUE);
            }
            this.LJI.postDelayed(new Runnable() { // from class: X.0u1z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIIJZLJL();
                }
            }, 1000L);
            LJIIL().LJIIJJI(new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIIIZ(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true));
            LJIIL().LJIIIIZZ(LJIIIZ());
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
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0u1a] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0u1T] */
    public C1691780u17(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIILJJIL = new ByteXGenericLifecycleObserver() { // from class: X.0u1a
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
        this.LJIILL = new InterfaceC790590Ut4() { // from class: X.0u1T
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

    public final void LJJIJ(String str) {
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        if (seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE) {
            return;
        }
        LJJI(SeriesVipWithIaaBottomActionDelegateStatus.OPEN_BUY_SERIES_VIP_PANEL);
        C1691750u14 c1691750u142 = this.LJIIIIZZ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIIIZZ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        LJIJJLI().LJIIIIZZ(str, CePaidEntrance.TRY_BUTTON);
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
        Aweme aweme;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        if ((seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL || seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT || seriesVipWithIaaBottomActionDelegateStatus == SeriesVipWithIaaBottomActionDelegateStatus.MANUAL_UNLOCK_SINGLE) && duxTextView != null && (aweme = this.LIZLLL) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            duxTextView.setText(entertainmentButtonInfo.text);
            if (HarWithSeriesVipExperiment.LIZ().length() > 0 && entertainmentButtonInfo.type == 2 && C1696440u8d.LIZ()) {
                duxTextView.setText(HarWithSeriesVipExperiment.LIZ());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo, 51));
        }
    }

    public final void LJJIJIIJI(boolean z) {
        CeButtonClickType ceButtonClickType;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJIIJ != SeriesVipWithIaaBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
            return;
        }
        LJJI(SeriesVipWithIaaBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS);
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new NewAutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$tryMoveToWaitForAds$1(this, null), 3, null);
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

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJJ(FeedPlayProgressParam param, String str) {
        boolean z;
        long j;
        Aweme aweme;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        PreviewConfig previewConfigLJIJI;
        Aweme aweme2;
        Aweme aweme3;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig2;
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJIJJ(param, str);
        boolean z2 = true;
        if (C1692470u2E.LJFF(this.LIZLLL) && C1690800tzX.LIZIZ(this.LIZLLL) && (aweme2 = this.LIZLLL) != null && aweme2.isSeriesAweme() && (aweme3 = this.LIZLLL) != null && (adChargePassiveUnlockConfig2 = aweme3.adChargePassiveUnlockConfig) != null && adChargePassiveUnlockConfig2.trialBtnConfig != null) {
            z = true;
        } else {
            z = false;
        }
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = this.LJIIJ;
        if (seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_NORMAL && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_SINGLE_HIGHLIGHT && seriesVipWithIaaBottomActionDelegateStatus != SeriesVipWithIaaBottomActionDelegateStatus.PREVIEW_CURRENT_DOUBLE) {
            z2 = false;
        }
        if (z && z2) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                Aweme aweme4 = this.LIZLLL;
                if (aweme4 != null && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme4)) != null) {
                    j = previewConfigLJIJI.endTime;
                } else {
                    j = 0;
                }
                if (param.LJ() >= j && (aweme = this.LIZLLL) != null && (adChargePassiveUnlockConfig = aweme.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig = adChargePassiveUnlockConfig.trialBtnConfig) != null) {
                    LJJIJ(passiveUnlockBtnConfig.vipBuySchema);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, kotlin.Unit] */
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
        int i = C1691910u1K.LIZ[this.LJIIJ.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        if (duxTextView != null) {
                            duxTextView.setText("取消");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(duxTextView, 3328));
                        }
                        if (duxTextView2 != null) {
                            duxTextView2.setText("即将进入广告");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(duxTextView2, 3329));
                        }
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    return;
                }
                return;
            }
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                CallResult callResult2 = callScope2.getCallResult();
                if (duxTextView != null) {
                    duxTextView.setText("取消");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(this, duxTextView, 80));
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
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS37S0200000_24(this, duxTextView2, 81));
                }
                callResult2.value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
            return;
        }
        if (duxTextView != null && (aweme2 = this.LIZLLL) != null && (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.flowBottomButtons) != null && (entertainmentButtonInfo2 = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
            duxTextView.setText(entertainmentButtonInfo2.text);
            if (HarWithSeriesVipExperiment.LIZ().length() > 0 && entertainmentButtonInfo2.type == 2 && C1696440u8d.LIZ()) {
                duxTextView.setText(HarWithSeriesVipExperiment.LIZ());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfo2, 49));
        }
        if (duxTextView2 == null || (aweme = this.LIZLLL) == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null || (entertainmentButtonInfo = list.get(1)) == null) {
            return;
        }
        duxTextView2.setText(entertainmentButtonInfo.text);
        if (HarWithSeriesVipExperiment.LIZ().length() > 0 && entertainmentButtonInfo.type == 2 && C1696440u8d.LIZ()) {
            duxTextView2.setText(HarWithSeriesVipExperiment.LIZ());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS7S0300000_6(duxTextView2, this, entertainmentButtonInfo, 50));
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        C1681250tk8 c1681250tk8;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        ViewModelProvider viewModelProviderLIZIZ = C549080LYp.LIZIZ(qContext.activity());
        if (viewModelProviderLIZIZ != null) {
            c1681250tk8 = (C1681250tk8) viewModelProviderLIZIZ.get(C1681250tk8.class);
        } else {
            c1681250tk8 = null;
        }
        this.LJIJJ = c1681250tk8;
        this.LJIIZILJ = 0;
        this.LJIJ = 0;
        this.LJIJI = 0;
        this.LJIIIIZZ = (C1691750u14) ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        FragmentManager supportFragmentManager = qContext.activity().getSupportFragmentManager();
        this.LJIILLIIL = supportFragmentManager;
        if (supportFragmentManager != null) {
            supportFragmentManager.addFragmentOnAttachListener(this.LJIILL);
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycle = lifecycleOwnerLJ.getLifecycle()) != null) {
            lifecycle.addObserver(this.LJIILJJIL);
        }
    }
}
