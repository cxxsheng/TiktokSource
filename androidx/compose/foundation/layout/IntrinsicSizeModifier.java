package androidx.compose.foundation.layout;

import X.C0F11;
import X.C0F3U;
import X.C0F3X;
import X.C0F41;
import X.C0F42;
import X.C0F43;
import X.C0F4Z;
import X.C0FCX;
import X.C0FI0;
import X.C0FK7;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public abstract class IntrinsicSizeModifier extends C0FK7 implements C0FI0 {
    @Override // X.C0FI0
    public final int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return c0f4z.LJIIIIZZ(i);
    }

    @Override // X.C0FI0
    public final int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return c0f4z.LJIILJJIL(i);
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        int iLJIILL;
        C0F3X c0f3x = (C0F3X) this;
        if (c0f3x.n == IntrinsicSize.Min) {
            iLJIILL = c0f3u.LJ(C0F43.LJI(j));
        } else {
            iLJIILL = c0f3u.LJIILL(C0F43.LJI(j));
        }
        if (iLJIILL < 0) {
            iLJIILL = 0;
        }
        long jLJ = C0F41.LJ(iLJIILL);
        if (c0f3x.o) {
            jLJ = C0F42.LIZLLL(j, jLJ);
        }
        C0FCX c0fcxLJJI = c0f3u.LJJI(jLJ);
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(c0fcxLJJI, 18));
    }
}
