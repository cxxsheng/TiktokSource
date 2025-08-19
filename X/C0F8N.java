package X;

import android.graphics.Outline;
import android.os.Build;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0F8N, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F8N {
    public InterfaceC371120Ea3 LIZ;
    public boolean LIZIZ = true;
    public final Outline LIZJ;
    public long LIZLLL;
    public InterfaceC388400F4p LJ;
    public C0FJY LJFF;
    public C0F8Q LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public C0F8Q LJIIIZ;
    public C0F8J LJIIJ;
    public float LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public boolean LJIILJJIL;
    public LayoutDirection LJIILL;
    public AbstractC388390F4o LJIILLIIL;

    public final Outline LIZIZ() {
        LJ();
        if (this.LJIILJJIL && this.LIZIZ) {
            return this.LIZJ;
        }
        return null;
    }

    public final void LJ() {
        if (this.LJII) {
            this.LJIIL = C0EYM.LIZIZ;
            long j = this.LIZLLL;
            this.LJIILIIL = j;
            this.LJIIJJI = 0.0f;
            this.LJI = null;
            this.LJII = false;
            this.LJIIIIZZ = false;
            if (this.LJIILJJIL && C387000Ezf.LIZLLL(j) > 0.0f && C387000Ezf.LIZIZ(this.LIZLLL) > 0.0f) {
                this.LIZIZ = true;
                AbstractC388390F4o abstractC388390F4oLIZ = this.LJ.LIZ(this.LIZLLL, this.LJIILL, this.LIZ);
                this.LJIILLIIL = abstractC388390F4oLIZ;
                if (abstractC388390F4oLIZ instanceof C388240F3z) {
                    C370530EXw c370530EXw = ((C388240F3z) abstractC388390F4oLIZ).LIZ;
                    this.LJIIL = C0EX3.LIZ(c370530EXw.LIZ, c370530EXw.LIZIZ);
                    this.LJIILIIL = C386410Eyi.LIZ(c370530EXw.LIZJ - c370530EXw.LIZ, c370530EXw.LIZLLL - c370530EXw.LIZIZ);
                    this.LIZJ.setRect(MathKt__MathJVMKt.roundToInt(c370530EXw.LIZ), MathKt__MathJVMKt.roundToInt(c370530EXw.LIZIZ), MathKt__MathJVMKt.roundToInt(c370530EXw.LIZJ), MathKt__MathJVMKt.roundToInt(c370530EXw.LIZLLL));
                    return;
                }
                if (abstractC388390F4oLIZ instanceof C0F8L) {
                    C0F8J c0f8j = ((C0F8L) abstractC388390F4oLIZ).LIZ;
                    float fLIZIZ = C0F8G.LIZIZ(c0f8j.LJ);
                    this.LJIIL = C0EX3.LIZ(c0f8j.LIZ, c0f8j.LIZIZ);
                    this.LJIILIIL = C386410Eyi.LIZ(c0f8j.LIZJ - c0f8j.LIZ, c0f8j.LIZLLL - c0f8j.LIZIZ);
                    if (C0F8S.LIZIZ(c0f8j)) {
                        this.LIZJ.setRoundRect(MathKt__MathJVMKt.roundToInt(c0f8j.LIZ), MathKt__MathJVMKt.roundToInt(c0f8j.LIZIZ), MathKt__MathJVMKt.roundToInt(c0f8j.LIZJ), MathKt__MathJVMKt.roundToInt(c0f8j.LIZLLL), fLIZIZ);
                        this.LJIIJJI = fLIZIZ;
                        return;
                    }
                    C0FJY c0fjyLIZ = this.LJFF;
                    if (c0fjyLIZ == null) {
                        c0fjyLIZ = C0F8Z.LIZ();
                        this.LJFF = c0fjyLIZ;
                    }
                    c0fjyLIZ.reset();
                    c0fjyLIZ.LJIIJJI(c0f8j);
                    LJFF(c0fjyLIZ);
                    return;
                }
                if (!(abstractC388390F4oLIZ instanceof C388410F4q)) {
                    return;
                }
                abstractC388390F4oLIZ.getClass();
                LJFF(null);
                return;
            }
            this.LIZJ.setEmpty();
        }
    }

    public C0F8N(InterfaceC371120Ea3 interfaceC371120Ea3) {
        this.LIZ = interfaceC371120Ea3;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.LIZJ = outline;
        long j = C387000Ezf.LIZIZ;
        this.LIZLLL = j;
        this.LJ = C0F40.LIZ;
        this.LJIIL = C0EYM.LIZIZ;
        this.LJIILIIL = j;
        this.LJIILL = LayoutDirection.Ltr;
    }

    public final void LJFF(C0F8Q c0f8q) {
        if (Build.VERSION.SDK_INT <= 28 && !c0f8q.LIZJ()) {
            this.LIZIZ = false;
            this.LIZJ.setEmpty();
            this.LJIIIIZZ = true;
        } else {
            Outline outline = this.LIZJ;
            if (c0f8q instanceof C0FJY) {
                outline.setConvexPath(((C0FJY) c0f8q).LIZIZ);
                this.LJIIIIZZ = !this.LIZJ.canClip();
            } else {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
        }
        this.LJI = c0f8q;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC372460EcD r18) {
        /*
            r17 = this;
            r2 = r17
            r2.LJ()
            X.0F8Q r0 = r2.LJI
            r11 = r18
            if (r0 == 0) goto Lf
            X.C0F8X.LIZ(r11, r0)
            return
        Lf:
            float r7 = r2.LJIIJJI
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 <= 0) goto Laa
            X.0F8Q r3 = r2.LJIIIZ
            X.0F8J r9 = r2.LJIIJ
            if (r3 == 0) goto L68
            long r0 = r2.LJIIL
            long r5 = r2.LJIILIIL
            if (r9 == 0) goto L68
            boolean r4 = X.C0F8S.LIZIZ(r9)
            if (r4 == 0) goto L68
            float r8 = r9.LIZ
            float r4 = X.C0EYM.LIZLLL(r0)
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 != 0) goto L68
            float r8 = r9.LIZIZ
            float r4 = X.C0EYM.LJ(r0)
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 != 0) goto L68
            float r10 = r9.LIZJ
            float r8 = X.C0EYM.LIZLLL(r0)
            float r4 = X.C387000Ezf.LIZLLL(r5)
            float r8 = r8 + r4
            int r4 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r4 != 0) goto L68
            float r4 = r9.LIZLLL
            float r1 = X.C0EYM.LJ(r0)
            float r0 = X.C387000Ezf.LIZIZ(r5)
            float r1 = r1 + r0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 != 0) goto L68
            long r0 = r9.LJ
            float r0 = X.C0F8G.LIZIZ(r0)
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 != 0) goto L68
        L64:
            X.C0F8X.LIZ(r11, r3)
            return
        L68:
            long r0 = r2.LJIIL
            float r4 = X.C0EYM.LIZLLL(r0)
            long r0 = r2.LJIIL
            float r5 = X.C0EYM.LJ(r0)
            long r0 = r2.LJIIL
            float r6 = X.C0EYM.LIZLLL(r0)
            long r0 = r2.LJIILIIL
            float r0 = X.C387000Ezf.LIZLLL(r0)
            float r6 = r6 + r0
            long r0 = r2.LJIIL
            float r7 = X.C0EYM.LJ(r0)
            long r0 = r2.LJIILIIL
            float r0 = X.C387000Ezf.LIZIZ(r0)
            float r7 = r7 + r0
            float r0 = r2.LJIIJJI
            long r8 = X.C0F8H.LIZ(r0, r0)
            X.0F8J r0 = X.C0F8S.LIZ(r4, r5, r6, r7, r8)
            if (r3 != 0) goto La6
            X.0FJY r3 = X.C0F8Z.LIZ()
        L9e:
            r3.LJIIJJI(r0)
            r2.LJIIJ = r0
            r2.LJIIIZ = r3
            goto L64
        La6:
            r3.reset()
            goto L9e
        Laa:
            long r0 = r2.LJIIL
            float r12 = X.C0EYM.LIZLLL(r0)
            long r0 = r2.LJIIL
            float r13 = X.C0EYM.LJ(r0)
            long r0 = r2.LJIIL
            float r14 = X.C0EYM.LIZLLL(r0)
            long r0 = r2.LJIILIIL
            float r0 = X.C387000Ezf.LIZLLL(r0)
            float r14 = r14 + r0
            long r0 = r2.LJIIL
            float r15 = X.C0EYM.LJ(r0)
            long r0 = r2.LJIILIIL
            float r0 = X.C387000Ezf.LIZIZ(r0)
            float r15 = r15 + r0
            r16 = 1
            r11.LJIIJ(r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0F8N.LIZ(X.0EcD):void");
    }

    public final boolean LIZJ(long j) {
        AbstractC388390F4o abstractC388390F4o;
        if (!this.LJIILJJIL || (abstractC388390F4o = this.LJIILLIIL) == null) {
            return true;
        }
        float fLIZLLL = C0EYM.LIZLLL(j);
        float fLJ = C0EYM.LJ(j);
        if (abstractC388390F4o instanceof C388240F3z) {
            C370530EXw c370530EXw = ((C388240F3z) abstractC388390F4o).LIZ;
            if (c370530EXw.LIZ > fLIZLLL || fLIZLLL >= c370530EXw.LIZJ || c370530EXw.LIZIZ > fLJ || fLJ >= c370530EXw.LIZLLL) {
                return false;
            }
        } else if (abstractC388390F4o instanceof C0F8L) {
            C0F8J c0f8j = ((C0F8L) abstractC388390F4o).LIZ;
            if (fLIZLLL >= c0f8j.LIZ && fLIZLLL < c0f8j.LIZJ && fLJ >= c0f8j.LIZIZ && fLJ < c0f8j.LIZLLL) {
                if (C0F8G.LIZIZ(c0f8j.LJ) + C0F8G.LIZIZ(c0f8j.LJFF) <= c0f8j.LIZJ - c0f8j.LIZ && C0F8G.LIZIZ(c0f8j.LJII) + C0F8G.LIZIZ(c0f8j.LJI) <= c0f8j.LIZJ - c0f8j.LIZ && C0F8G.LIZJ(c0f8j.LJ) + C0F8G.LIZJ(c0f8j.LJII) <= c0f8j.LIZLLL - c0f8j.LIZIZ && C0F8G.LIZJ(c0f8j.LJFF) + C0F8G.LIZJ(c0f8j.LJI) <= c0f8j.LIZLLL - c0f8j.LIZIZ) {
                    float fLIZIZ = c0f8j.LIZ + C0F8G.LIZIZ(c0f8j.LJ);
                    float fLIZJ = c0f8j.LIZIZ + C0F8G.LIZJ(c0f8j.LJ);
                    float fLIZIZ2 = c0f8j.LIZJ - C0F8G.LIZIZ(c0f8j.LJFF);
                    float fLIZJ2 = c0f8j.LIZIZ + C0F8G.LIZJ(c0f8j.LJFF);
                    float fLIZIZ3 = c0f8j.LIZJ - C0F8G.LIZIZ(c0f8j.LJI);
                    float fLIZJ3 = c0f8j.LIZLLL - C0F8G.LIZJ(c0f8j.LJI);
                    float fLIZJ4 = c0f8j.LIZLLL - C0F8G.LIZJ(c0f8j.LJII);
                    float fLIZIZ4 = c0f8j.LIZ + C0F8G.LIZIZ(c0f8j.LJII);
                    if (fLIZLLL < fLIZIZ && fLJ < fLIZJ) {
                        return C0F8R.LIZIZ(fLIZLLL, fLJ, fLIZIZ, fLIZJ, c0f8j.LJ);
                    }
                    if (fLIZLLL < fLIZIZ4 && fLJ > fLIZJ4) {
                        return C0F8R.LIZIZ(fLIZLLL, fLJ, fLIZIZ4, fLIZJ4, c0f8j.LJII);
                    }
                    if (fLIZLLL > fLIZIZ2 && fLJ < fLIZJ2) {
                        return C0F8R.LIZIZ(fLIZLLL, fLJ, fLIZIZ2, fLIZJ2, c0f8j.LJFF);
                    }
                    if (fLIZLLL > fLIZIZ3 && fLJ > fLIZJ3) {
                        return C0F8R.LIZIZ(fLIZLLL, fLJ, fLIZIZ3, fLIZJ3, c0f8j.LJI);
                    }
                } else {
                    C0FJY c0fjyLIZ = C0F8Z.LIZ();
                    c0fjyLIZ.LJIIJJI(c0f8j);
                    return C0F8R.LIZ(c0fjyLIZ, fLIZLLL, fLJ);
                }
            } else {
                return false;
            }
        } else {
            if (abstractC388390F4o instanceof C388410F4q) {
                return C0F8R.LIZ(null, fLIZLLL, fLJ);
            }
            throw new NoWhenBranchMatchedException();
        }
        return true;
    }

    public final boolean LIZLLL(InterfaceC388400F4p interfaceC388400F4p, float f, boolean z, float f2, LayoutDirection layoutDirection, InterfaceC371120Ea3 interfaceC371120Ea3) {
        boolean z2;
        this.LIZJ.setAlpha(f);
        boolean z3 = !Intrinsics.areEqual(this.LJ, interfaceC388400F4p);
        if (z3) {
            this.LJ = interfaceC388400F4p;
            this.LJII = true;
        }
        if (!z && f2 <= 0.0f) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.LJIILJJIL != z2) {
            this.LJIILJJIL = z2;
            this.LJII = true;
        }
        if (this.LJIILL != layoutDirection) {
            this.LJIILL = layoutDirection;
            this.LJII = true;
        }
        if (!Intrinsics.areEqual(this.LIZ, interfaceC371120Ea3)) {
            this.LIZ = interfaceC371120Ea3;
            this.LJII = true;
        }
        return z3;
    }
}
