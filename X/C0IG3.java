package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;

/* renamed from: X.0IG3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IG3 {
    public static Class<?> LIZ;
    public static Class<?> LIZIZ;
    public static Method LIZJ;
    public static Method LIZLLL;
    public static Method LJ;
    public static boolean LJFF;

    public static void LIZIZ(Context context, C0IG9 c0ig9) {
        try {
            if (C0IG0.LIZIZ(context, c0ig9.LIZ).LJ("Common_ta_enable")) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJ, LIZ, new Object[]{Boolean.TRUE});
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJ, LIZ, new Object[]{Boolean.FALSE});
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkStatStatus exception: ");
            sb.append(e.toString());
            C0IFT.LIZJ("OpenConfig", StringBuilderCache.release(sb));
        }
    }

    public static void LIZJ(Context context, C0IG9 c0ig9) {
        if (!TextUtils.isEmpty(c0ig9.LIZJ)) {
            C459660HtZ c459660HtZLIZ = C459660HtZ.LIZ();
            String str = c0ig9.LIZJ;
            String str2 = c0ig9.LIZ;
            c459660HtZLIZ.getClass();
            C459660HtZ.LIZJ(str, str2, "11", "0");
        }
        if (!LJFF) {
            return;
        }
        LIZIZ(context, c0ig9);
        String str3 = c0ig9.LIZJ;
        if (str3 != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ, LIZIZ, new Object[]{context, str3});
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportQQ exception: ");
                sb.append(e.toString());
                C0IFT.LIZJ("OpenConfig", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LIZ(Context context, C0IG9 c0ig9, String... strArr) {
        if (!LJFF) {
            return;
        }
        LIZIZ(context, c0ig9);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, LIZIZ, new Object[]{context, "requireApi", strArr});
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trackCustomEvent exception: ");
            sb.append(e.toString());
            C0IFT.LIZJ("OpenConfig", StringBuilderCache.release(sb));
        }
    }
}
