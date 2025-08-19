package X;

import android.graphics.Paint;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389960FAp implements InterfaceC388360F4l {
    public final C389980FAr a = new C389980FAr();
    public final C389950FAo b = new C389950FAo(this);
    public C0FJN c;
    public C0FJN d;

    public final /* synthetic */ long LJIILL(float f) {
        return C0F05.LIZIZ(this, f);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ long LJJII(long j) {
        return C386950Eza.LIZJ(this, j);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ int LJJIJIIJIL(float f) {
        return C386950Eza.LIZ(f, this);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ float LJJIJIL(long j) {
        return C386950Eza.LIZIZ(this, j);
    }

    @Override // X.InterfaceC371130Ea4
    public final /* synthetic */ float LJJJIL(long j) {
        return C0F05.LIZ(this, j);
    }

    @Override // X.InterfaceC388360F4l
    public final C389950FAo LJJIJ() {
        return this.b;
    }

    @Override // X.InterfaceC388360F4l
    public final long LIZIZ() {
        return this.b.LIZIZ();
    }

    @Override // X.InterfaceC388360F4l
    public final LayoutDirection getLayoutDirection() {
        return this.a.LIZIZ;
    }

    @Override // X.InterfaceC388360F4l
    public final long LJJLJLI() {
        return C386410Eyi.LIZIZ(this.b.LIZIZ());
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.a.LIZ.getDensity();
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.a.LIZ.getFontScale();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return f * getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return i / getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return f / getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return LJIILL(LJLJLJ(f));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0FJN LJIILJJIL(X.AbstractC390430FCk r7) {
        /*
            r6 = this;
            X.0FCi r0 = X.C390410FCi.LIZ
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            r0 = 0
            if (r1 == 0) goto L17
            X.0FJN r2 = r6.c
            if (r2 != 0) goto L16
            X.0FJN r2 = X.C0FEF.LIZ()
            r2.LIZIZ(r0)
            r6.c = r2
        L16:
            return r2
        L17:
            boolean r0 = r7 instanceof X.C390400FCh
            if (r0 == 0) goto L9f
            X.0FJN r2 = r6.d
            r3 = 1
            if (r2 != 0) goto L29
            X.0FJN r2 = X.C0FEF.LIZ()
            r2.LIZIZ(r3)
            r6.d = r2
        L29:
            float r0 = r2.getStrokeWidth()
            X.0FCh r7 = (X.C390400FCh) r7
            float r1 = r7.LIZ
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L38
            r2.setStrokeWidth(r1)
        L38:
            android.graphics.Paint r0 = r2.LIZ
            android.graphics.Paint$Cap r0 = r0.getStrokeCap()
            if (r0 != 0) goto L96
            r0 = -1
        L41:
            r5 = 3
            r4 = 2
            if (r0 == r3) goto L94
            if (r0 == r4) goto L92
            if (r0 != r5) goto L94
            r1 = 2
        L4a:
            int r0 = r7.LIZJ
            if (r1 == r0) goto L51
            r2.LJIIJJI(r0)
        L51:
            android.graphics.Paint r0 = r2.LIZ
            float r0 = r0.getStrokeMiter()
            float r1 = r7.LIZIZ
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L62
            android.graphics.Paint r0 = r2.LIZ
            r0.setStrokeMiter(r1)
        L62:
            android.graphics.Paint r0 = r2.LIZ
            android.graphics.Paint$Join r0 = r0.getStrokeJoin()
            if (r0 == 0) goto L90
            int[] r1 = X.C0FJP.LIZIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r3) goto L90
            if (r0 == r4) goto L79
            if (r0 != r5) goto L90
            r4 = 1
        L79:
            int r0 = r7.LIZLLL
            if (r4 == r0) goto L80
            r2.LJIIL(r0)
        L80:
            X.0ETo r1 = r2.LJ
            X.0ETo r0 = r7.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L16
            X.0ETo r0 = r7.LJ
            r2.LIZLLL(r0)
            return r2
        L90:
            r4 = 0
            goto L79
        L92:
            r1 = 1
            goto L4a
        L94:
            r1 = 0
            goto L4a
        L96:
            int[] r1 = X.C0FJP.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            goto L41
        L9f:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C389960FAp.LJIILJJIL(X.0FCk):X.0FJN");
    }

    public static C0FJN LJIIIIZZ(C389960FAp c389960FAp, C0F22 c0f22, AbstractC390430FCk abstractC390430FCk, float f, C0FD9 c0fd9, int i) {
        InterfaceC388360F4l.g4.getClass();
        return c389960FAp.LJ(c0f22, abstractC390430FCk, f, c0fd9, i, C0F3P.LIZJ);
    }

    @Override // X.InterfaceC388360F4l
    public final void LJJLIL(C0F8Q c0f8q, C0F22 c0f22, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LIZJ.LJIILLIIL(c0f8q, LJIIIIZZ(this, c0f22, abstractC390430FCk, f, c0fd9, i));
    }

    @Override // X.InterfaceC388360F4l
    public final void LJLL(C0F8Q c0f8q, long j, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LIZJ.LJIILLIIL(c0f8q, LIZLLL(this, j, abstractC390430FCk, f, c0fd9, i));
    }

    public static C0FJN LIZLLL(C389960FAp c389960FAp, long j, AbstractC390430FCk abstractC390430FCk, float f, C0FD9 c0fd9, int i) {
        int i2;
        InterfaceC388360F4l.g4.getClass();
        int i3 = C0F3P.LIZJ;
        C0FJN c0fjnLJIILJJIL = c389960FAp.LJIILJJIL(abstractC390430FCk);
        boolean z = false;
        if (f != 1.0f) {
            j = C0FBA.LIZIZ(j, C0FBA.LIZJ(j) * f);
        }
        long jLIZ = c0fjnLJIILJJIL.LIZ();
        int i4 = C0FBA.LJIIIIZZ;
        if (!ULong.m2047equalsimpl0(jLIZ, j)) {
            c0fjnLJIILJJIL.LJII(j);
        }
        if (c0fjnLJIILJJIL.LIZJ != null) {
            c0fjnLJIILJJIL.LJIIIZ(null);
        }
        if (!Intrinsics.areEqual(c0fjnLJIILJJIL.LIZLLL, c0fd9)) {
            c0fjnLJIILJJIL.LJFF(c0fd9);
        }
        if (c0fjnLJIILJJIL.LIZIZ != i) {
            c0fjnLJIILJJIL.LIZJ(i);
        }
        if (!c0fjnLJIILJJIL.LIZ.isFilterBitmap()) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        if (i2 != i3) {
            Paint paint = c0fjnLJIILJJIL.LIZ;
            if (i3 == 0) {
                z = true;
            }
            paint.setFilterBitmap(!z);
        }
        return c0fjnLJIILJJIL;
    }

    public final C0FJN LJ(C0F22 c0f22, AbstractC390430FCk abstractC390430FCk, float f, C0FD9 c0fd9, int i, int i2) {
        int i3;
        C0FJN c0fjnLJIILJJIL = LJIILJJIL(abstractC390430FCk);
        boolean z = false;
        if (c0f22 != null) {
            c0f22.LIZ(f, LIZIZ(), c0fjnLJIILJJIL);
        } else {
            if (c0fjnLJIILJJIL.LIZJ != null) {
                c0fjnLJIILJJIL.LJIIIZ(null);
            }
            long jLIZ = c0fjnLJIILJJIL.LIZ();
            long j = C0FBA.LIZIZ;
            if (!ULong.m2047equalsimpl0(jLIZ, j)) {
                c0fjnLJIILJJIL.LJII(j);
            }
            if (c0fjnLJIILJJIL.getAlpha() != f) {
                c0fjnLJIILJJIL.setAlpha(f);
            }
        }
        if (!Intrinsics.areEqual(c0fjnLJIILJJIL.LIZLLL, c0fd9)) {
            c0fjnLJIILJJIL.LJFF(c0fd9);
        }
        if (c0fjnLJIILJJIL.LIZIZ != i) {
            c0fjnLJIILJJIL.LIZJ(i);
        }
        if (!c0fjnLJIILJJIL.LIZ.isFilterBitmap()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        if (i3 != i2) {
            Paint paint = c0fjnLJIILJJIL.LIZ;
            if (i2 == 0) {
                z = true;
            }
            paint.setFilterBitmap(!z);
        }
        return c0fjnLJIILJJIL;
    }

    @Override // X.InterfaceC388360F4l
    public final void LJIIJJI(long j, float f, long j2, float f2, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LIZJ.LJIIJJI(f, j2, LIZLLL(this, j, abstractC390430FCk, f2, c0fd9, i));
    }

    @Override // X.InterfaceC388360F4l
    public final void LJJJI(long j, long j2, long j3, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LIZJ.LIZLLL(C0EYM.LIZLLL(j2), C0EYM.LJ(j2), C0EYM.LIZLLL(j2) + C387000Ezf.LIZLLL(j3), C0EYM.LJ(j2) + C387000Ezf.LIZIZ(j3), LIZLLL(this, j, abstractC390430FCk, f, c0fd9, i));
    }

    @Override // X.InterfaceC388360F4l
    public final void LJLLILLLL(C0F22 c0f22, long j, long j2, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LIZJ.LIZLLL(C0EYM.LIZLLL(j), C0EYM.LJ(j), C0EYM.LIZLLL(j) + C387000Ezf.LIZLLL(j2), C0EYM.LJ(j) + C387000Ezf.LIZIZ(j2), LJIIIIZZ(this, c0f22, abstractC390430FCk, f, c0fd9, i));
    }

    @Override // X.InterfaceC388360F4l
    public final void LJIJ(long j, long j2, long j3, long j4, AbstractC390430FCk abstractC390430FCk, float f, C0FD9 c0fd9, int i) {
        this.a.LIZJ.LJFF(C0EYM.LIZLLL(j2), C0EYM.LJ(j2), C0EYM.LIZLLL(j2) + C387000Ezf.LIZLLL(j3), C0EYM.LJ(j2) + C387000Ezf.LIZIZ(j3), C0F8G.LIZIZ(j4), C0F8G.LIZJ(j4), LIZLLL(this, j, abstractC390430FCk, f, c0fd9, i));
    }

    @Override // X.InterfaceC388360F4l
    public final void LJJIII(C0F22 c0f22, long j, long j2, long j3, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LIZJ.LJFF(C0EYM.LIZLLL(j), C0EYM.LJ(j), C0EYM.LIZLLL(j) + C387000Ezf.LIZLLL(j2), C0EYM.LJ(j) + C387000Ezf.LIZIZ(j2), C0F8G.LIZIZ(j3), C0F8G.LIZJ(j3), LJIIIIZZ(this, c0f22, abstractC390430FCk, f, c0fd9, i));
    }

    @Override // X.InterfaceC388360F4l
    public final void LJJLIIIJLJLI(long j, float f, float f2, long j2, long j3, float f3, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i) {
        this.a.LIZJ.LJ(C0EYM.LIZLLL(j2), C0EYM.LJ(j2), C0EYM.LIZLLL(j2) + C387000Ezf.LIZLLL(j3), C0EYM.LJ(j2) + C387000Ezf.LIZIZ(j3), f, f2, LIZLLL(this, j, abstractC390430FCk, f3, c0fd9, i));
    }

    @Override // X.InterfaceC388360F4l
    public final void LJJLIIIJJI(C0EV3 c0ev3, long j, long j2, long j3, long j4, float f, AbstractC390430FCk abstractC390430FCk, C0FD9 c0fd9, int i, int i2) {
        this.a.LIZJ.LJI(c0ev3, j, j2, j3, j4, LJ(null, abstractC390430FCk, f, c0fd9, i, i2));
    }
}
