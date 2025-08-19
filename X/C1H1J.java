package X;

import android.opengl.GLES20;
import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: X.1H1J, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H1J extends C1H1P {
    public int LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public final float[] LJ = new float[16];
    public final float[][] LJFF = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 4, 4);
    public FloatBuffer LIZLLL = LIZLLL(LJ());

    @Override // X.C1H1P, X.C1H1Z
    public final String LIZ() {
        return "uniform mat4 uMatrix;\nattribute vec2 aPosition;\nattribute vec4 aColor;\nvarying vec4 v_Color;\nvoid main() {\n  v_Color = aColor;\n gl_PointSize = 30.0;\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n}\n";
    }

    @Override // X.C1H1P, X.C1H1Z
    public final String LIZIZ() {
        return "precision mediump float;\nvarying vec4 v_Color;\nvoid main() {\n  gl_FragColor = v_Color;\n}\n";
    }

    public final float[] LJ() {
        int i = this.LIZ;
        float f = ((i >>> 16) & 255) / 255.0f;
        float f2 = ((i >>> 8) & 255) / 255.0f;
        float f3 = (i & 255) / 255.0f;
        float f4 = ((i >>> 24) & 255) / 255.0f;
        int i2 = this.LIZIZ;
        float f5 = ((i2 >>> 16) & 255) / 255.0f;
        float f6 = ((i2 >>> 8) & 255) / 255.0f;
        float f7 = (i2 & 255) / 255.0f;
        float f8 = ((i2 >>> 24) & 255) / 255.0f;
        float[][] fArr = this.LJFF;
        float[] fArr2 = fArr[0];
        fArr2[0] = f;
        fArr2[1] = f2;
        fArr2[2] = f3;
        fArr2[3] = f4;
        float[] fArr3 = fArr[1];
        fArr3[0] = f5;
        fArr3[1] = f6;
        fArr3[2] = f7;
        fArr3[3] = f8;
        float[] fArr4 = fArr[2];
        fArr4[0] = f5;
        fArr4[1] = f6;
        fArr4[2] = f7;
        fArr4[3] = f8;
        float[] fArr5 = fArr[3];
        fArr5[0] = f;
        fArr5[1] = f2;
        fArr5[2] = f3;
        fArr5[3] = f4;
        int i3 = this.LIZJ / 90;
        if (i3 != 0) {
            int length = i3 % fArr.length;
            float[][] fArr6 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, length, 4);
            for (int i4 = 0; i4 < length; i4++) {
                fArr6[i4] = fArr[(fArr.length - length) + i4];
            }
            for (int length2 = fArr.length - 1; length2 >= length; length2--) {
                fArr[length2] = fArr[length2 - length];
            }
            for (int i5 = 0; i5 < length; i5++) {
                fArr[i5] = fArr6[i5];
            }
        }
        int i6 = 0;
        int i7 = 0;
        do {
            int i8 = 0;
            do {
                this.LJ[i7] = this.LJFF[i6][i8];
                i7++;
                i8++;
            } while (i8 < 4);
            i6++;
        } while (i6 < 4);
        return this.LJ;
    }

    public static FloatBuffer LIZLLL(float[] fArr) {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr, 0, fArr.length);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    @Override // X.C1H1P, X.C1H1Z
    public final void LIZJ(int i, C1H1R[] c1h1rArr) {
        GLES20.glEnable(3042);
        this.LIZLLL.position(0);
        GLES20.glVertexAttribPointer(c1h1rArr[3].LIZ, 4, 5126, false, 0, (Buffer) this.LIZLLL);
        GLES20.glEnableVertexAttribArray(c1h1rArr[3].LIZ);
    }

    public C1H1J(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3 - 180;
    }
}
