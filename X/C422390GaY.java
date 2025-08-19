package X;

import Y.ACallableS0S1002000_9;
import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422390GaY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Task.callInBackground(new ACallableS0S1002000_9(i, reason, i2, 1));
    }
}
