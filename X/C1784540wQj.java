package X;

import android.opengl.GLES20;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: X.0wQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784540wQj {
    public static final float[] LJJIZ = {1.167808f, 1.167808f, 1.167808f, 0.0f, -0.0f, -0.187877f, 2.148072f, 0.0f, 1.683611f, -0.652337f, -0.0f, 0.0f, -0.915688f, 0.347458f, -1.148145f, 1.0f};
    public static final float[] LJJJ = {1.343578f, -0.28218f, -0.061399f, -0.065297f, 1.075788f, -0.01049f, 0.002822f, -0.019598f, 1.016777f};
    public static final Float LJJJI = Float.valueOf(1.0f);
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final FloatBuffer LIZLLL;
    public final float[] LJ;
    public float[] LJFF = new float[16];
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public final int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;
    public int LJJIFFI;
    public int LJJII;
    public int LJJIII;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public int LJJIJ;
    public final float LJJIJIIJI;
    public final float LJJIJIIJIL;
    public final float LJJIJIL;
    public final float LJJIJL;
    public final float LJJIJLIJ;
    public final ShortBuffer LJJIL;

    public final void LIZ() {
        GLES20.glDeleteProgram(this.LJIIZILJ);
        GLES20.glDeleteShader(this.LJIILL);
        GLES20.glDeleteShader(this.LJIILLIIL);
        GLES20.glDeleteProgram(this.LJIIIIZZ);
        GLES20.glDeleteShader(this.LJI);
        GLES20.glDeleteShader(this.LJII);
        GLES20.glDeleteFramebuffers(1, new int[]{this.LJIILJJIL}, 0);
        int i = this.LJJIJ;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.LJJIJ = 0;
        }
        int i2 = this.LJIILIIL;
        if (i2 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.LJIILIIL = 0;
        }
        this.LJIIZILJ = 0;
        this.LJIILL = 0;
        this.LJIILLIIL = 0;
        this.LJIIIIZZ = 0;
        this.LJI = 0;
        this.LJII = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1784540wQj(X.C1784640wQt r35, int r36, int r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1784540wQj.<init>(X.0wQt, int, int, boolean):void");
    }
}
