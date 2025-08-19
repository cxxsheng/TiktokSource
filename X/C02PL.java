package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.02PL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02PL {
    public static boolean LIZ(String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        boolean z = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("sMiuiThemeEnabled")) {
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getDeclaredField("sMiuiThemeEnabled");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    declaredField.setBoolean(null, false);
                    z = true;
                    return true;
                }
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.raw2", "pre2res2envfomiu", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                return z;
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.t.ut.raw2", "pre2res2envfomiu", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                return z;
            } catch (NoSuchFieldException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.t.ut.raw2", "pre2res2envfomiu", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
        }
        return z;
    }
}
