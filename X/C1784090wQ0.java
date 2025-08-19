package X;

import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wQ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784090wQ0 {
    public static final float[] LJIIIIZZ = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] LJIIIZ = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    public final FloatBuffer LIZ;
    public final FloatBuffer LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;

    public C1784090wQ0() {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(LJIIIIZZ);
        this.LIZ = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer2.put(LJIIIZ);
        this.LIZIZ = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.position(0);
    }

    public static void LIZ(String op) {
        Intrinsics.checkNotNullParameter(op, "op");
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(op);
            sb.append(": glError 0x");
            sb.append(Integer.toHexString(iGlGetError));
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("msg:");
            sb2.append(strRelease);
            C1EWD.LIZJ(4, "FullRectangleDrawer", StringBuilderCache.release(sb2));
        }
    }

    public final void LIZIZ(float[] mvpMatrix) {
        Intrinsics.checkNotNullParameter(mvpMatrix, "mvpMatrix");
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(this.LIZJ);
        LIZ("glUseProgram");
        GLES20.glVertexAttribPointer(this.LIZLLL, 2, 5126, false, 0, (Buffer) this.LIZ);
        GLES20.glEnableVertexAttribArray(this.LIZLLL);
        GLES20.glVertexAttribPointer(this.LJ, 2, 5126, false, 0, (Buffer) this.LIZIZ);
        GLES20.glEnableVertexAttribArray(this.LJ);
        LIZ("glEnableVertexAttribArray");
        GLES20.glUniformMatrix4fv(this.LJFF, 1, false, mvpMatrix, 0);
        LIZ("glUniformMatrix4fv");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.LJII);
        GLES20.glUniform1i(this.LJI, 0);
        GLES20.glDrawArrays(5, 0, 4);
        LIZ("glDrawArrays");
    }

    public final void LIZJ(int i) {
        this.LJII = i;
        this.LIZJ = GLES20.glCreateProgram();
        int iGlCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(iGlCreateShader, "uniform mat4 uMVPMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoord;\nvarying vec2 vTexCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTexCoord = aTexCoord;\n}\n");
        GLES20.glCompileShader(iGlCreateShader);
        int iGlCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(iGlCreateShader2, "#extension GL_OES_EGL_image_external : require\n\nprecision mediump float;\nvarying vec2 vTexCoord;\nuniform samplerExternalOES uTexture;\n\nvoid main()\n{\n gl_FragColor = texture2D(uTexture, vTexCoord);\n}");
        GLES20.glCompileShader(iGlCreateShader2);
        GLES20.glAttachShader(this.LIZJ, iGlCreateShader);
        GLES20.glAttachShader(this.LIZJ, iGlCreateShader2);
        GLES20.glLinkProgram(this.LIZJ);
        this.LIZLLL = GLES20.glGetAttribLocation(this.LIZJ, "aPosition");
        this.LJ = GLES20.glGetAttribLocation(this.LIZJ, "aTexCoord");
        this.LJFF = GLES20.glGetUniformLocation(this.LIZJ, "uMVPMatrix");
        this.LJI = GLES20.glGetUniformLocation(this.LIZJ, "uTexture");
        GLES20.glBindTexture(36197, this.LJII);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
    }
}
