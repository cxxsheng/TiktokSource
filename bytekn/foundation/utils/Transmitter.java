package bytekn.foundation.utils;

import X.C14QR;
import X.InterfaceC20349314d6;
import X.InterfaceC20349414d7;
import bytekn.foundation.concurrent.scheduler.SchedulersKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class Transmitter {
    public static final InterfaceC20349314d6 LIZ;

    static {
        C14QR<Lazy<InterfaceC20349414d7>> c14qr = SchedulersKt.LIZ;
        Intrinsics.checkNotNullParameter(c14qr, "<this>");
        LIZ = c14qr.LIZ.get().getValue().LIZ();
    }

    public static void LIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        LIZ.LIZ(0L, new ALambdaS872S0100000_41(runnable, 1));
    }
}
