package X;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* renamed from: X.1H0E, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H0E extends C1H0A {
    public final int[] LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final /* synthetic */ C1H05 LJIIIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1H0E(C1H05 c1h05, int i, int i2) {
        super(c1h05, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, i, 12325, i2, 12326, 0, 12344});
        this.LJIIIZ = c1h05;
        this.LIZJ = new int[1];
        this.LIZLLL = 8;
        this.LJ = 8;
        this.LJFF = 8;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = 0;
    }

    public final int LIZ(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        if (!egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.LIZJ)) {
            return 0;
        }
        return this.LIZJ[0];
    }
}
