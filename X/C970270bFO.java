package X;

import Y.ACallableS0S1001100_23;
import bolts.Task;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970270bFO {
    public static long LIZ;
    public static long LIZIZ;
    public static final /* synthetic */ int LIZJ = 0;

    @JvmStatic
    public static final void LIZ(int i, long j, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Task.callInBackground(new ACallableS0S1001100_23(from, j, i, 1));
    }
}
