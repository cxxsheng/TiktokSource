package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21751519xm implements InterfaceC21751619xn {
    public static final C21751519xm LIZ = new C21751519xm();

    @Override // X.InterfaceC21751619xn
    public final String encode(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            return C21751419xl.LIZIZ(data, "MD5");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.cps.md53", "enc", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
