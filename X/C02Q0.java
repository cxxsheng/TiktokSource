package X;

import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.reflect.Reflect;
import java.lang.reflect.Field;

/* renamed from: X.02Q0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Q0 {
    public static volatile Field LIZ;

    public static boolean LIZ(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return false;
        }
        try {
            if (LIZ == null) {
                LIZ = Reflect.on((Class<?>) FragmentManager.class).exactField("mExecutingActions", Boolean.TYPE);
            }
            return ((Boolean) LIZ.get(fragmentManager)).booleanValue();
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
