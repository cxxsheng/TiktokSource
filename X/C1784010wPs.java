package X;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: X.0wPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1784010wPs {
    public final FloatBuffer LIZ;
    public final float[] LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIZ;
    public final float[] LIZIZ = new float[16];
    public final int[] LJIIIIZZ = new int[1];

    public final void LIZJ() {
        int iGlCreateProgram;
        int iLIZIZ;
        int iLIZIZ2 = LIZIZ(35633, "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n");
        if (iLIZIZ2 != 0 && (iLIZIZ = LIZIZ(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n")) != 0) {
            iGlCreateProgram = GLES20.glCreateProgram();
            LIZ("glCreateProgram");
            if (iGlCreateProgram == 0) {
                C1784050wPw.LIZIZ("BXHwDecoder");
            }
            GLES20.glAttachShader(iGlCreateProgram, iLIZIZ2);
            LIZ("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iLIZIZ);
            LIZ("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                C1784050wPw.LIZIZ("BXHwDecoder");
                GLES20.glGetProgramInfoLog(iGlCreateProgram);
                C1784050wPw.LIZIZ("BXHwDecoder");
                GLES20.glDeleteProgram(iGlCreateProgram);
                iGlCreateProgram = 0;
            }
        } else {
            iGlCreateProgram = 0;
        }
        this.LIZLLL = iGlCreateProgram;
        if (iGlCreateProgram != 0) {
            this.LJI = GLES20.glGetAttribLocation(iGlCreateProgram, "aPosition");
            LIZ("glGetAttribLocation aPosition");
            if (this.LJI != -1) {
                this.LJII = GLES20.glGetAttribLocation(this.LIZLLL, "aTextureCoord");
                LIZ("glGetAttribLocation aTextureCoord");
                if (this.LJII != -1) {
                    this.LJ = GLES20.glGetUniformLocation(this.LIZLLL, "uMVPMatrix");
                    LIZ("glGetUniformLocation uMVPMatrix");
                    if (this.LJ != -1) {
                        this.LJFF = GLES20.glGetUniformLocation(this.LIZLLL, "uSTMatrix");
                        LIZ("glGetUniformLocation uSTMatrix");
                        if (this.LJFF != -1) {
                            GLES20.glGenFramebuffers(1, this.LJIIIIZZ, 0);
                            LIZ("glGenFramebuffers");
                            return;
                        }
                        throw new RuntimeException("Could not get attrib location for uSTMatrix");
                    }
                    throw new RuntimeException("Could not get attrib location for uMVPMatrix");
                }
                throw new RuntimeException("Could not get attrib location for aTextureCoord");
            }
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        throw new RuntimeException("failed creating program");
    }

    public static void LIZ(String str) {
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(": glError ");
                sb.append(iGlGetError);
                StringBuilderCache.release(sb);
                C1784050wPw.LIZIZ("BXHwDecoder");
            } else {
                return;
            }
        }
    }

    public C1784010wPs(SurfaceTexture surfaceTexture) {
        float[] fArr = new float[16];
        this.LIZJ = fArr;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.LIZ = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f});
        floatBufferAsFloatBuffer.position(0);
        if (surfaceTexture != null) {
            surfaceTexture.getTransformMatrix(fArr);
        } else {
            Matrix.setIdentityM(fArr, 0);
        }
    }

    public static int LIZIZ(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("glCreateShader type=");
        sb.append(i);
        LIZ(StringBuilderCache.release(sb));
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Could not compile shader ");
            sb2.append(i);
            sb2.append(Constants.COLON_SEPARATOR);
            StringBuilderCache.release(sb2);
            C1784050wPw.LIZIZ("BXHwDecoder");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" ");
            sb3.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
            StringBuilderCache.release(sb3);
            C1784050wPw.LIZIZ("BXHwDecoder");
            GLES20.glDeleteShader(iGlCreateShader);
            return 0;
        }
        return iGlCreateShader;
    }
}
