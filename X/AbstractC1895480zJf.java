package X;

import android.opengl.GLES20;
import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.model.ModelParams;
import com.bytedance.android.live.core.gl.core.scene.SceneParams;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1895480zJf {
    public final String LIZ;
    public String[] LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public final float[] LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;

    public abstract void LIZJ();

    public abstract void LIZLLL(RendererParams rendererParams, ModelParams modelParams, SceneParams sceneParams);

    public abstract void LJ();

    public AbstractC1895480zJf() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.LIZ = name;
        this.LJIIJ = new float[16];
        this.LJIIL = -1;
    }

    public final void LIZ(RendererParams rendererParams) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        if (this.LJIIL == rendererParams.LIZJ) {
            return;
        }
        if (!this.LJIIJJI) {
            LIZJ();
            this.LJIIJJI = true;
        }
        String str = this.LIZJ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vertexShader");
            str = null;
        }
        this.LJFF = LIZIZ(35633, str);
        String str2 = this.LIZLLL;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentShader");
            str2 = null;
        }
        this.LJI = LIZIZ(35632, str2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram != 0) {
            GLES20.glAttachShader(iGlCreateProgram, this.LJFF);
            GLES20.glAttachShader(iGlCreateProgram, this.LJI);
            String[] strArr = this.LIZIZ;
            if (strArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("attributes");
                strArr = null;
            }
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                String[] strArr2 = this.LIZIZ;
                if (strArr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("attributes");
                    strArr2 = null;
                }
                GLES20.glBindAttribLocation(iGlCreateProgram, i, strArr2[i]);
            }
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error compiling program: ");
                sb.append(GLES20.glGetProgramInfoLog(iGlCreateProgram));
                String message = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(message, "message");
                GLES20.glDeleteProgram(iGlCreateProgram);
            } else {
                this.LJ = iGlCreateProgram;
                this.LJIIL = rendererParams.LIZJ;
                return;
            }
        }
        throw new RuntimeException("Error creating shader program.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0042, code lost:
    
        if (r4 != 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(int r6, java.lang.String r7) {
        /*
            r5 = this;
            int r4 = android.opengl.GLES20.glCreateShader(r6)
            if (r4 == 0) goto L41
            android.opengl.GLES20.glShaderSource(r4, r7)
            android.opengl.GLES20.glCompileShader(r4)
            r0 = 1
            int[] r2 = new int[r0]
            r1 = 35713(0x8b81, float:5.0045E-41)
            r0 = 0
            android.opengl.GLES20.glGetShaderiv(r4, r1, r2, r0)
            r0 = r2[r0]
            if (r0 != 0) goto L44
            java.lang.String r3 = android.opengl.GLES20.glGetShaderInfoLog(r4)
            android.opengl.GLES20.glDeleteShader(r4)
        L21:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Error creating shader "
            r1.append(r0)
            java.lang.String r0 = r5.LIZ
            r1.append(r0)
            java.lang.String r0 = ": "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L41:
            r3 = 0
            if (r4 == 0) goto L21
        L44:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1895480zJf.LIZIZ(int, java.lang.String):int");
    }
}
