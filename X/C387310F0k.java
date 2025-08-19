package X;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimationKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0F0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387310F0k implements InterfaceC384620Evp {
    public final int LIZ;
    public final List<C0FCX> LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC387320F0l LIZLLL;
    public final InterfaceC387330F0m LJ;
    public final LayoutDirection LJFF;
    public final boolean LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final long LJIIJ;
    public final Object LJIIJJI;
    public final Object LJIIL;
    public final C387350F0o LJIILIIL;
    public int LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public boolean LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public final int[] LJIL;

    public C387310F0k() {
        throw null;
    }

    @Override // X.InterfaceC384620Evp
    public final int getIndex() {
        return this.LIZ;
    }

    @Override // X.InterfaceC384620Evp
    public final Object getKey() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC384620Evp
    public final int getOffset() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC384620Evp
    public final int getSize() {
        return this.LJIILL;
    }

    public final int LIZJ() {
        return this.LIZIZ.size();
    }

    public final int LIZ(long j) {
        if (this.LIZJ) {
            return C387380F0r.LIZJ(j);
        }
        return (int) (j >> 32);
    }

    public final long LIZIZ(int i) {
        int[] iArr = this.LJIL;
        int i2 = i * 2;
        return C371070EZy.LIZ(iArr[i2], iArr[i2 + 1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(C0F45 c0f45, boolean z) {
        int i;
        LazyLayoutAnimation lazyLayoutAnimation;
        Function1<InterfaceC389360F8h, Unit> function1;
        int iLIZJ;
        int i2;
        LazyLayoutAnimation[] lazyLayoutAnimationArr;
        if (this.LJIJI != Integer.MIN_VALUE) {
            int iLIZJ2 = LIZJ();
            for (int i3 = 0; i3 < iLIZJ2; i3++) {
                C0FCX c0fcx = this.LIZIZ.get(i3);
                int i4 = this.LJIJJ;
                if (this.LIZJ) {
                    i = c0fcx.b;
                } else {
                    i = c0fcx.a;
                }
                int i5 = i4 - i;
                int i6 = this.LJIJJLI;
                long jLIZIZ = LIZIZ(i3);
                C387340F0n c387340F0n = (C387340F0n) ((LinkedHashMap) this.LJIILIIL.LIZ).get(this.LJIIJJI);
                if (c387340F0n != null && (lazyLayoutAnimationArr = c387340F0n.LIZ) != null) {
                    lazyLayoutAnimation = lazyLayoutAnimationArr[i3];
                } else {
                    lazyLayoutAnimation = null;
                }
                if (lazyLayoutAnimation != null) {
                    if (z) {
                        lazyLayoutAnimation.LJIIJJI = jLIZIZ;
                    } else {
                        if (!C387380F0r.LIZIZ(lazyLayoutAnimation.LJIIJJI, LazyLayoutAnimation.LJIIL)) {
                            jLIZIZ = lazyLayoutAnimation.LJIIJJI;
                        }
                        long j = ((C387380F0r) lazyLayoutAnimation.LJIIIIZZ.getValue()).LIZ;
                        long jLIZ = C371070EZy.LIZ(((int) (jLIZIZ >> 32)) + ((int) (j >> 32)), C387380F0r.LIZJ(jLIZIZ) + C387380F0r.LIZJ(j));
                        if ((LIZ(jLIZIZ) <= i5 && LIZ(jLIZ) <= i5) || (LIZ(jLIZIZ) >= i6 && LIZ(jLIZ) >= i6)) {
                            lazyLayoutAnimation.LIZJ();
                        }
                        jLIZIZ = jLIZ;
                    }
                    function1 = lazyLayoutAnimation.LJIIJ;
                } else {
                    function1 = LazyLayoutAnimationKt.LIZIZ;
                }
                if (this.LJI) {
                    int i7 = (int) (jLIZIZ >> 32);
                    if (this.LIZJ) {
                        int iLIZJ3 = this.LJIJI - C387380F0r.LIZJ(jLIZIZ);
                        if (this.LIZJ) {
                            i2 = c0fcx.b;
                        } else {
                            i2 = c0fcx.a;
                        }
                        iLIZJ = iLIZJ3 - i2;
                    } else {
                        i7 = (this.LJIJI - i7) - c0fcx.a;
                        iLIZJ = C387380F0r.LIZJ(jLIZIZ);
                    }
                    jLIZIZ = C371070EZy.LIZ(i7, iLIZJ);
                }
                long j2 = this.LJIIJ;
                long jLIZ2 = C371070EZy.LIZ(((int) (jLIZIZ >> 32)) + ((int) (j2 >> 32)), C387380F0r.LIZJ(jLIZIZ) + C387380F0r.LIZJ(j2));
                if (this.LIZJ) {
                    C0F45.LJIIJJI(c0f45, c0fcx, jLIZ2, function1, 2);
                } else {
                    C0F45.LJIIIIZZ(c0f45, c0fcx, jLIZ2, function1, 2);
                }
            }
            return;
        }
        "position() should be called first".toString();
        throw new IllegalArgumentException("position() should be called first");
    }

    public final void LJ(int i, int i2, int i3) {
        int i4;
        int i5;
        this.LJIILJJIL = i;
        if (this.LIZJ) {
            i4 = i3;
        } else {
            i4 = i2;
        }
        this.LJIJI = i4;
        List<C0FCX> list = this.LIZIZ;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0FCX c0fcx = list.get(i6);
            int i7 = i6 * 2;
            if (this.LIZJ) {
                int[] iArr = this.LJIL;
                InterfaceC387320F0l interfaceC387320F0l = this.LIZLLL;
                if (interfaceC387320F0l != null) {
                    iArr[i7] = interfaceC387320F0l.LIZ(c0fcx.a, i2, this.LJFF);
                    this.LJIL[i7 + 1] = i;
                    i5 = c0fcx.b;
                } else {
                    "null horizontalAlignment when isVertical == true".toString();
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
            } else {
                int[] iArr2 = this.LJIL;
                iArr2[i7] = i;
                int i8 = i7 + 1;
                InterfaceC387330F0m interfaceC387330F0m = this.LJ;
                if (interfaceC387330F0m != null) {
                    iArr2[i8] = interfaceC387330F0m.LIZ(c0fcx.b, i3);
                    i5 = c0fcx.a;
                } else {
                    "null verticalAlignment when isVertical == false".toString();
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
            }
            i += i5;
        }
        this.LJIJJ = -this.LJII;
        this.LJIJJLI = this.LJIJI + this.LJIIIIZZ;
    }

    public C387310F0k(int i, List list, boolean z, InterfaceC387320F0l interfaceC387320F0l, InterfaceC387330F0m interfaceC387330F0m, LayoutDirection layoutDirection, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, C387350F0o c387350F0o) {
        int i5;
        int i6;
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = interfaceC387320F0l;
        this.LJ = interfaceC387330F0m;
        this.LJFF = layoutDirection;
        this.LJI = z2;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
        this.LJIIJ = j;
        this.LJIIJJI = obj;
        this.LJIIL = obj2;
        this.LJIILIIL = c387350F0o;
        this.LJIJI = Integer.MIN_VALUE;
        int size = list.size();
        int i7 = 0;
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            C0FCX c0fcx = (C0FCX) list.get(i8);
            boolean z3 = this.LIZJ;
            if (z3) {
                i5 = c0fcx.b;
            } else {
                i5 = c0fcx.a;
            }
            i7 += i5;
            if (!z3) {
                i6 = c0fcx.b;
            } else {
                i6 = c0fcx.a;
            }
            iMax = Math.max(iMax, i6);
        }
        this.LJIILL = i7;
        this.LJIILLIIL = RangesKt___RangesKt.coerceAtLeast(i7 + this.LJIIIZ, 0);
        this.LJIIZILJ = iMax;
        this.LJIL = new int[this.LIZIZ.size() * 2];
    }
}
