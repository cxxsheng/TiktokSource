package X;

import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: X.0wQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1784490wQe extends C1784500wQf {
    public int LJIIJ;
    public int LJIIJJI;

    public final void LIZJ() {
        int i = this.LIZJ;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.LIZJ = 0;
        }
        int i2 = this.LIZLLL;
        if (i2 != 0) {
            GLES20.glDeleteBuffers(1, new int[]{i2}, 0);
            this.LIZLLL = 0;
        }
        int i3 = this.LJ;
        if (i3 != 0) {
            GLES20.glDeleteBuffers(1, new int[]{i3}, 0);
            this.LJ = 0;
        }
        this.LJIIIZ = false;
        int i4 = this.LJIIJ;
        if (i4 != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i4}, 0);
            this.LJIIJ = 0;
        }
        int i5 = this.LJIIJJI;
        if (i5 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i5}, 0);
            this.LJIIJJI = 0;
        }
    }

    public final boolean LIZLLL(int i, int i2) {
        int iGlCreateProgram;
        int iLIZJ;
        boolean z = C1784140wQ5.LIZ;
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        this.LJIIJ = iArr[0];
        this.LIZ = i;
        this.LIZIZ = i2;
        String[] strArrLIZ = LIZ();
        String str = strArrLIZ[0];
        String str2 = strArrLIZ[1];
        int iLIZJ2 = C1784140wQ5.LIZJ(35633, str);
        if (iLIZJ2 != 0 && (iLIZJ = C1784140wQ5.LIZJ(35632, str2)) != 0) {
            iGlCreateProgram = GLES20.glCreateProgram();
            C1784140wQ5.LIZ("glCreateProgram");
            GLES20.glAttachShader(iGlCreateProgram, iLIZJ2);
            C1784140wQ5.LIZ("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iLIZJ);
            C1784140wQ5.LIZ("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr2 = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr2, 0);
            if (iArr2[0] != 1) {
                GLES20.glDeleteProgram(iGlCreateProgram);
                iGlCreateProgram = 0;
            }
        } else {
            iGlCreateProgram = 0;
        }
        this.LIZJ = iGlCreateProgram;
        if (iGlCreateProgram != 0) {
            GLES20.glBindAttribLocation(iGlCreateProgram, 0, "a_pos");
            GLES20.glBindAttribLocation(iGlCreateProgram, 1, "a_tex");
            this.LJFF = GLES20.glGetUniformLocation(iGlCreateProgram, "u_mvp");
            this.LJI = GLES20.glGetUniformLocation(iGlCreateProgram, "u_tex_trans");
            this.LJII = GLES20.glGetUniformLocation(iGlCreateProgram, "fmt_changed");
            if (C1784140wQ5.LIZ("TextureDrawer glBindAttribLocation")) {
                this.LJIIIIZZ = new FloatBuffer[4];
                float[] fArr = C1784510wQg.LIZ;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32);
                byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
                this.LJIIIIZZ[0] = byteBufferAllocateDirect.asFloatBuffer();
                this.LJIIIIZZ[0].put(fArr);
                this.LJIIIIZZ[0].rewind();
                float[] fArr2 = C1784510wQg.LIZIZ;
                ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(32);
                byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
                this.LJIIIIZZ[1] = byteBufferAllocateDirect2.asFloatBuffer();
                this.LJIIIIZZ[1].put(fArr2);
                this.LJIIIIZZ[1].rewind();
                float[] fArr3 = C1784510wQg.LIZJ;
                ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(32);
                byteBufferAllocateDirect3.order(ByteOrder.nativeOrder());
                this.LJIIIIZZ[2] = byteBufferAllocateDirect3.asFloatBuffer();
                this.LJIIIIZZ[2].put(fArr3);
                this.LJIIIIZZ[2].rewind();
                float[] fArr4 = C1784510wQg.LIZLLL;
                ByteBuffer byteBufferAllocateDirect4 = ByteBuffer.allocateDirect(32);
                byteBufferAllocateDirect4.order(ByteOrder.nativeOrder());
                this.LJIIIIZZ[3] = byteBufferAllocateDirect4.asFloatBuffer();
                this.LJIIIIZZ[3].put(fArr4);
                this.LJIIIIZZ[3].rewind();
                float[] fArr5 = C1784510wQg.LJ;
                ByteBuffer byteBufferAllocateDirect5 = ByteBuffer.allocateDirect(32);
                byteBufferAllocateDirect5.order(ByteOrder.nativeOrder());
                FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect5.asFloatBuffer();
                floatBufferAsFloatBuffer.put(fArr5);
                floatBufferAsFloatBuffer.rewind();
                int[] iArr3 = new int[2];
                GLES20.glGenBuffers(2, iArr3, 0);
                int i3 = iArr3[0];
                this.LIZLLL = i3;
                this.LJ = iArr3[1];
                GLES20.glBindBuffer(34962, i3);
                GLES20.glBufferData(34962, 32, this.LJIIIIZZ[0].rewind(), 35044);
                GLES20.glBindBuffer(34962, this.LJ);
                GLES20.glBufferData(34962, 32, floatBufferAsFloatBuffer, 35044);
                GLES20.glBindBuffer(34962, 0);
                LIZIZ();
                GLES20.glBindBuffer(34962, 0);
                if (C1784140wQ5.LIZ("TextureDrawer setup VAO, VBOs.")) {
                    this.LJIIIZ = true;
                    this.LJIIJJI = C1784140wQ5.LIZIZ(i, i2);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
