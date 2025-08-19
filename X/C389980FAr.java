package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389980FAr {
    public InterfaceC371120Ea3 LIZ;
    public LayoutDirection LIZIZ;
    public InterfaceC372460EcD LIZJ;
    public long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389980FAr)) {
            return false;
        }
        C389980FAr c389980FAr = (C389980FAr) obj;
        return Intrinsics.areEqual(this.LIZ, c389980FAr.LIZ) && this.LIZIZ == c389980FAr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c389980FAr.LIZJ) && C387000Ezf.LIZ(this.LIZLLL, c389980FAr.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int i = C387000Ezf.LIZLLL;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawParams(density=");
        sb.append(this.LIZ);
        sb.append(", layoutDirection=");
        sb.append(this.LIZIZ);
        sb.append(", canvas=");
        sb.append(this.LIZJ);
        sb.append(", size=");
        sb.append((Object) C387000Ezf.LJFF(this.LIZLLL));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C389980FAr() {
        C373280EdX c373280EdX = C390000FAt.LIZ;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        InterfaceC372460EcD interfaceC372460EcD = new InterfaceC372460EcD() { // from class: X.0FAs
            @Override // X.InterfaceC372460EcD
            public final void LJIIIIZZ() {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJIILJJIL() {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void restore() {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void save() {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJIIIZ(float[] fArr) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LIZ(float f, float f2) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LIZJ(C0F8Q c0f8q, int i) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJII(float f, float f2) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJIILIIL(C370530EXw c370530EXw, InterfaceC369350ETi interfaceC369350ETi) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJIILLIIL(C0F8Q c0f8q, InterfaceC369350ETi interfaceC369350ETi) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJIIL(C370530EXw c370530EXw, int i) {
                LJIIJ(c370530EXw.LIZ, c370530EXw.LIZIZ, c370530EXw.LIZJ, c370530EXw.LIZLLL, i);
                throw null;
            }

            @Override // X.InterfaceC372460EcD
            public final void LJIILL(C370530EXw c370530EXw, C0FJN c0fjn) {
                LIZLLL(c370530EXw.LIZ, c370530EXw.LIZIZ, c370530EXw.LIZJ, c370530EXw.LIZLLL, c0fjn);
                throw null;
            }

            @Override // X.InterfaceC372460EcD
            public final void LIZIZ(C0EV3 c0ev3, long j, C0FJN c0fjn) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJIIJJI(float f, long j, C0FJN c0fjn) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LIZLLL(float f, float f2, float f3, float f4, InterfaceC369350ETi interfaceC369350ETi) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJIIJ(float f, float f2, float f3, float f4, int i) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJI(C0EV3 c0ev3, long j, long j2, long j3, long j4, C0FJN c0fjn) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJ(float f, float f2, float f3, float f4, float f5, float f6, C0FJN c0fjn) {
                throw new UnsupportedOperationException();
            }

            @Override // X.InterfaceC372460EcD
            public final void LJFF(float f, float f2, float f3, float f4, float f5, float f6, C0FJN c0fjn) {
                throw new UnsupportedOperationException();
            }
        };
        long j = C387000Ezf.LIZIZ;
        this.LIZ = c373280EdX;
        this.LIZIZ = layoutDirection;
        this.LIZJ = interfaceC372460EcD;
        this.LIZLLL = j;
    }
}
