package androidx.compose.foundation.layout;

import X.C0F11;
import X.C0F3U;
import X.C0F42;
import X.C0F43;
import X.C0F4Z;
import X.C0FCX;
import X.C0FI0;
import X.C0FK7;
import X.C386750EzG;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class UnspecifiedConstraintsNode extends C0FK7 implements C0FI0 {
    public float n;
    public float o;

    public UnspecifiedConstraintsNode(float f, float f2) {
        this.n = f;
        this.o = f2;
    }

    @Override // X.C0FI0
    public final int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        int iLJJIJIIJIL;
        int iLJIIIIZZ = c0f4z.LJIIIIZZ(i);
        if (!C386750EzG.LIZIZ(this.o, Float.NaN)) {
            iLJJIJIIJIL = c0f11.LJJIJIIJIL(this.o);
        } else {
            iLJJIJIIJIL = 0;
        }
        return RangesKt___RangesKt.coerceAtLeast(iLJIIIIZZ, iLJJIJIIJIL);
    }

    @Override // X.C0FI0
    public final int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        int iLJJIJIIJIL;
        int iLJIILL = c0f4z.LJIILL(i);
        if (!C386750EzG.LIZIZ(this.n, Float.NaN)) {
            iLJJIJIIJIL = c0f11.LJJIJIIJIL(this.n);
        } else {
            iLJJIJIIJIL = 0;
        }
        return RangesKt___RangesKt.coerceAtLeast(iLJIILL, iLJJIJIIJIL);
    }

    @Override // X.C0FI0
    public final int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        int iLJJIJIIJIL;
        int iLJ = c0f4z.LJ(i);
        if (!C386750EzG.LIZIZ(this.n, Float.NaN)) {
            iLJJIJIIJIL = c0f11.LJJIJIIJIL(this.n);
        } else {
            iLJJIJIIJIL = 0;
        }
        return RangesKt___RangesKt.coerceAtLeast(iLJ, iLJJIJIIJIL);
    }

    @Override // X.C0FI0
    public final int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        int iLJJIJIIJIL;
        int iLJIILJJIL = c0f4z.LJIILJJIL(i);
        if (!C386750EzG.LIZIZ(this.o, Float.NaN)) {
            iLJJIJIIJIL = c0f11.LJJIJIIJIL(this.o);
        } else {
            iLJJIJIIJIL = 0;
        }
        return RangesKt___RangesKt.coerceAtLeast(iLJIILJJIL, iLJJIJIIJIL);
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        int iLJIIIZ;
        int iLJIIIIZZ;
        if (!C386750EzG.LIZIZ(this.n, Float.NaN) && C0F43.LJIIIZ(j) == 0) {
            iLJIIIZ = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(interfaceC387420F0v.LJJIJIIJIL(this.n), C0F43.LJII(j)), 0);
        } else {
            iLJIIIZ = C0F43.LJIIIZ(j);
        }
        int iLJII = C0F43.LJII(j);
        if (!C386750EzG.LIZIZ(this.o, Float.NaN) && C0F43.LJIIIIZZ(j) == 0) {
            iLJIIIIZZ = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(interfaceC387420F0v.LJJIJIIJIL(this.o), C0F43.LJI(j)), 0);
        } else {
            iLJIIIIZZ = C0F43.LJIIIIZZ(j);
        }
        C0FCX c0fcxLJJI = c0f3u.LJJI(C0F42.LIZ(iLJIIIZ, iLJII, iLJIIIIZZ, C0F43.LJI(j)));
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(c0fcxLJJI, 22));
    }
}
