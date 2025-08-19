package X;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.settings.LiveFeedMultiTabDreamOptConfig;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveKmpPerformanceSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabRequestSplitOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabChannelNitaViewInfo;
import com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabFeedChannelPreloadManager$bootPreload$1;
import com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabFeedChannelPreloadManager$bootPreloadNew$1;
import com.ss.android.ugc.aweme.xtab.newtab.preload.MODE;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0aIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933560aIB {
    public static volatile Set<String> LIZ;
    public static volatile Set<String> LIZIZ;
    public static boolean LIZLLL;
    public static Deferred<? extends C09I5<LiveTabFeedChannelResponse>> LJ;
    public static Deferred<? extends C09I5<LiveTabFeedChannelResponse>> LJFF;
    public static boolean LJII;
    public static C928840aAZ LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final C932860aH3 LJI = (C932860aH3) LiveKmpPerformanceSetting.LIZIZ.getValue();

    public static void LIZJ() {
        if (!LiveTabPerformanceOptSetting.LIZ(1)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (LIZLLL) {
            return;
        }
        LiveTabChannelNitaViewInfo[] liveTabChannelNitaViewInfoArrValues = LiveTabChannelNitaViewInfo.values();
        ArrayList arrayList = new ArrayList();
        for (LiveTabChannelNitaViewInfo liveTabChannelNitaViewInfo : liveTabChannelNitaViewInfoArrValues) {
            if (liveTabChannelNitaViewInfo.getMode() == MODE.BOOT) {
                arrayList.add(liveTabChannelNitaViewInfo);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadLayout start nitaViewInfos:");
        sb.append(arrayList.size());
        C932530aGW.LIZ("LiveTabPreloadManager", StringBuilderCache.release(sb));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LiveTabChannelNitaViewInfo liveTabChannelNitaViewInfo2 = (LiveTabChannelNitaViewInfo) it.next();
            if (!linkedHashSet.contains(liveTabChannelNitaViewInfo2.getViewTag())) {
                C934080aJ1 c934080aJ1 = new C934080aJ1(liveTabChannelNitaViewInfo2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addNitaView tag: ");
                sb2.append(liveTabChannelNitaViewInfo2.getViewTag());
                sb2.append(", nitaView: ");
                sb2.append(c934080aJ1);
                C932530aGW.LIZ("LiveTabPreloadManager", StringBuilderCache.release(sb2));
                Nita.INSTANCE.addNitaView(c934080aJ1);
                linkedHashSet.add(liveTabChannelNitaViewInfo2.getViewTag());
            }
        }
        C932530aGW.LIZ("LiveTabPreloadManager", "preloadLayout end ");
        C932530aGW.LIZ("LiveTabPreloadManager", "preCreateView start ");
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            Nita.INSTANCE.preCreateView(str, 1, null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preCreateView tag:");
            sb3.append(str);
            sb3.append(' ');
            C932530aGW.LIZ("LiveTabPreloadManager", StringBuilderCache.release(sb3));
        }
        LIZ = linkedHashSet;
        C932530aGW.LIZ("LiveTabPreloadManager", "preCreateView end cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public static void LIZLLL() {
        if (!LiveTabPerformanceOptSetting.LIZ(1024) || LIZLLL) {
            return;
        }
        C565910M1i.LIZ.getClass();
        Activity mainActivity = ActivityStack.getMainActivity();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inflate start, context=");
        sb.append(mainActivity);
        C932530aGW.LJ("LiveTabFeedStatusViewPreloadHelper", StringBuilderCache.release(sb));
        if (mainActivity != null) {
            DmtStatusView dmtStatusView = new DmtStatusView(mainActivity);
            C0B58 c0b58 = new View.OnClickListener() { // from class: X.0B58
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C0B58.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C0B58 c0b582, View view) {
                    Function0<Boolean> function0;
                    Function0<Boolean> function02;
                    c0b582.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("statusView click ");
                    SoftReference<Function0<Boolean>> softReference = C565910M1i.LIZJ;
                    String simpleName = null;
                    if (softReference != null) {
                        function0 = softReference.get();
                    } else {
                        function0 = null;
                    }
                    sb2.append(function0);
                    C932530aGW.LJ("LiveTabFeedStatusViewPreloadHelper", StringBuilderCache.release(sb2));
                    SoftReference<Function0<Boolean>> softReference2 = C565910M1i.LIZJ;
                    if (softReference2 != null && (function02 = softReference2.get()) != null) {
                        function02.invoke();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(c0b582.toString());
                            sb3.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.pre1.LiveTabFeedStatusViewPreloadHelper$createDmtStatusView$clickListener$1", "com_ss_android_ugc_aweme_xtab_newtab_preload_LiveTabFeedStatusViewPreloadHelper$createDmtStatusView$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(mainActivity);
            builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(mainActivity, R.drawable.__res_0x7f0840bf));
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, c0b58);
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(mainActivity);
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setColorMode(1);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.setUseScreenHeight(mainActivity.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
            dmtStatusView.setForceDarkTheme(Boolean.TRUE);
            C565910M1i.LIZIZ = new SoftReference<>(dmtStatusView);
        }
    }

    public static void LJFF() {
        if (!LiveTabPerformanceOptSetting.LIZ(16384)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LiveTabChannelNitaViewInfo[] liveTabChannelNitaViewInfoArrValues = LiveTabChannelNitaViewInfo.values();
        ArrayList arrayList = new ArrayList();
        for (LiveTabChannelNitaViewInfo liveTabChannelNitaViewInfo : liveTabChannelNitaViewInfoArrValues) {
            if (liveTabChannelNitaViewInfo.getMode() == MODE.SCENE) {
                arrayList.add(liveTabChannelNitaViewInfo);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadSubFeedLayout start nitaViewInfos:");
        sb.append(arrayList.size());
        C932530aGW.LIZ("LiveTabPreloadManager", StringBuilderCache.release(sb));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LiveTabChannelNitaViewInfo liveTabChannelNitaViewInfo2 = (LiveTabChannelNitaViewInfo) it.next();
            if (!linkedHashSet.contains(liveTabChannelNitaViewInfo2.getViewTag())) {
                C934080aJ1 c934080aJ1 = new C934080aJ1(liveTabChannelNitaViewInfo2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryPreloadSubFeedLayout addNitaView tag: ");
                sb2.append(liveTabChannelNitaViewInfo2.getViewTag());
                sb2.append(", nitaView: ");
                sb2.append(c934080aJ1);
                C932530aGW.LIZ("LiveTabPreloadManager", StringBuilderCache.release(sb2));
                Nita.INSTANCE.addNitaView(c934080aJ1);
                linkedHashSet.add(liveTabChannelNitaViewInfo2.getViewTag());
            }
        }
        C932530aGW.LIZ("LiveTabPreloadManager", "tryPreloadSubFeedLayout end ");
        C932530aGW.LIZ("LiveTabPreloadManager", "tryPreloadSubFeedLayout preCreateView start ");
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            Nita.INSTANCE.preCreateView(str, 1, null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryPreloadSubFeedLayout preCreateView tag:");
            sb3.append(str);
            sb3.append(' ');
            C932530aGW.LIZ("LiveTabPreloadManager", StringBuilderCache.release(sb3));
        }
        LIZIZ = linkedHashSet;
        C932530aGW.LIZ("LiveTabPreloadManager", "tryPreloadSubFeedLayout preCreateView end cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public static String LIZIZ(Bundle bundle) {
        if (bundle != null && bundle.containsKey("boot_preload_tab_name")) {
            String string = bundle.getString("boot_preload_tab_name");
            if (string == null) {
                return C932210aG0.LJIIIZ.LIZIZ;
            }
            return string;
        }
        return C932210aG0.LJIIIZ.LIZIZ;
    }

    public static C933170aHY LIZ(Bundle bundle) {
        int i;
        String string;
        C0APH c0aph = new C0APH();
        if (bundle != null && bundle.containsKey("boot_preload_tab_id")) {
            i = bundle.getInt("boot_preload_tab_id");
        } else {
            i = C932210aG0.LJIIIZ.LIZ;
        }
        c0aph.LIZ = i;
        c0aph.LIZJ = LIZIZ(bundle);
        if (bundle == null || !bundle.containsKey("boot_preload_tab_event") || (string = bundle.getString("boot_preload_tab_event")) == null) {
            string = C932210aG0.LJIIIZ.LIZJ;
        }
        c0aph.LJFF = string;
        return new C933170aHY(null, null, null, null, c0aph, 0, null, false, null, 495);
    }

    @JvmStatic
    public static final void LJ(Bundle bundle, String str) {
        String str2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (!LiveFeedMultiTabDreamOptConfig.LIZ() || !LiveTabPerformanceOptSetting.LIZ(2)) {
            return;
        }
        if (!LIZJ.compareAndSet(false, true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryBootPreload caller:");
            sb.append(str);
            sb.append(" return bootPreload true task:");
            sb.append(LJ);
            sb.append(", revisitPreloadTask:");
            sb.append(LJFF);
            C932530aGW.LJ("LiveTabPreloadManager", StringBuilderCache.release(sb));
            return;
        }
        if (LiveTabRequestSplitOptSetting.LIZ()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))), null, null, new LiveTabFeedChannelPreloadManager$bootPreloadNew$1(str2, bundle, RefreshMethod.BOOT_PRELOAD, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LiveTabFeedChannelPreloadManager$bootPreload$1(str2, RefreshMethod.BOOT_PRELOAD, bundle, null), 3, null);
        }
    }
}
