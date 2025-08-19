package X;

import android.text.TextUtils;
import androidx.arch.core.util.Function;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdSDKMonitorDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.18Xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21343218Xr {
    public static volatile C21343218Xr LIZLLL = null;
    public static volatile boolean LJ = true;
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile int LIZJ;

    public static String LIZIZ() {
        String str = C18WZ.LIZ;
        return String.valueOf(1385);
    }

    public final boolean LJ() {
        if (this.LIZ && LJ) {
            return true;
        }
        return false;
    }

    public static C21343218Xr LIZJ() {
        if (LIZLLL == null) {
            synchronized (C21343218Xr.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C21343218Xr();
                }
            }
        }
        return LIZLLL;
    }

    public final synchronized void LIZLLL(final InterfaceC21343918Xy interfaceC21343918Xy) {
        if (!LJ()) {
            return;
        }
        if (C18WZ.LIZ() != null && C18WZ.LIZIZ() != null) {
            C21360018bj c21360018bjLIZ = C18WZ.LIZ();
            if (c21360018bjLIZ != null) {
                String strLIZLLL = c21360018bjLIZ.LIZLLL();
                String strLJFF = C18WZ.LIZ().LJFF();
                String strLIZIZ = c21360018bjLIZ.LIZIZ();
                if (!TextUtils.isEmpty(strLIZLLL) && !TextUtils.isEmpty(strLJFF) && !TextUtils.isEmpty(strLIZIZ)) {
                    if (this.LIZIZ) {
                        LIZ(interfaceC21343918Xy, true);
                        return;
                    }
                    if (this.LIZJ <= 5) {
                        C18X2 c18x2LIZ = C18X2.LIZ();
                        Runnable runnable = new Runnable() { // from class: X.18Xs
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    if (!this.b.LIZIZ) {
                                        C18XD.LIZ("service_splash_sdk_monitor_init", "duration", new Function() { // from class: X.18Xt
                                            @Override // androidx.arch.core.util.Function
                                            public final Object apply(Object obj) {
                                                IAdSDKMonitorDepend iAdSDKMonitorDepend = (IAdSDKMonitorDepend) C1571770qtY.a.getService(IAdSDKMonitorDepend.class);
                                                if (iAdSDKMonitorDepend != null) {
                                                    String str = C18WZ.LIZ;
                                                    iAdSDKMonitorDepend.registerSDKMonitor(1385, "3.1.34-rc.2", null, null, null);
                                                    return null;
                                                }
                                                return null;
                                            }
                                        });
                                    }
                                    this.b.LIZIZ = true;
                                    this.b.LIZJ = 0;
                                    C21343218Xr c21343218Xr = this.b;
                                    InterfaceC21343918Xy interfaceC21343918Xy2 = interfaceC21343918Xy;
                                    c21343218Xr.getClass();
                                    C21343218Xr.LIZ(interfaceC21343918Xy2, true);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.mon.SplashAdMonitor$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    if ((th instanceof ClassNotFoundException) || (th instanceof NoClassDefFoundError)) {
                                        C21343218Xr.LJ = false;
                                    }
                                    this.b.LIZIZ = false;
                                    C21343218Xr c21343218Xr2 = this.b;
                                    InterfaceC21343918Xy interfaceC21343918Xy3 = interfaceC21343918Xy;
                                    c21343218Xr2.getClass();
                                    C21343218Xr.LIZ(interfaceC21343918Xy3, false);
                                    this.b.LIZJ++;
                                }
                            }
                        };
                        if (c18x2LIZ.LIZ == null) {
                            c18x2LIZ.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(2);
                        }
                        c18x2LIZ.LIZ.submit(runnable);
                        return;
                    }
                    LIZ(interfaceC21343918Xy, false);
                    return;
                }
            }
            this.LIZIZ = false;
            LIZ(interfaceC21343918Xy, false);
            return;
        }
        LIZ(interfaceC21343918Xy, false);
    }

    public static void LIZ(InterfaceC21343918Xy interfaceC21343918Xy, boolean z) {
        if (interfaceC21343918Xy == null) {
            return;
        }
        if (z) {
            interfaceC21343918Xy.onSuccess();
        } else {
            interfaceC21343918Xy.onFail();
        }
    }

    public final void LJFF(final String str, final JSONObject jSONObject) {
        if (!LJ()) {
            return;
        }
        if (!this.LIZIZ) {
            LIZLLL(new InterfaceC21343918Xy() { // from class: X.18Xv
                public final /* synthetic */ JSONObject LIZJ = null;

                @Override // X.InterfaceC21343918Xy
                public final void onFail() {
                }

                @Override // X.InterfaceC21343918Xy
                public final void onSuccess() {
                    this.LIZLLL.getClass();
                    SDKMonitorUtils.getInstance(C21343218Xr.LIZIZ()).monitorDuration(str, jSONObject, this.LIZJ);
                }
            });
        } else {
            SDKMonitorUtils.getInstance(LIZIZ()).monitorDuration(str, jSONObject, null);
        }
    }

    public final void LJI(final String str, final JSONObject jSONObject, final JSONObject jSONObject2) {
        if (!LJ()) {
            return;
        }
        if (this.LIZIZ) {
            SDKMonitorUtils.getInstance(LIZIZ()).monitorEvent(str, jSONObject, jSONObject2, null);
        } else {
            LIZLLL(new InterfaceC21343918Xy() { // from class: X.18Xw
                public final /* synthetic */ JSONObject LIZLLL = null;

                @Override // X.InterfaceC21343918Xy
                public final void onFail() {
                }

                @Override // X.InterfaceC21343918Xy
                public final void onSuccess() {
                    this.LJ.getClass();
                    SDKMonitorUtils.getInstance(C21343218Xr.LIZIZ()).monitorEvent(str, jSONObject, jSONObject2, this.LIZLLL);
                }
            });
        }
    }

    public final void LJIIIIZZ(final int i, final String str, final JSONObject jSONObject, final JSONObject jSONObject2) {
        C565940M1l.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: X.18Xx
            @Override // java.lang.Runnable
            public final void run() {
                C21343218Xr c21343218Xr = this.a;
                String str2 = str;
                int i2 = i;
                JSONObject jSONObject3 = jSONObject;
                JSONObject jSONObject4 = jSONObject2;
                if (c21343218Xr.LJ()) {
                    c21343218Xr.LJII(str2, i2, jSONObject3, jSONObject4);
                }
            }
        });
    }

    public final void LJII(final String str, int i, final JSONObject jSONObject, final JSONObject jSONObject2) {
        if (!LJ()) {
            return;
        }
        if (!this.LIZIZ) {
            LIZLLL(new InterfaceC21343918Xy() { // from class: X.18Xu
                @Override // X.InterfaceC21343918Xy
                public final void onFail() {
                }

                @Override // X.InterfaceC21343918Xy
                public final void onSuccess() {
                    this.LIZLLL.getClass();
                    SDKMonitorUtils.getInstance(C21343218Xr.LIZIZ()).monitorStatusAndDuration(str, 1, jSONObject, jSONObject2);
                }
            });
        } else {
            SDKMonitorUtils.getInstance(LIZIZ()).monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
        }
    }
}
