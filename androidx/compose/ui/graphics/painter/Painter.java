package androidx.compose.ui.graphics.painter;

import X.C0EYM;
import X.C0FD9;
import X.C0FEF;
import X.C0FJN;
import X.C370530EXw;
import X.C372190Ebm;
import X.C386410Eyi;
import X.C387000Ezf;
import X.InterfaceC372460EcD;
import X.InterfaceC388360F4l;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public abstract class Painter {
    public C0FJN a;
    public boolean b;
    public C0FD9 c;
    public float d = 1.0f;
    public LayoutDirection e = LayoutDirection.Ltr;

    public abstract boolean LIZ(float f);

    public boolean LJ(C0FD9 c0fd9) {
        return false;
    }

    public void LJFF(LayoutDirection layoutDirection) {
    }

    public abstract long LJII();

    public abstract void LJIIIIZZ(InterfaceC388360F4l interfaceC388360F4l);

    public Painter() {
        new ALambdaS892S0100000_8(this, 58);
    }

    public final void LJI(InterfaceC388360F4l interfaceC388360F4l, long j, float f, C0FD9 c0fd9) {
        if (this.d != f) {
            if (!LIZ(f)) {
                if (f == 1.0f) {
                    C0FJN c0fjn = this.a;
                    if (c0fjn != null) {
                        c0fjn.setAlpha(f);
                    }
                    this.b = false;
                } else {
                    C0FJN c0fjnLIZ = this.a;
                    if (c0fjnLIZ == null) {
                        c0fjnLIZ = C0FEF.LIZ();
                        this.a = c0fjnLIZ;
                    }
                    c0fjnLIZ.setAlpha(f);
                    this.b = true;
                }
            }
            this.d = f;
        }
        if (!Intrinsics.areEqual(this.c, c0fd9)) {
            if (!LJ(c0fd9)) {
                if (c0fd9 == null) {
                    C0FJN c0fjn2 = this.a;
                    if (c0fjn2 != null) {
                        c0fjn2.LJFF(null);
                    }
                    this.b = false;
                } else {
                    C0FJN c0fjnLIZ2 = this.a;
                    if (c0fjnLIZ2 == null) {
                        c0fjnLIZ2 = C0FEF.LIZ();
                        this.a = c0fjnLIZ2;
                    }
                    c0fjnLIZ2.LJFF(c0fd9);
                    this.b = true;
                }
            }
            this.c = c0fd9;
        }
        LayoutDirection layoutDirection = interfaceC388360F4l.getLayoutDirection();
        if (this.e != layoutDirection) {
            LJFF(layoutDirection);
            this.e = layoutDirection;
        }
        float fLIZLLL = C387000Ezf.LIZLLL(interfaceC388360F4l.LIZIZ()) - C387000Ezf.LIZLLL(j);
        float fLIZIZ = C387000Ezf.LIZIZ(interfaceC388360F4l.LIZIZ()) - C387000Ezf.LIZIZ(j);
        interfaceC388360F4l.LJJIJ().LIZ.LIZJ(0.0f, 0.0f, fLIZLLL, fLIZIZ);
        if (f > 0.0f && C387000Ezf.LIZLLL(j) > 0.0f && C387000Ezf.LIZIZ(j) > 0.0f) {
            if (this.b) {
                C370530EXw c370530EXwLIZ = C372190Ebm.LIZ(C0EYM.LIZIZ, C386410Eyi.LIZ(C387000Ezf.LIZLLL(j), C387000Ezf.LIZIZ(j)));
                InterfaceC372460EcD canvas = interfaceC388360F4l.LJJIJ().getCanvas();
                C0FJN c0fjnLIZ3 = this.a;
                if (c0fjnLIZ3 == null) {
                    c0fjnLIZ3 = C0FEF.LIZ();
                    this.a = c0fjnLIZ3;
                }
                try {
                    canvas.LJIILIIL(c370530EXwLIZ, c0fjnLIZ3);
                    LJIIIIZZ(interfaceC388360F4l);
                } finally {
                    canvas.restore();
                }
            } else {
                LJIIIIZZ(interfaceC388360F4l);
            }
        }
        interfaceC388360F4l.LJJIJ().LIZ.LIZJ(-0.0f, -0.0f, -fLIZLLL, -fLIZIZ);
    }
}
