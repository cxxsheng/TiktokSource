package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359451HHo implements InterfaceC2359521HHv<C2359481HHr> {
    public final LinkedList<InterfaceC2359521HHv<C2359451HHo>> LIZ = new LinkedList<>();
    public final C2359481HHr LIZIZ;
    public final ArrayList<Integer> LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;

    public C2359451HHo() {
        C2359481HHr c2359481HHr = new C2359481HHr();
        this.LIZIZ = c2359481HHr;
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = 1.0f;
        this.LJIIJ = 1.0f;
        c2359481HHr.LJIIIZ = this;
    }

    @Override // X.InterfaceC2359521HHv
    public final void onGestureBegin(C2359481HHr detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        Iterator<InterfaceC2359521HHv<C2359451HHo>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onGestureBegin(this);
        }
    }

    @Override // X.InterfaceC2359521HHv
    public final void onGestureEnd(C2359481HHr detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        Iterator<InterfaceC2359521HHv<C2359451HHo>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onGestureEnd(this);
        }
        this.LIZLLL = 1.0f;
        this.LJ = 0.0f;
        this.LJFF = 0.0f;
        this.LJI = 0.0f;
        this.LJII = 0.0f;
        this.LJIIIIZZ = 0.0f;
        this.LJIIIZ = 0.0f;
        this.LJIIJ = 1.0f;
        this.LJIIJJI = 0;
    }

    @Override // X.InterfaceC2359521HHv
    public final void onGestureUpdate(C2359481HHr c2359481HHr) {
        C2359481HHr detector = c2359481HHr;
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (this.LIZIZ.LIZ == 1) {
            this.LIZLLL = 1.0f;
            this.LJIIJ = 1.0f;
        } else {
            float[] fArr = detector.LIZLLL;
            float f = fArr[1] - fArr[0];
            float[] fArr2 = detector.LJ;
            float f2 = fArr2[1] - fArr2[0];
            float[] fArr3 = detector.LJFF;
            float f3 = fArr3[1] - fArr3[0];
            float[] fArr4 = detector.LJI;
            float f4 = fArr4[1] - fArr4[0];
            float fHypot = (float) Math.hypot(f, f2);
            float fHypot2 = (float) Math.hypot(f3, f4);
            float f5 = this.LIZLLL;
            float f6 = fHypot2 / fHypot;
            this.LIZLLL = f6;
            this.LJIIJ = f6 / f5;
            this.LJI = LIZ(detector.LJFF, detector.LIZ);
            this.LJII = LIZ(detector.LJI, detector.LIZ);
        }
        float fLIZ = LIZ(detector.LJFF, detector.LIZ) - LIZ(detector.LJII, detector.LIZ);
        this.LJIIIIZZ = fLIZ;
        this.LJ += fLIZ;
        float fLIZ2 = LIZ(detector.LJI, detector.LIZ) - LIZ(detector.LJIIIIZZ, detector.LIZ);
        this.LJIIIZ = fLIZ2;
        this.LJFF += fLIZ2;
        if (this.LIZIZ.LIZ == 1) {
            if (this.LJIIJJI == 0) {
                if (Math.abs(this.LJ) - Math.abs(this.LJFF) >= 0.0f) {
                    if (this.LJ < -10.0f && !this.LIZJ.contains(1)) {
                        this.LJIIJJI = 1;
                    }
                    if (this.LJ > 10.0f && !this.LIZJ.contains(3)) {
                        this.LJIIJJI = 3;
                    }
                } else {
                    if (this.LJFF < -10.0f && !this.LIZJ.contains(2)) {
                        this.LJIIJJI = 2;
                    }
                    if (this.LJFF > 10.0f && !this.LIZJ.contains(4)) {
                        this.LJIIJJI = 4;
                    }
                }
            }
        } else {
            this.LJIIJJI = -1;
        }
        Iterator<InterfaceC2359521HHv<C2359451HHo>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onGestureUpdate(this);
        }
    }

    public static float LIZ(float[] fArr, int i) {
        float f = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            f += fArr[i2];
        }
        if (i <= 0) {
            return 0.0f;
        }
        return f / i;
    }
}
