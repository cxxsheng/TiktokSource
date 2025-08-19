package X;

import android.view.accessibility.AccessibilityManager;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteExternalEventListenersManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteFunctionSwitchManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteVolumeObserverManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.settings.MuteOpenDouyinApplyOnAccessibilitySettings;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.VolumeChangeObserver;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249941Cv7 implements InterfaceC2249921Cv5, InterfaceC2249861Cuz {
    public static final C2249941Cv7 a = new C2249941Cv7();
    public static boolean b;
    public static boolean c;
    public static boolean d;

    static {
        C2250061CvJ.LIZ();
        b = true;
    }

    public static void LIZ() {
        C2250011CvE.LIZ(true, null, 0, Boolean.FALSE);
        c = true;
    }

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterBackground() {
        MuteVolumeObserverManager muteVolumeObserverManager = MuteVolumeObserverManager.a;
        VolumeChangeObserver volumeChangeObserverLIZLLL = MuteVolumeObserverManager.LIZLLL();
        if (volumeChangeObserverLIZLLL != null) {
            volumeChangeObserverLIZLLL.LIZLLL();
        }
    }

    public static void LIZIZ() {
        String str;
        boolean zLIZIZ = C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("switch_status", MuteFunctionSwitchManager.LIZ() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_cold", b ? 1 : 0);
        if (zLIZIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_accessibility_mode", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("silence_launch_app", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteColdLaunchManager", "com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteColdLaunchManager", "postSilenceLaunchAppEvent", "()V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterForeground() {
        MuteVolumeObserverManager muteVolumeObserverManager = MuteVolumeObserverManager.a;
        MuteVolumeObserverManager.LIZIZ(new C0H3C() { // from class: X.1CvA
            @Override // X.C0H3C
            public final void LIZ(int i) {
                if (C2249841Cux.b) {
                    C2250011CvE.LIZ(false, "volume_button", 6, Boolean.TRUE);
                }
            }
        });
        if (b) {
            MuteExternalEventListenersManager muteExternalEventListenersManager = MuteExternalEventListenersManager.a;
            ITeenModeService.DefaultImpls.addTeenModeStatusListener$default((ITeenModeService) MuteExternalEventListenersManager.i.getValue(), new TeenModeStatusListener[]{new TeenModeStatusListener() { // from class: X.1Cv9
                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onReceiveServerStatus(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onTeenModeStatusChange(boolean z) {
                    if (z) {
                        C2250011CvE.LIZ(false, "special_mode", 7, Boolean.TRUE);
                    }
                    C2249941Cv7.d = true;
                }
            }}[0], false, 2, null);
            AccessibilityManager.TouchExplorationStateChangeListener[] touchExplorationStateChangeListenerArr = {new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: X.1CvB
                @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
                public final void onTouchExplorationStateChanged(boolean z) {
                    if (z) {
                        C2250011CvE.LIZ(false, "special_mode", 8, Boolean.TRUE);
                    }
                }
            }};
            if (!MuteOpenDouyinApplyOnAccessibilitySettings.LIZ()) {
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = touchExplorationStateChangeListenerArr[0];
                AccessibilityManager accessibilityManager = (AccessibilityManager) MuteExternalEventListenersManager.j.getValue();
                if (accessibilityManager != null) {
                    accessibilityManager.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                }
            }
            ((IXrtcProxyService) MuteExternalEventListenersManager.k.getValue()).LJJ(new InterfaceC1837770xoa[]{new InterfaceC1837770xoa() { // from class: X.1CvC
                @Override // X.InterfaceC1837770xoa
                public final void LIZ() {
                }

                @Override // X.InterfaceC1837770xoa
                public final void LIZJ(boolean z) {
                }

                @Override // X.InterfaceC1837770xoa
                public final void onCallEnd() {
                }

                @Override // X.InterfaceC1837770xoa
                public final void LIZIZ(boolean z) {
                    C2250011CvE.LIZ(false, "special_mode", 9, Boolean.TRUE);
                }
            }}[0]);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        IPerfService.Companion companion = IPerfService.Companion;
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            IPerfService.Companion.getClass();
            if (IPerfService.Companion.LIZ().isLowDeviceOpt(1)) {
                ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.1CvD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2249941Cv7 c2249941Cv7 = C2249941Cv7.a;
                        C2249941Cv7.LIZIZ();
                    }
                });
            } else {
                LIZIZ();
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // X.InterfaceC2249921Cv5
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            C2250011CvE.LIZ(false, "special_mode", 5, Boolean.TRUE);
        }
    }
}
