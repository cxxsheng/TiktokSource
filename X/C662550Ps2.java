package X;

import android.opengl.GLES20;

/* renamed from: X.0Ps2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662550Ps2 extends C1H1M {
    public float LIZ = 0.0f;
    public float LIZIZ = 1.0f;

    @Override // X.C1H1M, X.C1H1Q
    public final String LIZIZ() {
        return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nuniform sampler2D uTextureSampler;\n  uniform highp float left;\n  uniform highp float top;\n  uniform highp float right;\n  uniform highp float bottom;\nvoid main() {\nif( vTextureCoord.x > left &&  vTextureCoord.x < right &&  vTextureCoord.y > top &&  vTextureCoord.y < bottom) { gl_FragColor = texture2D(uTextureSampler, vTextureCoord);\n} else { gl_FragColor = vec4(0, 0, 0, 0);\n}}\n";
    }

    @Override // X.C1H1M, X.C1H1Q
    public final void LJ(C1H1K c1h1k) {
        float fLIZJ = c1h1k.LIZJ() / c1h1k.LJ;
        this.LIZIZ *= fLIZJ;
        this.LIZ *= fLIZJ;
    }

    @Override // X.C1H1M, X.C1H1Q
    public final void LIZLLL(int i) {
        GLES20.glUniform1f(GLES20.glGetUniformLocation(i, "left"), this.LIZ);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(i, "top"), 0.0f);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(i, "right"), this.LIZIZ);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(i, "bottom"), 1.0f);
    }
}
