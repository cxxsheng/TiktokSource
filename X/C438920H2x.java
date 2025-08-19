package X;

import android.os.Build;
import android.telephony.SubscriptionManager;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0H2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438920H2x {
    public static Method LIZ;

    public static int LIZ(int i) throws SecurityException {
        if (i == -1) {
            return -1;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            return C438930H2y.LIZ(i);
        }
        try {
            if (LIZ == null) {
                if (i2 >= 26) {
                    LIZ = SubscriptionManager.class.getDeclaredMethod("getSlotIndex", Integer.TYPE);
                } else {
                    LIZ = SubscriptionManager.class.getDeclaredMethod("getSlotId", Integer.TYPE);
                }
                LIZ.setAccessible(true);
            }
            Integer num = (Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZ, null, new Object[]{Integer.valueOf(i)});
            if (num != null) {
                return num.intValue();
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return -1;
    }
}
