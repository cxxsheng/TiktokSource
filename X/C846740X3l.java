package X;

import android.view.MotionEvent;
import java.util.ArrayList;

/* renamed from: X.0X3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846740X3l implements InterfaceC846790X3q<C846750X3m> {
    public InterfaceC846790X3q<C846740X3l> a;
    public final C846750X3m b;
    public final ArrayList<Integer> c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;

    public C846740X3l() {
        C846750X3m c846750X3m = new C846750X3m();
        this.b = c846750X3m;
        this.c = new ArrayList<>();
        this.d = 1.0f;
        this.k = 1.0f;
        c846750X3m.LJIIIZ = this;
    }

    @Override // X.InterfaceC846790X3q
    public final void onGestureBegin(C846750X3m c846750X3m) {
        InterfaceC846790X3q<C846740X3l> interfaceC846790X3q = this.a;
        if (interfaceC846790X3q != null) {
            interfaceC846790X3q.onGestureBegin(this);
        }
    }

    @Override // X.InterfaceC846790X3q
    public final void onGestureEnd(C846750X3m c846750X3m) {
        InterfaceC846790X3q<C846740X3l> interfaceC846790X3q = this.a;
        if (interfaceC846790X3q != null) {
            interfaceC846790X3q.onGestureEnd(this);
        }
        this.d = 1.0f;
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 1.0f;
        this.l = 0;
    }

    public final boolean LIZIZ(MotionEvent motionEvent) {
        C846750X3m c846750X3m = this.b;
        c846750X3m.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                c846750X3m.LIZIZ(motionEvent);
                                if (c846750X3m.LIZ == 0) {
                                    c846750X3m.LIZ();
                                } else {
                                    InterfaceC846790X3q<C846750X3m> interfaceC846790X3q = c846750X3m.LJIIIZ;
                                    if (interfaceC846790X3q != null) {
                                        interfaceC846790X3q.onGestureUpdate(c846750X3m);
                                        return true;
                                    }
                                }
                            }
                        } else {
                            c846750X3m.LIZIZ(motionEvent);
                            InterfaceC846790X3q<C846750X3m> interfaceC846790X3q2 = c846750X3m.LJIIIZ;
                            if (interfaceC846790X3q2 != null) {
                                interfaceC846790X3q2.onGestureUpdate(c846750X3m);
                                return true;
                            }
                        }
                    } else {
                        c846750X3m.LIZ();
                        return true;
                    }
                } else {
                    c846750X3m.LIZIZ = c846750X3m.LIZ;
                    int i = 0;
                    do {
                        int iFindPointerIndex = motionEvent.findPointerIndex(c846750X3m.LIZJ[i]);
                        if (iFindPointerIndex != -1) {
                            float[] fArr = c846750X3m.LJII;
                            float[] fArr2 = c846750X3m.LJFF;
                            fArr[i] = fArr2[i];
                            c846750X3m.LJIIIIZZ[i] = c846750X3m.LJI[i];
                            fArr2[i] = motionEvent.getX(iFindPointerIndex);
                            c846750X3m.LJI[i] = motionEvent.getY(iFindPointerIndex);
                        }
                        i++;
                    } while (i < 2);
                    InterfaceC846790X3q<C846750X3m> interfaceC846790X3q3 = c846750X3m.LJIIIZ;
                    if (interfaceC846790X3q3 != null) {
                        interfaceC846790X3q3.onGestureUpdate(c846750X3m);
                        return true;
                    }
                }
            } else {
                c846750X3m.LIZIZ(motionEvent);
                if (c846750X3m.LIZ == 0) {
                    c846750X3m.LIZ();
                    return true;
                }
                InterfaceC846790X3q<C846750X3m> interfaceC846790X3q4 = c846750X3m.LJIIIZ;
                if (interfaceC846790X3q4 != null) {
                    interfaceC846790X3q4.onGestureUpdate(c846750X3m);
                    return true;
                }
            }
            return true;
        }
        InterfaceC846790X3q<C846750X3m> interfaceC846790X3q5 = c846750X3m.LJIIIZ;
        if (interfaceC846790X3q5 != null) {
            interfaceC846790X3q5.onGestureBegin(c846750X3m);
        }
        c846750X3m.LIZIZ(motionEvent);
        return true;
    }

    @Override // X.InterfaceC846790X3q
    public final void onGestureUpdate(C846750X3m c846750X3m) {
        C846750X3m c846750X3m2 = c846750X3m;
        if (this.b.LIZ == 1) {
            this.d = 1.0f;
            this.k = 1.0f;
        } else {
            float[] fArr = c846750X3m2.LIZLLL;
            float f = fArr[1] - fArr[0];
            float[] fArr2 = c846750X3m2.LJ;
            float f2 = fArr2[1] - fArr2[0];
            float[] fArr3 = c846750X3m2.LJFF;
            float f3 = fArr3[1] - fArr3[0];
            float[] fArr4 = c846750X3m2.LJI;
            float f4 = fArr4[1] - fArr4[0];
            float fHypot = (float) Math.hypot(f, f2);
            float fHypot2 = (float) Math.hypot(f3, f4);
            float f5 = this.d;
            float f6 = fHypot2 / fHypot;
            this.d = f6;
            this.k = f6 / f5;
            this.g = LIZ(c846750X3m2.LJFF, c846750X3m2.LIZ);
            this.h = LIZ(c846750X3m2.LJI, c846750X3m2.LIZ);
        }
        float fLIZ = LIZ(c846750X3m2.LJFF, c846750X3m2.LIZ) - LIZ(c846750X3m2.LJII, c846750X3m2.LIZ);
        this.i = fLIZ;
        this.e += fLIZ;
        float fLIZ2 = LIZ(c846750X3m2.LJI, c846750X3m2.LIZ) - LIZ(c846750X3m2.LJIIIIZZ, c846750X3m2.LIZ);
        this.j = fLIZ2;
        this.f += fLIZ2;
        if (this.b.LIZ == 1) {
            if (this.l == 0) {
                if (Math.abs(this.e) - Math.abs(this.f) >= 0) {
                    if (this.e < -10 && !this.c.contains(1)) {
                        this.l = 1;
                    }
                    if (this.e > 10 && !this.c.contains(3)) {
                        this.l = 3;
                    }
                } else {
                    if (this.f < -10 && !this.c.contains(2)) {
                        this.l = 2;
                    }
                    if (this.f > 10 && !this.c.contains(4)) {
                        this.l = 4;
                    }
                }
            }
        } else {
            this.l = -1;
        }
        InterfaceC846790X3q<C846740X3l> interfaceC846790X3q = this.a;
        if (interfaceC846790X3q != null) {
            interfaceC846790X3q.onGestureUpdate(this);
        }
    }

    public final float LIZ(float[] fArr, int i) {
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
