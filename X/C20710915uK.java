package X;

import android.content.Context;
import com.GlobalProxyLancet;

/* renamed from: X.15uK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20710915uK {
    public static int LIZ(Context context, int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, i);
    }

    public static <T> T LIZIZ(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    public static String LIZJ(Context context, Class<?> cls) {
        return context.getSystemServiceName(cls);
    }
}
