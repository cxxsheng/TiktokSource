package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EUT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EUT {
    public static final float[] LIZ(C0EUM c0eum, C0EV2 state) {
        Intrinsics.checkNotNullParameter(c0eum, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        float[] fArrLJJIJ = c0eum.LJIIZILJ().LJJIJ(state);
        for (C0EUM c0eumLJIILJJIL = c0eum.LJIILJJIL(); c0eumLJIILJJIL != null; c0eumLJIILJJIL = c0eumLJIILJJIL.LJIILJJIL()) {
            C0EUV.LIZJ(fArrLJJIJ, c0eumLJIILJJIL.LJIIZILJ().LJJIJ(state));
        }
        return fArrLJJIJ;
    }
}
