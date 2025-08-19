package X;

import android.content.Context;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0H2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438940H2z {
    public static Class<?> LIZ;

    public static synchronized void LIZ(Context context, String str) {
        try {
            try {
                if (LIZ == null) {
                    LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.relax.relaxclay.RelaxClayInitiator");
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZ.getMethod("init", Context.class, String.class), null, new Object[]{context, str});
            } catch (ClassNotFoundException e) {
                if (C0H30.LIZ.booleanValue() && C0H30.LIZJ.booleanValue()) {
                    throw new RuntimeException(e);
                }
            } catch (IllegalAccessException e2) {
                if (C0H30.LIZ.booleanValue() && C0H30.LIZJ.booleanValue()) {
                    throw new RuntimeException(e2);
                }
            }
        } catch (NoSuchMethodException e3) {
            if (C0H30.LIZ.booleanValue() && C0H30.LIZJ.booleanValue()) {
                throw new RuntimeException(e3);
            }
        } catch (InvocationTargetException e4) {
            if (C0H30.LIZ.booleanValue() && C0H30.LIZJ.booleanValue()) {
                throw new RuntimeException(e4);
            }
        }
    }
}
