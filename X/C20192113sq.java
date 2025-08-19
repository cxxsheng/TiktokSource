package X;

import Y.ARunnableS34S0101000_4;
import android.os.SystemClock;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.RecommendFeedAIHelper;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.GoldenHouse;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.experiment.CheckExitAppFeedReplaceConfig;
import com.ss.android.ugc.aweme.feed.experiment.CheckExitAppFeedReplaceOpt;
import com.ss.android.ugc.aweme.feed.location.LocationService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedNegativeFeedbackChecker;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.NoNetDetectHelper;
import com.ss.android.ugc.aweme.feed.service.ILocationService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.13sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20192113sq implements ViewPager.OnPageChangeListener {
    public int a = -1;
    public final /* synthetic */ C20234413zf b;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-recommend_feed_tryToLocate_first_refirst_index", "");
        try {
            LIZ(i);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    public C20192113sq(C20234413zf c20234413zf) {
        this.b = c20234413zf;
    }

    public final void LIZ(final int i) {
        ILocationService iLocationServiceLIZIZ;
        boolean z;
        String aid;
        Integer numValueOf;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocationService.class, false);
        if (serviceFromMap != null) {
            iLocationServiceLIZIZ = (ILocationService) serviceFromMap;
        } else {
            iLocationServiceLIZIZ = LocationService.LIZIZ();
        }
        iLocationServiceLIZIZ.LIZ(i, TokenCert.with("bpea-recommend_feed_tryToLocate_first_refirst_index"));
        C1022650cbs c1022650cbs = this.b.w;
        if (c1022650cbs != null && i > c1022650cbs.LIZ) {
            c1022650cbs.LIZ = i;
        }
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        if ((!zIsTeenModeON && !zIsGuestMode) || ABManager.getInstance().getIntValue(false, "quit_applist_when_teenmode_gestmode", 31744, 1) == 0) {
            ComplianceServiceProvider.businessService().appListPermissionManager().LIZ(this.b.requireContext(), i, new C20192213sr(this, i));
        }
        if (i == 5) {
            EventBus.getDefault().post(new Object() { // from class: X.0UEV
            });
        }
        C1318760kJT c1318760kJT = this.b.x;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "FEED_SCROLL");
        }
        this.a = i;
        final C20234113zc c20234113zc = this.b.E;
        if (c20234113zc != null) {
            c20234113zc.LIZIZ();
            c20234113zc.e++;
            if (((Boolean) CheckExitAppFeedReplaceOpt.LIZ.getValue()).booleanValue()) {
                final C20169113p8 c20169113p8 = (C20169113p8) CheckExitAppFeedReplaceConfig.LIZIZ.getValue();
                if (c20234113zc.e >= c20169113p8.LIZJ()) {
                    ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.13p7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            float fFloatValue;
                            Float value;
                            SmartService service = SmartServiceManager.Companion.instance().getService(c20169113p8.LIZIZ());
                            if (service != null && service.enable()) {
                                SmartOutputData smartOutputDataLJII = service.LJII();
                                if (smartOutputDataLJII != null && (value = smartOutputDataLJII.getValue()) != null) {
                                    fFloatValue = value.floatValue();
                                } else {
                                    fFloatValue = -1.0f;
                                }
                                if (fFloatValue >= c20169113p8.LIZ()) {
                                    InterfaceC20168913p6 interfaceC20168913p6 = c20234113zc.a;
                                    int iLJFF = c20169113p8.LJFF();
                                    String strLJI = c20169113p8.LJI();
                                    HashMap map = new HashMap();
                                    map.put("only_normal_video", String.valueOf(c20169113p8.LJ()));
                                    interfaceC20168913p6.lM(strLJI, iLJFF, 16, map);
                                }
                            }
                        }
                    });
                }
            }
        }
        this.b.C = i;
        if (C428901eu.LIZ()) {
            C20234413zf c20234413zf = this.b;
            if (c20234413zf.f4122O != null) {
                if (c20234413zf.v.getCurrentAwemeId().equalsIgnoreCase(this.b.f4122O.getItems().get(this.b.f4122O.getItems().size() - 1).getAid())) {
                    DuxToastV2.INSTANCE.LJI(this.b.getActivity(), new DuxToastContent.DuxToastTextContent("缓存视频已看完"), new C954403hT(C20234413zf.UV(32, this.b.getContext())), new DuxToastTopLocation(0, C20234413zf.UV(64, this.b.getContext())));
                    this.b.M = false;
                }
                if (this.b.v.getCurrentAwemeId().equalsIgnoreCase(this.b.N)) {
                    OfflineReportEvent.LJJLL = SystemClock.elapsedRealtime();
                    OfflineReportEvent.LJJZZI = true;
                }
                if (OfflineReportEvent.LJJZZI) {
                    int size = ((AbstractC1023460cdB) this.b.r.getModel()).getItems().size();
                    C20234413zf c20234413zf2 = this.b;
                    if (size > c20234413zf2.C + 1) {
                        String aid2 = ((Aweme) ((AbstractC1023460cdB) c20234413zf2.r.getModel()).getItems().get(this.b.C + 1)).getAid();
                        Objects.requireNonNull(aid2);
                        if (aid2.equalsIgnoreCase(this.b.N)) {
                            OfflineReportEvent.LJIILL("pull_down_return");
                            OfflineReportEvent.LJJZZI = false;
                        }
                    }
                }
            }
        }
        if (i != 0) {
            if (i > 0) {
                try {
                    if (i == this.b.v.getAdapter().getCount() - 1) {
                        z = true;
                        NoNetDetectHelper.LIZIZ.set(Boolean.valueOf(z).booleanValue());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.FeedRecommendFragment$10", "com_ss_android_ugc_aweme_feed_ui_FeedRecommendFragment$10_actual_fork_by_bpea_onPageSelected", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            z = false;
            NoNetDetectHelper.LIZIZ.set(Boolean.valueOf(z).booleanValue());
        } else {
            z = true;
            NoNetDetectHelper.LIZIZ.set(Boolean.valueOf(z).booleanValue());
        }
        final Aweme item = this.b.v.getItem(i);
        if (item != null) {
            GoldenHouse.LIZ().LJJIIZ().LIZIZ(i, this.b.v.getItemCount(), item, this.b.v.getItem(i + 1));
        }
        GoldenHouse.LIZ().LJJIIJ(i, item);
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.07vK
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = i;
                Aweme aweme = item;
                CallScope callScope = (CallScope) obj;
                callScope.on(2, new ARunnableS34S0101000_4(i2, aweme, 0));
                return callScope.onDefault(new ARunnableS34S0101000_4(i2, aweme, 1));
            }
        });
        if (SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
            RecommendFeedAIHelper recommendFeedAIHelper = RecommendFeedAIHelper.LIZ;
            List<Aweme> listVV = this.b.VV();
            C13WN callback = this.b.R;
            recommendFeedAIHelper.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (item != null && listVV != null && i >= 0) {
                RecommendFeedAIHelper.LIZJ = new C1021120cZP(i, item);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SmartClientHelper - onPageSelectedDecisionPoint：position = ");
                sb.append(i);
                System.out.print((Object) StringBuilderCache.release(sb));
                if (i > RecommendFeedAIHelper.LJ) {
                    if (i < listVV.size()) {
                        C1021150cZS c1021150cZS = RecommendFeedAIHelper.LJII.get(listVV.get(i).getAid());
                        if (c1021150cZS != null) {
                            numValueOf = Integer.valueOf(c1021150cZS.LIZIZ);
                        } else {
                            numValueOf = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SmartClientHelper - onPageSelectedDecisionPoint： selectStatus = ");
                        sb2.append(numValueOf);
                        System.out.print((Object) StringBuilderCache.release(sb2));
                        if (numValueOf == null || numValueOf.intValue() <= 2) {
                            RecommendFeedAIHelper.LIZ(i, item, listVV, callback);
                        }
                    } else {
                        System.out.print((Object) "SmartClientHelper - onPageSelectedDecisionPoint：position < feedList.size");
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("SmartClientHelper - onPageSelectedDecisionPoint：position < mLastPosition , position = ");
                    sb3.append(i);
                    sb3.append(" , lastPosition = ");
                    sb3.append(RecommendFeedAIHelper.LJ);
                    System.out.print((Object) StringBuilderCache.release(sb3));
                }
                RecommendFeedAIHelper.LJ = i;
            }
            this.b.gW();
        }
        FeedNegativeFeedbackChecker feedNegativeFeedbackChecker = this.b.F;
        if (feedNegativeFeedbackChecker != null && item != null) {
            feedNegativeFeedbackChecker.LIZJ(item);
        }
        Set<String> set = C471450IUa.LIZ;
        if (item != null && (aid = item.getAid()) != null && !StringsKt__StringsKt.isBlank(aid)) {
            Set<String> set2 = C471450IUa.LIZ;
            if (!CollectionsKt___CollectionsKt.contains(set2, item.getAid())) {
                SettingsManager settingsManager = SettingsManager.getInstance();
                C0UOR c0uor = C0UOP.LIZ;
                C0UOR c0uor2 = (C0UOR) settingsManager.getValueSafely("user_applog_flush_config", C0UOR.class, c0uor);
                if (c0uor2 != null) {
                    c0uor = c0uor2;
                }
                if (Feed0VVManagerUtils.LIZ() < c0uor.LIZ() && set2.size() < c0uor.LIZJ()) {
                    String aid3 = item.getAid();
                    Intrinsics.checkNotNull(aid3);
                    set2.add(aid3);
                    if (C14KP.LIZIZ().intValue() >= 3) {
                        AppLog.flush();
                    }
                }
            }
        }
        this.b.RV(i);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        if (i == this.a && f < 1.0E-10f) {
            this.a = -1;
        }
        if (i == 0) {
            this.b.RV(i);
        }
    }
}
