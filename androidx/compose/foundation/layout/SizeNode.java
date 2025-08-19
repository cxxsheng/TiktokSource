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
import X.InterfaceC371120Ea3;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class SizeNode extends C0FK7 implements C0FI0 {
    public float n;
    public float o;
    public float p;
    public float q;
    public boolean r;

    public final long LLFF(InterfaceC371120Ea3 interfaceC371120Ea3) {
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        int iCoerceAtLeast3;
        int iCoerceAtLeast4;
        int i = 0;
        if (!C386750EzG.LIZIZ(this.p, Float.NaN)) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(interfaceC371120Ea3.LJJIJIIJIL(this.p), 0);
        } else {
            iCoerceAtLeast = UserPublishActiveness.INVALID_VALUE;
        }
        if (!C386750EzG.LIZIZ(this.q, Float.NaN)) {
            iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(interfaceC371120Ea3.LJJIJIIJIL(this.q), 0);
        } else {
            iCoerceAtLeast2 = UserPublishActiveness.INVALID_VALUE;
        }
        if (C386750EzG.LIZIZ(this.n, Float.NaN) || (iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(interfaceC371120Ea3.LJJIJIIJIL(this.n), iCoerceAtLeast), 0)) == Integer.MAX_VALUE) {
            iCoerceAtLeast3 = 0;
        }
        if (!C386750EzG.LIZIZ(this.o, Float.NaN) && (iCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(interfaceC371120Ea3.LJJIJIIJIL(this.o), iCoerceAtLeast2), 0)) != Integer.MAX_VALUE) {
            i = iCoerceAtLeast4;
        }
        return C0F42.LIZ(iCoerceAtLeast3, iCoerceAtLeast, i, iCoerceAtLeast2);
    }

    @Override // X.C0FI0
    public final int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        long jLLFF = LLFF(c0f11);
        if (C0F43.LJ(jLLFF)) {
            return C0F43.LJI(jLLFF);
        }
        return C0F42.LJ(c0f4z.LJIIIIZZ(i), jLLFF);
    }

    @Override // X.C0FI0
    public final int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        long jLLFF = LLFF(c0f11);
        if (C0F43.LJFF(jLLFF)) {
            return C0F43.LJII(jLLFF);
        }
        return C0F42.LJFF(c0f4z.LJIILL(i), jLLFF);
    }

    @Override // X.C0FI0
    public final int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        long jLLFF = LLFF(c0f11);
        if (C0F43.LJFF(jLLFF)) {
            return C0F43.LJII(jLLFF);
        }
        return C0F42.LJFF(c0f4z.LJ(i), jLLFF);
    }

    @Override // X.C0FI0
    public final int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        long jLLFF = LLFF(c0f11);
        if (C0F43.LJ(jLLFF)) {
            return C0F43.LJI(jLLFF);
        }
        return C0F42.LJ(c0f4z.LJIILJJIL(i), jLLFF);
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        int iCoerceAtMost;
        int iCoerceAtLeast;
        int iCoerceAtMost2;
        int iCoerceAtLeast2;
        long jLIZ;
        long jLLFF = LLFF(interfaceC387420F0v);
        if (this.r) {
            jLIZ = C0F42.LIZLLL(j, jLLFF);
        } else {
            if (!C386750EzG.LIZIZ(this.n, Float.NaN)) {
                iCoerceAtMost = C0F43.LJIIIZ(jLLFF);
            } else {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(C0F43.LJIIIZ(j), C0F43.LJII(jLLFF));
            }
            if (!C386750EzG.LIZIZ(this.p, Float.NaN)) {
                iCoerceAtLeast = C0F43.LJII(jLLFF);
            } else {
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(C0F43.LJII(j), C0F43.LJIIIZ(jLLFF));
            }
            if (!C386750EzG.LIZIZ(this.o, Float.NaN)) {
                iCoerceAtMost2 = C0F43.LJIIIIZZ(jLLFF);
            } else {
                iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(C0F43.LJIIIIZZ(j), C0F43.LJI(jLLFF));
            }
            if (!C386750EzG.LIZIZ(this.q, Float.NaN)) {
                iCoerceAtLeast2 = C0F43.LJI(jLLFF);
            } else {
                iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(C0F43.LJI(j), C0F43.LJIIIIZZ(jLLFF));
            }
            jLIZ = C0F42.LIZ(iCoerceAtMost, iCoerceAtLeast, iCoerceAtMost2, iCoerceAtLeast2);
        }
        C0FCX c0fcxLJJI = c0f3u.LJJI(jLIZ);
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(c0fcxLJJI, 21));
    }

    public SizeNode(float f, float f2, float f3, float f4, boolean z) {
        this.n = f;
        this.o = f2;
        this.p = f3;
        this.q = f4;
        this.r = z;
    }
}
