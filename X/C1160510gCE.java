package X;

import android.app.Activity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.0gCE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160510gCE extends EmptyLifecycleCallback implements InterfaceC1158750g9O {
    public final String a = "LuckyCatPedometerConfig";

    @Override // X.InterfaceC1158750g9O
    public final boolean isInit() {
        return C1160520gCF.LJ.LIZ();
    }

    public C1160510gCE() {
        C1147990fs2.LIZLLL("LuckyCatPedometerConfig", "LuckyCatPedometerConfig() init");
        LifecycleSDK.registerAppLifecycleCallback(this);
        EventBusWrapper.register(this);
    }

    public static boolean LJIJ() {
        if (!TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && !ComplianceServiceProvider.businessService().isGuestMode() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1158750g9O
    public final int LIZ() {
        InterfaceC1160840gCl interfaceC1160840gCl;
        C1160570gCK c1160570gCK = C1160810gCi.LIZ;
        if (C1160520gCF.LJ.LIZ() && (interfaceC1160840gCl = c1160570gCK.LIZJ) != null) {
            return interfaceC1160840gCl.LIZ();
        }
        return -1;
    }

    @Override // X.InterfaceC1158750g9O
    public final int LIZJ() {
        InterfaceC1160840gCl interfaceC1160840gCl;
        C1160570gCK c1160570gCK = C1160810gCi.LIZ;
        if (C1160520gCF.LJ.LIZ() && (interfaceC1160840gCl = c1160570gCK.LIZJ) != null) {
            return interfaceC1160840gCl.LIZJ();
        }
        return -1;
    }

    @Override // X.InterfaceC1158750g9O
    public final void LJIIZILJ() {
        C1160570gCK c1160570gCK = C1160810gCi.LIZ;
        if (C1160520gCF.LJ.LIZ()) {
            if (c1160570gCK.LIZ != null) {
                C1160820gCj.LIZ.LJII = null;
            }
            C1160500gCD.LIZ.onAppLogEvent("ug_sdk_pedometer_stop_monitor_event", new JSONObject());
            C1160470gCA.LIZ("PedometerManager", "stop_monitor_event");
        }
    }

    @Override // X.InterfaceC1158750g9O
    public final boolean isSupport() {
        C1160570gCK c1160570gCK = C1160810gCi.LIZ;
        if (!C1160520gCF.LJ.LIZ()) {
            C1160440gC7.LIZIZ("not_init", false);
            C1160470gCA.LIZ("PedometerManager", "is support: false, not init");
            return false;
        }
        InterfaceC1160840gCl interfaceC1160840gCl = c1160570gCK.LIZJ;
        if (interfaceC1160840gCl == null) {
            C1160440gC7.LIZIZ("real_pedometer_null", false);
            C1160470gCA.LIZ("PedometerManager", "is support: false, real_pedometer_null");
            return false;
        }
        boolean zIsSupport = interfaceC1160840gCl.isSupport();
        if (!zIsSupport) {
            return C1160530gCG.LIZ(c1160570gCK.LIZLLL).LIZ.getBoolean("key_sensor_is_support", false);
        }
        return zIsSupport;
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        if (LJIJ()) {
            Task.callInBackground(new Callable() { // from class: X.0gCX
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1160580gCL.LIZIZ();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        if (LJIJ()) {
            Task.callInBackground(new Callable() { // from class: X.0gCY
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1160580gCL.LIZ();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Subscribe
    public final void onGuestModeChangeEvent(GuestModeChangeEvent guestModeChangeEvent) {
        Boolean boolValueOf;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestModeChangeEvent, ");
        if (guestModeChangeEvent != null) {
            boolValueOf = Boolean.valueOf(guestModeChangeEvent.getStatus());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1147990fs2.LIZLLL(str, StringBuilderCache.release(sb));
        if (guestModeChangeEvent != null) {
            boolean z = !guestModeChangeEvent.getStatus();
            if (C1160520gCF.LJ.LIZ()) {
                if (z) {
                    C1160580gCL.LIZ();
                } else {
                    C1160580gCL.LIZIZ();
                }
            }
        }
    }

    @Subscribe
    public final void onTeenModeChangeEvent(TeenageModeChangeEvent teenageModeChangeEvent) {
        Boolean boolValueOf;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTeenModeChangeEvent, ");
        if (teenageModeChangeEvent != null) {
            boolValueOf = Boolean.valueOf(teenageModeChangeEvent.getStatus());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1147990fs2.LIZLLL(str, StringBuilderCache.release(sb));
        if (teenageModeChangeEvent != null) {
            boolean z = !teenageModeChangeEvent.getStatus();
            if (C1160520gCF.LJ.LIZ()) {
                if (z) {
                    C1160580gCL.LIZ();
                } else {
                    C1160580gCL.LIZIZ();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0gCH] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0gCf] */
    @Override // X.InterfaceC1158750g9O
    public final void LJII(final InterfaceC1160070gBW interfaceC1160070gBW) {
        final ?? r4 = new InterfaceC1160880gCp() { // from class: X.0gCf
            @Override // X.InterfaceC1160880gCp
            public final void LIZ(int i) {
                InterfaceC1160070gBW interfaceC1160070gBW2 = interfaceC1160070gBW;
                if (interfaceC1160070gBW2 != null) {
                    interfaceC1160070gBW2.LIZ(i);
                }
            }
        };
        C1160570gCK c1160570gCK = C1160810gCi.LIZ;
        if (C1160520gCF.LJ.LIZ()) {
            final C1160630gCQ c1160630gCQ = c1160570gCK.LIZ;
            if (c1160630gCQ != null) {
                final ?? r2 = new InterfaceC1160880gCp() { // from class: X.0gCH
                    public final /* synthetic */ C1160570gCK LIZIZ = C1160810gCi.LIZ;

                    @Override // X.InterfaceC1160880gCp
                    public final void LIZ(int i) {
                        InterfaceC1160840gCl interfaceC1160840gCl = this.LIZIZ.LIZJ;
                        if (!(interfaceC1160840gCl instanceof C1160630gCQ)) {
                            i = interfaceC1160840gCl.LIZ();
                        }
                        r4.LIZ(i);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("current :");
                        sb.append(i);
                        StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("current :");
                        sb2.append(i);
                        C1160470gCA.LIZ("pedometer", StringBuilderCache.release(sb2));
                    }
                };
                C1160820gCj.LIZ.LJII = new C1160750gCc(c1160630gCQ, r2);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SystemPedometer_startStepMonitor");
                transmitHandler.post(new Runnable() { // from class: X.0gCZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1160880gCp interfaceC1160880gCp = r2;
                        if (interfaceC1160880gCp != null) {
                            interfaceC1160880gCp.LIZ(c1160630gCQ.LIZ());
                        }
                    }
                });
            }
            C1160500gCD.LIZ.onAppLogEvent("ug_sdk_pedometer_start_monitor_event", new JSONObject());
            C1160470gCA.LIZ("PedometerManager", "start_monitor_event");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0174  */
    /* JADX WARN: Type inference failed for: r0v77, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0gCM] */
    @Override // X.InterfaceC1158750g9O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(final X.InterfaceC1160900gCr r16) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1160510gCE.LJIIL(X.0gCr):void");
    }
}
