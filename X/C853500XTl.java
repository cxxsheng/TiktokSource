package X;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853500XTl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(activity.getWindow(), 1024, 1024);
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(activity.getApplicationContext().getClassLoader(), "android.os.SystemProperties");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("getInt", String.class, Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, new Object[]{"ro.miui.notch", 0});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue() == 1) {
                if (Build.VERSION.SDK_INT < 28) {
                    try {
                        Class cls = Integer.TYPE;
                        Intrinsics.checkNotNull(cls);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Window.class.getMethod("addExtraFlags", cls), activity.getWindow(), new Object[]{Integer.valueOf(CameraPositionConfigMaxFrameSize.DEFAULT)});
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.ut.sta71", "hideStatusBar$anniex_release", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ui.com.ut.sta71", "hideStatusBar$anniex_release", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static void LIZJ(int i, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), Integer.MIN_VALUE);
        activity.getWindow().setStatusBarColor(i);
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(activity.getWindow(), R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, "activity.window.findViewById(android.R.id.content)");
        viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setForeground(null);
    }

    public static void LIZIZ(boolean z, Window window) {
        int i;
        Intrinsics.checkNotNullParameter(window, "window");
        try {
            Class<?> cls = window.getClass();
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
            int i2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("setExtraFlags", cls2, cls2);
            Object[] objArr = new Object[2];
            if (z) {
                i = i2;
            } else {
                i = 0;
            }
            objArr[0] = Integer.valueOf(i);
            objArr[1] = Integer.valueOf(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, window, objArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ui.com.ut.sta71", "semiustabardarmod1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
