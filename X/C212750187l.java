package X;

import com.GlobalProxyLancet;
import java.io.Closeable;
import java.lang.reflect.Method;

/* renamed from: X.187l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212750187l implements InterfaceC212753187o {
    public static final C212750187l LIZ = new C212750187l();
    public static final Method LIZIZ;

    static {
        Method method;
        try {
            method = Throwable.class.getMethod("addSuppressed", Throwable.class);
        } catch (Throwable unused) {
            method = null;
        }
        LIZIZ = method;
    }

    @Override // X.InterfaceC212753187o
    public final void LIZ(Closeable closeable, Throwable th, Throwable th2) {
        if (th == th2) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZIZ, th, new Object[]{th2});
        } catch (Throwable unused) {
            C212751187m.LIZ.LIZ(closeable, th, th2);
        }
    }
}
