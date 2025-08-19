package X;

import androidx.compose.ui.platform.AndroidComposeView;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* renamed from: X.0FMI, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FMI {
    public static boolean LIZ() throws NoSuchMethodException, SecurityException {
        Boolean bool;
        Method declaredMethod;
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            if (AndroidComposeView.x2 == null) {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                AndroidComposeView.x2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                    declaredMethod = null;
                } else {
                    declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
                }
                AndroidComposeView.y2 = declaredMethod;
            }
            Method method = AndroidComposeView.y2;
            if (method != null) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{"debug.layout", Boolean.FALSE});
            }
            if (!(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Boolean) || (bool = (Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) == null) {
                return false;
            }
            return bool.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }
}
