package androidx.compose.foundation.layout;

import X.C0F11;
import X.C0F3U;
import X.C0F42;
import X.C0F43;
import X.C0F4Z;
import X.C0FCX;
import X.C0FI0;
import X.C0FK7;
import X.C391780FHp;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class FillNode extends C0FK7 implements C0FI0 {
    public Direction n;
    public float o;

    @Override // X.C0FI0
    public final /* synthetic */ int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZ(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZIZ(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZLLL(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZJ(this, c0f11, c0f4z, i);
    }

    public FillNode(Direction direction, float f) {
        this.n = direction;
        this.o = f;
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        int iLJIIIZ;
        int iLJII;
        int iLJIIIIZZ;
        int iLJI;
        if (C0F43.LIZLLL(j) && this.n != Direction.Vertical) {
            iLJIIIZ = RangesKt___RangesKt.coerceIn(MathKt__MathJVMKt.roundToInt(C0F43.LJII(j) * this.o), C0F43.LJIIIZ(j), C0F43.LJII(j));
            iLJII = iLJIIIZ;
        } else {
            iLJIIIZ = C0F43.LJIIIZ(j);
            iLJII = C0F43.LJII(j);
        }
        if (C0F43.LIZJ(j) && this.n != Direction.Horizontal) {
            iLJIIIIZZ = RangesKt___RangesKt.coerceIn(MathKt__MathJVMKt.roundToInt(C0F43.LJI(j) * this.o), C0F43.LJIIIIZZ(j), C0F43.LJI(j));
            iLJI = iLJIIIIZZ;
        } else {
            iLJIIIIZZ = C0F43.LJIIIIZZ(j);
            iLJI = C0F43.LJI(j);
        }
        C0FCX c0fcxLJJI = c0f3u.LJJI(C0F42.LIZ(iLJIIIZ, iLJII, iLJIIIIZZ, iLJI));
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(c0fcxLJJI, 16));
    }
}
