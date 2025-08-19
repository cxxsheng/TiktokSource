package X;

import android.view.MotionEvent;

/* renamed from: X.0X3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846750X3m {
    public int LIZ;
    public int LIZIZ;
    public final int[] LIZJ = new int[2];
    public final float[] LIZLLL = new float[2];
    public final float[] LJ = new float[2];
    public final float[] LJFF = new float[2];
    public final float[] LJI = new float[2];
    public final float[] LJII = new float[2];
    public final float[] LJIIIIZZ = new float[2];
    public InterfaceC846790X3q<C846750X3m> LJIIIZ;

    public final void LIZ() {
        InterfaceC846790X3q<C846750X3m> interfaceC846790X3q = this.LJIIIZ;
        if (interfaceC846790X3q != null) {
            interfaceC846790X3q.onGestureEnd(this);
        }
        int i = 0;
        this.LIZ = 0;
        this.LIZIZ = 0;
        do {
            this.LIZJ[i] = -1;
            this.LIZLLL[i] = 0.0f;
            this.LJ[i] = 0.0f;
            this.LJFF[i] = 0.0f;
            this.LJI[i] = 0.0f;
            this.LJII[i] = 0.0f;
            this.LJIIIIZZ[i] = 0.0f;
            i++;
        } while (i < 2);
    }

    public final void LIZIZ(MotionEvent motionEvent) {
        int i;
        this.LIZIZ = this.LIZ;
        int i2 = 0;
        this.LIZ = 0;
        do {
            int pointerCount = motionEvent.getPointerCount();
            int actionMasked = motionEvent.getActionMasked();
            int actionIndex = motionEvent.getActionIndex();
            if ((actionMasked == 1 || actionMasked == 6) && i2 >= actionIndex) {
                i = i2 + 1;
            } else {
                i = i2;
            }
            if (i < pointerCount && i != -1) {
                this.LIZJ[i2] = motionEvent.getPointerId(i);
                this.LJII[i2] = motionEvent.getX(i);
                float[] fArr = this.LIZLLL;
                float f = this.LJII[i2];
                fArr[i2] = f;
                this.LJFF[i2] = f;
                this.LJIIIIZZ[i2] = motionEvent.getY(i);
                float[] fArr2 = this.LJ;
                float f2 = this.LJIIIIZZ[i2];
                fArr2[i2] = f2;
                this.LJI[i2] = f2;
                this.LIZ++;
            } else {
                this.LIZJ[i2] = -1;
            }
            i2++;
        } while (i2 < 2);
    }
}
