package X;

import android.view.View;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.android.monitor.lynx.config.LynxMonitorConfig;
import com.lynx.tasm.LynxView;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.ALambdaS69S0500000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXX, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXX {
    public volatile AtomicInteger LIZ = new AtomicInteger();
    public C1GXU LIZIZ;

    public static C11HK LIZIZ() {
        HybridMonitor hybridMonitor = HybridMonitor.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(hybridMonitor, "HybridMonitor.getInstance()");
        C1GWC settingManager = hybridMonitor.getSettingManager();
        Intrinsics.checkExpressionValueIsNotNull(settingManager, "HybridMonitor.getInstance().settingManager");
        C1GWB c1gwb = (C1GWB) settingManager;
        if (c1gwb.LIZIZ == null) {
            c1gwb.LIZIZ = new C11HK();
        }
        C11HK c11hk = c1gwb.LIZIZ;
        Intrinsics.checkExpressionValueIsNotNull(c11hk, "HybridMonitor.getInstanc…settingManager.lynxConfig");
        return c11hk;
    }

    public static boolean LIZJ(LynxView lynxView) {
        LynxMonitorConfig lynxMonitorConfigLIZ = LynxMonitor.LJIIIIZZ.LIZ.LIZ(lynxView);
        if (lynxMonitorConfigLIZ != null && lynxMonitorConfigLIZ.getEnableMonitor()) {
            LynxMonitor.LJ().getClass();
            return true;
        }
        return false;
    }

    public final void LIZ(LynxView lynxView) {
        this.LIZ.getAndIncrement();
        if (this.LIZ.get() == 3) {
            LynxMonitor lynxMonitor = LynxMonitor.LJIIIIZZ;
            LynxMonitor.LJIIIIZZ.LJIIJJI(this.LIZIZ, lynxView);
            this.LIZ.set(0);
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.1GYH] */
    public final void LIZLLL(final LynxView lynxView, String str) {
        boolean z;
        final String str2;
        C2338211GXw c2338211GXwLIZJ;
        if (!LIZJ(lynxView)) {
            return;
        }
        LynxMonitor lynxMonitor = LynxMonitor.LJIIIIZZ;
        C2338211GXw c2338211GXwLIZJ2 = lynxMonitor.LIZIZ.LIZJ(lynxView);
        if (c2338211GXwLIZJ2 == null) {
            c2338211GXwLIZJ2 = lynxMonitor.LIZIZ.LIZIZ(lynxView);
        }
        if (c2338211GXwLIZJ2.LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        c2338211GXwLIZJ2.LJIIIIZZ = Boolean.valueOf(z);
        c2338211GXwLIZJ2.LIZ = str;
        c2338211GXwLIZJ2.LJ = C1907200zcZ.LIZ();
        c2338211GXwLIZJ2.LIZIZ = C435040Gux.LIZ();
        C1GYR c1gyr = lynxMonitor.LIZJ;
        C1GYV c1gyvLIZIZ = c1gyr.LIZIZ(lynxView);
        ((WeakHashMap) c1gyr.LIZ).put(lynxView, c1gyvLIZIZ);
        ((C2338201GXv) c1gyvLIZIZ).LIZ = System.currentTimeMillis();
        ?? r7 = new C1GYK() { // from class: X.1GYH
            public final long LIZIZ = System.currentTimeMillis();

            @Override // X.C1GYV
            public final void LIZ(JSONObject jSONObject) throws JSONException {
                C1GVX.LJI(jSONObject, "invoke_ts", this.LIZIZ);
            }
        };
        LynxMonitorConfig lynxMonitorConfigLIZ = lynxMonitor.LIZ.LIZ(lynxView);
        if (lynxMonitorConfigLIZ != null && (c2338211GXwLIZJ = lynxMonitor.LIZIZ.LIZJ(lynxView)) != null) {
            lynxMonitor.LJIIL(lynxMonitorConfigLIZ.getExecutor(), new ALambdaS69S0500000_51(lynxMonitor, c2338211GXwLIZJ, C1547090qFk.LIZLLL(lynxView), (C1GYH) r7, lynxMonitorConfigLIZ, 3));
        }
        final LynxMonitorConfig lynxMonitorConfigLIZ2 = lynxMonitor.LIZ.LIZ(lynxView);
        if (lynxMonitorConfigLIZ2 != null && lynxMonitorConfigLIZ2.getEnableBlankReport()) {
            LIZIZ().getClass();
            if (!(!Intrinsics.areEqual(lynxMonitorConfigLIZ2.getBlankDetectType(), "detect_when_detach"))) {
                C2338211GXw c2338211GXwLIZJ3 = lynxMonitor.LIZIZ.LIZJ(lynxView);
                if (c2338211GXwLIZJ3 != null) {
                    str2 = c2338211GXwLIZJ3.LIZIZ;
                } else {
                    str2 = null;
                }
                if (lynxView != null) {
                    lynxView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1GY0
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                            LynxMonitor lynxMonitor2 = LynxMonitor.LJIIIIZZ;
                            if (LynxMonitor.LJIIIIZZ.LIZ(str2, "blank")) {
                                if (view != null) {
                                    view.removeOnAttachStateChangeListener(this);
                                }
                            } else {
                                C2338041GXf c2338041GXf = new C2338041GXf(lynxView, lynxMonitorConfigLIZ2.getBlankDetectCallback());
                                c2338041GXf.b = true;
                                c2338041GXf.run();
                                if (view != null) {
                                    view.removeOnAttachStateChangeListener(this);
                                }
                            }
                        }
                    });
                }
            }
        }
        C2214831Bfa.LIZ().execute(new RunnableC1901300zT3(new ALambdaS882S0100000_51(lynxView, 144)));
        C2338201GXv c2338201GXvLIZ = lynxMonitor.LIZJ.LIZ(lynxView);
        if (c2338201GXvLIZ != null) {
            c2338201GXvLIZ.LJ = lynxView.isAttachedToWindow();
        }
        if (lynxView.getVisibility() == 0 && c2338201GXvLIZ != null) {
            c2338201GXvLIZ.LJFF = true;
        }
    }
}
