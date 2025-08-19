package X;

import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1783800wPX {
    public int LIZ;

    public C1783800wPX(String str, int i) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("before glCreateShader, glError: ");
            sb.append(iGlGetError);
            C1765120vvP.LIZJ("TEProgramObject", StringBuilderCache.release(sb));
        }
        int iGlCreateShader = GLES20.glCreateShader(i);
        int iGlGetError2 = GLES20.glGetError();
        if (iGlGetError2 != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("after glCreateShader, glError: ");
            sb2.append(iGlGetError2);
            C1765120vvP.LIZJ("TEProgramObject", StringBuilderCache.release(sb2));
        }
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int iGlGetError3 = GLES20.glGetError();
            if (iGlGetError3 != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("after glCompileShader, glError: ");
                sb3.append(iGlGetError3);
                C1765120vvP.LIZJ("TEProgramObject", StringBuilderCache.release(sb3));
            }
            int[] iArr = {0};
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] != 1) {
                C1765120vvP.LIZJ("TEProgramObject", GLES20.glGetShaderInfoLog(iGlCreateShader));
                GLES20.glDeleteShader(iGlCreateShader);
                iGlCreateShader = 0;
            }
        }
        this.LIZ = iGlCreateShader;
        if (iGlCreateShader == 0) {
            C1765120vvP.LIZJ("TEProgramObject", "glCreateShader Failed!...");
        }
    }
}
