package X;

import android.opengl.GLES20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wQG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784250wQG {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i, String shaderCode) {
        Intrinsics.checkNotNullParameter(shaderCode, "shaderCode");
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, shaderCode);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            GLES20.glDeleteShader(iGlCreateShader);
            return 0;
        }
        return iGlCreateShader;
    }
}
