package X;

import android.opengl.GLES20;

/* renamed from: X.0wPU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783770wPU {
    public static final float[] LJ = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public C1783790wPW LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final void LIZIZ() {
        C1783790wPW c1783790wPW = this.LIZ;
        if (c1783790wPW != null) {
            int i = c1783790wPW.LIZ;
            if (i != 0) {
                GLES20.glDeleteProgram(i);
                c1783790wPW.LIZ = 0;
            }
            this.LIZ = null;
        }
        int i2 = this.LIZIZ;
        if (i2 != 0) {
            GLES20.glDeleteBuffers(1, new int[]{i2}, 0);
            this.LIZIZ = 0;
        }
    }

    public final void LIZJ() {
        double d = 0.0f;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        this.LIZ.LIZ();
        GLES20.glUniformMatrix2fv(this.LIZJ, 1, false, new float[]{fCos, fSin, -fSin, fCos}, 0);
    }

    public final void LIZ(int i) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i);
        GLES20.glBindBuffer(34962, this.LIZIZ);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, 0);
        this.LIZ.LIZ();
        GLES20.glDrawArrays(5, 0, 4);
    }
}
