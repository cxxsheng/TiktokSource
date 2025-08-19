package X;

import android.os.Build;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0ZQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903810ZQy {
    public static Method LIZ;
    public static Field LIZIZ;
    public static Field LIZJ;
    public static Method LIZLLL;
    public static Method LJ;

    public static void LIZ(SurfaceView surfaceView) {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return;
        }
        if (i <= 30) {
            try {
                if (LIZ == null) {
                    Method declaredMethod = Surface.class.getDeclaredMethod("createFrom", SurfaceControl.class);
                    LIZ = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZ, surfaceView.getHolder().getSurface(), new Object[]{surfaceView.getSurfaceControl()});
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.rec33", "recsurfoand2and3", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        if (i == 31) {
            try {
                if (LIZIZ == null) {
                    Field declaredField = SurfaceView.class.getDeclaredField("mUseBlastAdapter");
                    LIZIZ = declaredField;
                    declaredField.setAccessible(true);
                }
                if (LIZIZ.getBoolean(surfaceView)) {
                    if (LIZJ == null) {
                        Field declaredField2 = SurfaceView.class.getDeclaredField("mBlastBufferQueue");
                        LIZJ = declaredField2;
                        declaredField2.setAccessible(true);
                    }
                    Object obj = LIZJ.get(surfaceView);
                    if (obj != null) {
                        if (LIZLLL == null) {
                            Method declaredMethod2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.BLASTBufferQueue").getDeclaredMethod("createSurfaceWithHandle", new Class[0]);
                            LIZLLL = declaredMethod2;
                            declaredMethod2.setAccessible(true);
                        }
                        Surface surface = (Surface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, obj, new Object[0]);
                        if (LJ == null) {
                            Method declaredMethod3 = Surface.class.getDeclaredMethod("transferFrom", Surface.class);
                            LJ = declaredMethod3;
                            declaredMethod3.setAccessible(true);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJ, surfaceView.getHolder().getSurface(), new Object[]{surface});
                        return;
                    }
                    return;
                }
                if (LIZ == null) {
                    Method declaredMethod4 = Surface.class.getDeclaredMethod("createFrom", SurfaceControl.class);
                    LIZ = declaredMethod4;
                    declaredMethod4.setAccessible(true);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZ, surfaceView.getHolder().getSurface(), new Object[]{surfaceView.getSurfaceControl()});
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.pla3.vid7.rec33", "recsurfoand4", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        try {
            if (LIZJ == null) {
                Field declaredField3 = SurfaceView.class.getDeclaredField("mBlastBufferQueue");
                LIZJ = declaredField3;
                declaredField3.setAccessible(true);
            }
            Object obj2 = LIZJ.get(surfaceView);
            if (obj2 != null) {
                if (LIZLLL == null) {
                    Method declaredMethod5 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.BLASTBufferQueue").getDeclaredMethod("createSurfaceWithHandle", new Class[0]);
                    LIZLLL = declaredMethod5;
                    declaredMethod5.setAccessible(true);
                }
                Surface surface2 = (Surface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, obj2, new Object[0]);
                if (LJ == null) {
                    Method declaredMethod6 = Surface.class.getDeclaredMethod("transferFrom", Surface.class);
                    LJ = declaredMethod6;
                    declaredMethod6.setAccessible(true);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJ, surfaceView.getHolder().getSurface(), new Object[]{surface2});
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.pla3.vid7.rec33", "recsurfoand5to1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
