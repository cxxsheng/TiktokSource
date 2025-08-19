package X;

import Y.ACallableS53S0101000_23;
import Y.AContinuationS308S0200000_23;
import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cfB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024700cfB {
    public static void LIZ(InterfaceC1024680cf9 callback, C1024730cfE event) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(event, "event");
        Task.callInBackground(new ACallableS53S0101000_23(event, 1)).continueWithTask(new AContinuationS308S0200000_23(event, callback, 1), Task.UI_THREAD_EXECUTOR);
    }

    public static void LIZIZ(InterfaceC1024720cfD callback, C1024710cfC event, int i) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(event, "event");
        Task.callInBackground(new ACallableS53S0101000_23(i, event, 0)).continueWithTask(new AContinuationS308S0200000_23(event, callback, 2), Task.UI_THREAD_EXECUTOR);
    }
}
