package com.bytedance.android.livesdk;

import X.C1H0K;
import X.C1H0M;
import X.C2354791Gzq;
import X.C439160H3v;
import android.graphics.Point;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* loaded from: classes48.dex */
public final class SurfaceViewHacker {
    public static void initHook() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i <= 32) {
            C2354791Gzq.setNewInstanceCallback(new C1H0K());
            C439160H3v.LIZ("init hook for AlphaVideoSurfaceView");
        }
    }

    public static class ProxyPoint extends Point {
        public final WeakReference<SurfaceView> a;

        public ProxyPoint(SurfaceView surfaceView) {
            this.a = new WeakReference<>(surfaceView);
        }

        @Override // android.graphics.Point
        public final void set(int i, int i2) {
            StackTraceElement[] stackTrace;
            super.set(i, i2);
            if (i == -1 && i2 == -1 && "RenderThread".equals(ThreadMethodProxy.currentThread().getName()) && Process.is64Bit() && (stackTrace = ThreadMethodProxy.currentThread().getStackTrace()) != null) {
                boolean z = true;
                for (int length = stackTrace.length - 1; length >= 0; length--) {
                    StackTraceElement stackTraceElement = stackTrace[length];
                    if (stackTraceElement != null && "android.view.SurfaceView$SurfaceViewPositionUpdateListener".equals(stackTraceElement.getClassName()) && "positionLost".equals(stackTraceElement.getMethodName())) {
                        SurfaceView surfaceView = this.a.get();
                        if (surfaceView == null) {
                            C439160H3v.LIZ("surfaceview null, ignore hack");
                            return;
                        }
                        Field field = C1H0M.LIZJ;
                        Object objLIZ = C1H0M.LIZ(field, surfaceView);
                        if (objLIZ == null) {
                            C439160H3v.LIZ("mSurfaceControl null, ignore hack");
                            return;
                        }
                        Object objLIZ2 = C1H0M.LIZ(C1H0M.LIZLLL, surfaceView);
                        if (objLIZ2 == null) {
                            C439160H3v.LIZ("mSurfaceControlLock null, ignore hack");
                            return;
                        }
                        synchronized (objLIZ2) {
                            Field field2 = C1H0M.LJIIJJI;
                            long jLongValue = ((Long) C1H0M.LIZ(field2, objLIZ)).longValue();
                            if (jLongValue != 0) {
                                if (C1H0M.LIZJ(jLongValue + 8) == 0) {
                                    C1H0M.LIZIZ(objLIZ, field2, 0L);
                                    C1H0M.LIZIZ(surfaceView, field, null);
                                    Field field3 = C1H0M.LJFF;
                                    Boolean bool = Boolean.FALSE;
                                    C1H0M.LIZIZ(surfaceView, field3, bool);
                                    C1H0M.LIZIZ(surfaceView, C1H0M.LJI, bool);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C1H0M.LJIILJJIL, C1H0M.LIZ(C1H0M.LJIIIIZZ, surfaceView), new Object[0]);
                                    C439160H3v.LIZ("hacked: " + z);
                                } else {
                                    z = false;
                                    C439160H3v.LIZ("hacked: " + z);
                                }
                            } else {
                                C1H0M.LIZIZ(surfaceView, field, null);
                                Field field32 = C1H0M.LJFF;
                                Boolean bool2 = Boolean.FALSE;
                                C1H0M.LIZIZ(surfaceView, field32, bool2);
                                C1H0M.LIZIZ(surfaceView, C1H0M.LJI, bool2);
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C1H0M.LJIILJJIL, C1H0M.LIZ(C1H0M.LJIIIIZZ, surfaceView), new Object[0]);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.li.sur2", "clerttra4", "java/lang/Throwable", ProfileManager.VERSION);
                                    C439160H3v.LIZ(Log.getStackTraceString(th));
                                }
                                C439160H3v.LIZ("hacked: " + z);
                            }
                        }
                        return;
                    }
                }
            }
        }
    }
}
