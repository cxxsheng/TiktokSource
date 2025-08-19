package X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.RomUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0HJL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJL {
    public static Field LIZ;
    public static Field LIZIZ;
    public static Field LIZJ;
    public static Method LIZLLL;

    public static void LIZ(Activity activity) {
        Window window = activity.getWindow();
        if (window != null && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow())) & 1024) == 1024) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) & (-1025));
        }
    }

    public static void LIZLLL(Window window) {
        if (window == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 8192) != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
            }
        }
        LIZJ(window, false);
        LIZIZ(window, false);
    }

    public static void LIZIZ(Window window, boolean z) {
        int i;
        if (window != null && ((Boolean) RomUtils.LIZIZ.getValue()).booleanValue()) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (LIZIZ == null) {
                    Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                    LIZIZ = declaredField;
                    declaredField.setAccessible(true);
                }
                if (LIZ == null) {
                    Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                    LIZ = declaredField2;
                    declaredField2.setAccessible(true);
                }
                int i2 = LIZIZ.getInt(null);
                int i3 = LIZ.getInt(attributes);
                if (z) {
                    i = i3 | i2;
                } else {
                    i = i3 & (~i2);
                }
                LIZ.setInt(attributes, i);
                window.setAttributes(attributes);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.uti.imm8", "seflystabarligmod1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(Window window, boolean z) {
        int i;
        if (window != null) {
            try {
                if (((Boolean) RomUtils.LIZ.getValue()).booleanValue()) {
                    Class<?> cls = window.getClass();
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
                    if (LIZJ == null || LIZLLL == null) {
                        Field field = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE");
                        LIZJ = field;
                        field.setAccessible(true);
                        Class<?> cls2 = Integer.TYPE;
                        Method method = cls.getMethod("setExtraFlags", cls2, cls2);
                        LIZLLL = method;
                        method.setAccessible(true);
                    }
                    int i2 = LIZJ.getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                    Method method2 = LIZLLL;
                    Object[] objArr = new Object[2];
                    if (z) {
                        i = i2;
                    } else {
                        i = 0;
                    }
                    objArr[0] = Integer.valueOf(i);
                    objArr[1] = Integer.valueOf(i2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, window, objArr);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.uti.imm8", "semiustabarligmod1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LJ(Window window, Boolean bool) {
        if (window == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) == null) {
            return;
        }
        if (bool.booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 9216) != 9216) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 9216);
                }
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 != null) {
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2);
                if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 & 8192) != 8192) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 | 8192);
                }
            }
        }
        LIZJ(window, true);
        LIZIZ(window, true);
    }
}
