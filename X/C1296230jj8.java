package X;

import android.os.Build;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* renamed from: X.0jj8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1296230jj8 {
    public static final Method LIZ;

    static {
        if (Build.VERSION.SDK_INT < 24) {
            try {
                LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
    }

    public static String LIZ(Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C1296240jj9.LIZJ(C1296240jj9.LIZ(C1296240jj9.LIZIZ(locale)));
        }
        try {
            return C1296250jjA.LIZ((Locale) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZ, null, new Object[]{locale}));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return C1296250jjA.LIZ(locale);
        }
    }
}
