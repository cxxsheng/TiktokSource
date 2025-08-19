package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19xw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21752519xw implements InterfaceC21751619xn {
    public static final C21752519xw LIZ = new C21752519xw();

    @Override // X.InterfaceC21751619xn
    public final String encode(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            return C21751419xl.LIZJ(384, data);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.cps.sha170", "enc", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
