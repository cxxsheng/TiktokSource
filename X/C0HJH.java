package X;

import android.view.Window;
import com.GlobalProxyLancet;

/* renamed from: X.0HJH, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJH {
    public static boolean LIZ(Window window) {
        boolean z = false;
        try {
            Class<?> cls = window.getClass();
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
            int i = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            Class<?> cls2 = Integer.TYPE;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getMethod("setExtraFlags", cls2, cls2), window, new Object[]{Integer.valueOf(i), Integer.valueOf(i)});
            z = true;
            return true;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return z;
        }
    }
}
