package X;

import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0H31, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H31 {
    public static final C0H31 LIZLLL = new C0H31();
    public final Class<?> LIZ;
    public final Object LIZIZ;
    public Method LIZJ;

    public C0H31() {
        try {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.vivo.gamewatch.common.GameWatchManager");
            this.LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", new Class[0]), null, new Object[0]);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final Object[] LIZ(String str, Object... objArr) {
        Class<?> cls;
        if (this.LIZIZ != null && (cls = this.LIZ) != null) {
            try {
                if (this.LIZJ == null) {
                    this.LIZJ = cls.getMethod("execute", String.class, Object[].class);
                }
                return (Object[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZJ, this.LIZIZ, new Object[]{str, objArr});
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }
}
