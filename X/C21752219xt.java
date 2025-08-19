package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21752219xt implements InterfaceC21751619xn {
    public static final C21752219xt LIZ = new C21752219xt();

    @Override // X.InterfaceC21751619xn
    public final String encode(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            return C21751419xl.LIZJ(224, data);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.cps.sha144", "enc", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
