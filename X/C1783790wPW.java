package X;

import android.opengl.GLES20;

/* renamed from: X.0wPW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783790wPW {
    public int LIZ = GLES20.glCreateProgram();
    public C1783800wPX LIZIZ;
    public C1783800wPX LIZJ;

    public final void LIZ() {
        GLES20.glUseProgram(this.LIZ);
    }

    public final boolean LIZIZ(String str, String str2) {
        int i;
        int i2;
        int iGlCreateProgram = this.LIZ;
        if (iGlCreateProgram == 0) {
            iGlCreateProgram = GLES20.glCreateProgram();
        }
        C1783800wPX c1783800wPX = this.LIZIZ;
        if (c1783800wPX != null && (i2 = c1783800wPX.LIZ) != 0) {
            GLES20.glDeleteShader(i2);
            c1783800wPX.LIZ = 0;
        }
        C1783800wPX c1783800wPX2 = this.LIZJ;
        if (c1783800wPX2 != null && (i = c1783800wPX2.LIZ) != 0) {
            GLES20.glDeleteShader(i);
            c1783800wPX2.LIZ = 0;
        }
        this.LIZIZ = new C1783800wPX(str, 35633);
        this.LIZJ = new C1783800wPX(str2, 35632);
        GLES20.glAttachShader(iGlCreateProgram, this.LIZIZ.LIZ);
        GLES20.glAttachShader(iGlCreateProgram, this.LIZJ.LIZ);
        int iGlGetError = GLES20.glGetError();
        int i3 = 0;
        while (iGlGetError != 0) {
            iGlGetError = GLES20.glGetError();
            i3++;
            if (i3 >= 32) {
                break;
            }
        }
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        C1783800wPX c1783800wPX3 = this.LIZIZ;
        int i4 = c1783800wPX3.LIZ;
        if (i4 != 0) {
            GLES20.glDeleteShader(i4);
            c1783800wPX3.LIZ = 0;
        }
        C1783800wPX c1783800wPX4 = this.LIZJ;
        int i5 = c1783800wPX4.LIZ;
        if (i5 != 0) {
            GLES20.glDeleteShader(i5);
            c1783800wPX4.LIZ = 0;
        }
        this.LIZIZ = null;
        this.LIZJ = null;
        if (iArr[0] != 1) {
            GLES20.glGetProgramInfoLog(iGlCreateProgram);
            return false;
        }
        int i6 = this.LIZ;
        if (i6 != iGlCreateProgram && i6 != 0) {
            GLES20.glDeleteProgram(i6);
        }
        this.LIZ = iGlCreateProgram;
        return true;
    }
}
