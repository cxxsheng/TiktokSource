package X;

import Y.ACallableS436S0100000_50;
import bolts.Task;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FS1, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FS1 {
    public static final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Task.callInBackground(new ACallableS436S0100000_50((Function0) block, 5));
    }
}
