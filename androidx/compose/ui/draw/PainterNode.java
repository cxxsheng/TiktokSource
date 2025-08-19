package androidx.compose.ui.draw;

import X.C0F11;
import X.C0F24;
import X.C0F3U;
import X.C0F42;
import X.C0F43;
import X.C0F4O;
import X.C0F4Q;
import X.C0F4Z;
import X.C0FCX;
import X.C0FD9;
import X.C0FI0;
import X.C0FK7;
import X.C386400Eyh;
import X.C386410Eyi;
import X.C387000Ezf;
import X.C387380F0r;
import X.InterfaceC370990EZq;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import X.InterfaceC390010FAu;
import androidx.compose.ui.graphics.painter.Painter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public final class PainterNode extends C0FK7 implements C0FI0, InterfaceC390010FAu {
    public Painter n;
    public boolean o;
    public C0F24 p;
    public C0F4O q;
    public float r;
    public C0FD9 s;

    @Override // X.InterfaceC390010FAu
    public final /* synthetic */ void LJJI() {
    }

    public final boolean LLFF() {
        if (!this.o) {
            return false;
        }
        long jLJII = this.n.LJII();
        int i = C387000Ezf.LIZLLL;
        if (jLJII == C387000Ezf.LIZJ) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PainterModifier(painter=");
        sb.append(this.n);
        sb.append(", sizeToIntrinsics=");
        sb.append(this.o);
        sb.append(", alignment=");
        sb.append(this.p);
        sb.append(", alpha=");
        sb.append(this.r);
        sb.append(", colorFilter=");
        sb.append(this.s);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static boolean LLFFF(long j) {
        if (C387000Ezf.LIZ(j, C387000Ezf.LIZJ)) {
            return false;
        }
        float fLIZIZ = C387000Ezf.LIZIZ(j);
        if (Float.isInfinite(fLIZIZ) || Float.isNaN(fLIZIZ)) {
            return false;
        }
        return true;
    }

    public static boolean LLFII(long j) {
        if (C387000Ezf.LIZ(j, C387000Ezf.LIZJ)) {
            return false;
        }
        float fLIZLLL = C387000Ezf.LIZLLL(j);
        if (Float.isInfinite(fLIZLLL) || Float.isNaN(fLIZLLL)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC390010FAu
    public final void LJIIIIZZ(InterfaceC370990EZq interfaceC370990EZq) {
        float fLIZLLL;
        float fLIZIZ;
        long jLIZ;
        long jLJII = this.n.LJII();
        if (LLFII(jLJII)) {
            fLIZLLL = C387000Ezf.LIZLLL(jLJII);
        } else {
            fLIZLLL = C387000Ezf.LIZLLL(interfaceC370990EZq.LIZIZ());
        }
        if (LLFFF(jLJII)) {
            fLIZIZ = C387000Ezf.LIZIZ(jLJII);
        } else {
            fLIZIZ = C387000Ezf.LIZIZ(interfaceC370990EZq.LIZIZ());
        }
        long jLIZ2 = C386410Eyi.LIZ(fLIZLLL, fLIZIZ);
        if (C387000Ezf.LIZLLL(interfaceC370990EZq.LIZIZ()) != 0.0f && C387000Ezf.LIZIZ(interfaceC370990EZq.LIZIZ()) != 0.0f) {
            long jLIZ3 = this.q.LIZ(jLIZ2, interfaceC370990EZq.LIZIZ());
            jLIZ = C386410Eyi.LIZ(C387000Ezf.LIZLLL(jLIZ2) * C0F4Q.LIZ(jLIZ3), C387000Ezf.LIZIZ(jLIZ2) * C0F4Q.LIZIZ(jLIZ3));
        } else {
            jLIZ = C387000Ezf.LIZIZ;
        }
        long jLIZ4 = this.p.LIZ(C386400Eyh.LIZ(MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZLLL(jLIZ)), MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZIZ(jLIZ))), C386400Eyh.LIZ(MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZLLL(interfaceC370990EZq.LIZIZ())), MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZIZ(interfaceC370990EZq.LIZIZ()))), interfaceC370990EZq.getLayoutDirection());
        float f = (int) (jLIZ4 >> 32);
        float fLIZJ = C387380F0r.LIZJ(jLIZ4);
        interfaceC370990EZq.LJJIJ().LIZ.LJFF(f, fLIZJ);
        this.n.LJI(interfaceC370990EZq, jLIZ, this.r, this.s);
        interfaceC370990EZq.LJJIJ().LIZ.LJFF(-f, -fLIZJ);
        interfaceC370990EZq.LJJJJIZL();
    }

    public final long LLFZ(long j) {
        boolean z;
        boolean z2;
        int iLJIIIZ;
        int iLJIIIIZZ;
        float fLIZLLL;
        float fLIZIZ;
        if (C0F43.LIZLLL(j) && C0F43.LIZJ(j)) {
            z = true;
        } else {
            z = false;
        }
        if (C0F43.LJFF(j) && C0F43.LJ(j)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((LLFF() || !z) && !z2) {
            long jLJII = this.n.LJII();
            if (LLFII(jLJII)) {
                iLJIIIZ = MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZLLL(jLJII));
            } else {
                iLJIIIZ = C0F43.LJIIIZ(j);
            }
            if (LLFFF(jLJII)) {
                iLJIIIIZZ = MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZIZ(jLJII));
            } else {
                iLJIIIIZZ = C0F43.LJIIIIZZ(j);
            }
            long jLIZ = C386410Eyi.LIZ(C0F42.LJFF(iLJIIIZ, j), C0F42.LJ(iLJIIIIZZ, j));
            if (LLFF()) {
                if (!LLFII(this.n.LJII())) {
                    fLIZLLL = C387000Ezf.LIZLLL(jLIZ);
                } else {
                    fLIZLLL = C387000Ezf.LIZLLL(this.n.LJII());
                }
                if (!LLFFF(this.n.LJII())) {
                    fLIZIZ = C387000Ezf.LIZIZ(jLIZ);
                } else {
                    fLIZIZ = C387000Ezf.LIZIZ(this.n.LJII());
                }
                long jLIZ2 = C386410Eyi.LIZ(fLIZLLL, fLIZIZ);
                if (C387000Ezf.LIZLLL(jLIZ) != 0.0f && C387000Ezf.LIZIZ(jLIZ) != 0.0f) {
                    long jLIZ3 = this.q.LIZ(jLIZ2, jLIZ);
                    jLIZ = C386410Eyi.LIZ(C387000Ezf.LIZLLL(jLIZ2) * C0F4Q.LIZ(jLIZ3), C387000Ezf.LIZIZ(jLIZ2) * C0F4Q.LIZIZ(jLIZ3));
                } else {
                    jLIZ = C387000Ezf.LIZIZ;
                }
            }
            return C0F43.LIZ(j, C0F42.LJFF(MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZLLL(jLIZ)), j), 0, C0F42.LJ(MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZIZ(jLIZ)), j), 0, 10);
        }
        return C0F43.LIZ(j, C0F43.LJII(j), 0, C0F43.LJI(j), 0, 10);
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        C0FCX c0fcxLJJI = c0f3u.LJJI(LLFZ(j));
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(c0fcxLJJI, 56));
    }

    @Override // X.C0FI0
    public final int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        if (LLFF()) {
            long jLLFZ = LLFZ(C0F42.LIZ(0, i, 0, UserPublishActiveness.INVALID_VALUE));
            return Math.max(C0F43.LJIIIIZZ(jLLFZ), c0f4z.LJIIIIZZ(i));
        }
        return c0f4z.LJIIIIZZ(i);
    }

    @Override // X.C0FI0
    public final int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        if (LLFF()) {
            long jLLFZ = LLFZ(C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, i));
            return Math.max(C0F43.LJIIIZ(jLLFZ), c0f4z.LJIILL(i));
        }
        return c0f4z.LJIILL(i);
    }

    @Override // X.C0FI0
    public final int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        if (LLFF()) {
            long jLLFZ = LLFZ(C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, i));
            return Math.max(C0F43.LJIIIZ(jLLFZ), c0f4z.LJ(i));
        }
        return c0f4z.LJ(i);
    }

    @Override // X.C0FI0
    public final int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        if (LLFF()) {
            long jLLFZ = LLFZ(C0F42.LIZ(0, i, 0, UserPublishActiveness.INVALID_VALUE));
            return Math.max(C0F43.LJIIIIZZ(jLLFZ), c0f4z.LJIILJJIL(i));
        }
        return c0f4z.LJIILJJIL(i);
    }

    public PainterNode(Painter painter, boolean z, C0F24 c0f24, C0F4O c0f4o, float f, C0FD9 c0fd9) {
        this.n = painter;
        this.o = z;
        this.p = c0f24;
        this.q = c0f4o;
        this.r = f;
        this.s = c0fd9;
    }
}
