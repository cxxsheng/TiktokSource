package X;

import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ygG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871050ygG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Throwable exception) throws Throwable {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (!C1869770yeC.LIZIZ) {
            C1870220yev.LIZJ();
            Ensure.ensureNotReachHere(exception);
            return;
        }
        throw exception;
    }
}
