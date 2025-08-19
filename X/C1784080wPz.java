package X;

import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: X.0wPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784080wPz {
    public static final float[] LJIILLIIL;
    public static final int LJIJ;
    public final FloatBuffer LIZ;
    public final FloatBuffer LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int[] LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int[] LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public ByteBuffer LJIIL;
    public ByteBuffer LJIILIIL;
    public ByteBuffer LJIILJJIL;
    public static final String LJIILL = C1784080wPz.class.getSimpleName();
    public static final float[] LJIIZILJ = {0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};

    public C1784080wPz() {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(LJIILLIIL);
        this.LIZ = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer2.put(LJIIZILJ);
        this.LIZIZ = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.position(0);
    }

    public final void LIZIZ() {
        ByteBuffer byteBuffer = this.LJIIL;
        if (byteBuffer != null) {
            byteBuffer.clear();
            this.LJIIL = null;
        }
        ByteBuffer byteBuffer2 = this.LJIILIIL;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
            this.LJIILIIL = null;
        }
        ByteBuffer byteBuffer3 = this.LJIILJJIL;
        if (byteBuffer3 != null) {
            byteBuffer3.clear();
            this.LJIILJJIL = null;
        }
        GLES20.glDeleteProgram(this.LIZJ);
        int[] iArr = this.LJFF;
        GLES20.glDeleteBuffers(iArr.length, iArr, 0);
        int[] iArr2 = this.LJIIIZ;
        GLES20.glDeleteTextures(iArr2.length, iArr2, 0);
    }

    static {
        float[] fArr = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f};
        LJIILLIIL = fArr;
        LJIJ = fArr.length / 3;
    }

    public final int LIZ() {
        int iGlCreateProgram;
        int iLIZ;
        int iLIZ2 = C1784040wPv.LIZ(35633, "attribute vec4 av_Position;\nattribute vec2 af_Position;\nvarying vec2 v_texPo;\nvoid main() {\ngl_Position = av_Position;\nv_texPo = af_Position;\n}");
        if (iLIZ2 != 0 && (iLIZ = C1784040wPv.LIZ(35632, "precision mediump float;\nvarying vec2 v_texPo;\nuniform sampler2D sampler_y;\nuniform sampler2D sampler_u;\nuniform sampler2D sampler_v;\nvoid main() {\nfloat y, u, v;\nvec3 rgb;\ny = texture2D(sampler_y, v_texPo).r;\nu = texture2D(sampler_u, v_texPo).r - 0.5;\nv = texture2D(sampler_v, v_texPo).r - 0.5;\nrgb.r = y + 1.403 * v;\nrgb.g = y - 0.344 * u - 0.714 * v;\nrgb.b = y + 1.770 * u;\ngl_FragColor = vec4(rgb, 1);\n}")) != 0) {
            iGlCreateProgram = GLES20.glCreateProgram();
            if (iGlCreateProgram != 0) {
                GLES20.glAttachShader(iGlCreateProgram, iLIZ2);
                GLES20.glAttachShader(iGlCreateProgram, iLIZ);
                GLES20.glLinkProgram(iGlCreateProgram);
                int[] iArr = new int[1];
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                if (iArr[0] != 1) {
                    C1784050wPw.LIZIZ("BXGLUtils");
                    GLES20.glDeleteProgram(iGlCreateProgram);
                    iGlCreateProgram = 0;
                }
            }
        } else {
            iGlCreateProgram = 0;
        }
        this.LIZJ = iGlCreateProgram;
        String str = LJIILL;
        if (iGlCreateProgram == 0) {
            C1784050wPw.LIZIZ(str);
            return -1;
        }
        this.LIZLLL = GLES20.glGetAttribLocation(iGlCreateProgram, "av_Position");
        this.LJ = GLES20.glGetAttribLocation(this.LIZJ, "af_Position");
        this.LJI = GLES20.glGetUniformLocation(this.LIZJ, "sampler_y");
        this.LJII = GLES20.glGetUniformLocation(this.LIZJ, "sampler_u");
        this.LJIIIIZZ = GLES20.glGetUniformLocation(this.LIZJ, "sampler_v");
        int[] iArr2 = new int[3];
        this.LJIIIZ = iArr2;
        GLES20.glGenTextures(3, iArr2, 0);
        for (int i : this.LJIIIZ) {
            GLES20.glBindTexture(3553, i);
            GLES20.glTexParameteri(3553, 10242, 10497);
            GLES20.glTexParameteri(3553, 10243, 10497);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glBindTexture(3553, 0);
        }
        int[] iArr3 = new int[1];
        this.LJFF = iArr3;
        GLES20.glGenBuffers(1, iArr3, 0);
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("glGenBuffers");
            sb.append("glError, error Code:");
            sb.append(iGlGetError);
            StringBuilderCache.release(sb);
            C1784050wPw.LIZIZ(str);
        }
        GLES20.glBindBuffer(34962, this.LJFF[0]);
        GLES20.glBufferData(34962, 96, null, 35044);
        GLES20.glBufferSubData(34962, 0, 48, this.LIZ);
        GLES20.glBufferSubData(34962, 48, 48, this.LIZIZ);
        GLES20.glBindBuffer(34962, 0);
        return iGlGetError;
    }

    public final void LIZJ(int i, int i2, byte[] bArr) {
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        int i3 = i * i2;
        byte[] bArr2 = new byte[i3];
        int i4 = i3 / 4;
        byte[] bArr3 = new byte[i4];
        byte[] bArr4 = new byte[i4];
        int i5 = i * i2;
        if (i5 >= 0) {
            System.arraycopy(bArr, 0, bArr2, 0, i5);
        }
        int i6 = this.LJIIJ * this.LJIIJJI;
        int i7 = i6 / 4;
        if (i7 >= 0) {
            System.arraycopy(bArr, i6, bArr3, 0, i7);
        }
        int i8 = this.LJIIJ * this.LJIIJJI;
        int i9 = i8 / 4;
        if (i9 >= 0) {
            System.arraycopy(bArr, (i8 * 5) / 4, bArr4, 0, i9);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
        byteBufferOrder.put(bArr2);
        this.LJIIL = byteBufferOrder;
        byteBufferOrder.position(0);
        ByteBuffer byteBufferOrder2 = ByteBuffer.allocateDirect(i4).order(ByteOrder.nativeOrder());
        byteBufferOrder2.put(bArr3);
        this.LJIILIIL = byteBufferOrder2;
        byteBufferOrder2.position(0);
        ByteBuffer byteBufferOrder3 = ByteBuffer.allocateDirect(i4).order(ByteOrder.nativeOrder());
        byteBufferOrder3.put(bArr4);
        this.LJIILJJIL = byteBufferOrder3;
        byteBufferOrder3.position(0);
    }
}
