package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19xq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21751919xq implements InterfaceC21751619xn {
    public static final C21751919xq LIZ = new C21751919xq();

    @Override // X.InterfaceC21751619xn
    public final String encode(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            return C21751419xl.LIZIZ(data, "SHA-1");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.cps.sha189", "enc", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
