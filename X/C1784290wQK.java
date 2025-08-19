package X;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: X.0wQK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784290wQK {
    public static final float[] LIZ;

    static {
        float[] fArr = new float[16];
        LIZ = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    public static FloatBuffer LIZJ(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    public static void LIZ(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": glError 0x");
            sb.append(Integer.toHexString(iGlGetError));
            RecorderLog.LIZIZ("GlUtil", StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(int i, String str) {
        if (i < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to locate '");
            sb.append(str);
            sb.append("' in program");
            RecorderLog.LJFF("GlUtil", new RuntimeException(StringBuilderCache.release(sb)));
        }
    }

    public static void LJ(String str, float[] fArr) {
        StringBuilder sb = new StringBuilder("[");
        int i = 0;
        while (i < fArr.length) {
            sb.append(fArr[i]);
            i++;
            if (i == fArr.length) {
                sb.append("]");
            } else {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ(str, sb.toString());
        }
    }

    public static int LIZLLL(int i, String str) {
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#loadShader shaderType:");
            sb.append(i);
            sb.append(" source:");
            sb.append(str);
            RecorderLog.LIZ("GlUtil", StringBuilderCache.release(sb));
        }
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlUtil", "GLES20.glCreateShader(shaderType);");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("glCreateShader type=");
        sb2.append(i);
        LIZ(StringBuilderCache.release(sb2));
        GLES20.glShaderSource(iGlCreateShader, str);
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlUtil", "GLES20.glShaderSource(shader, source);");
        }
        GLES20.glCompileShader(iGlCreateShader);
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlUtil", "GLES20.glCompileShader(shader)");
        }
        int[] iArr = new int[1];
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlUtil", "int[] compiled = new int[1]");
        }
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlUtil", "GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, compiled, 0)");
        }
        if (iArr[0] == 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Could not compile shader ");
            sb3.append(i);
            sb3.append(Constants.COLON_SEPARATOR);
            RecorderLog.LIZIZ("GlUtil", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ");
            sb4.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
            RecorderLog.LIZIZ("GlUtil", StringBuilderCache.release(sb4));
            GLES20.glDeleteShader(iGlCreateShader);
            return 0;
        }
        return iGlCreateShader;
    }
}
