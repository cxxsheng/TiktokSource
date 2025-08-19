package X;

import android.opengl.GLES20;

/* renamed from: X.0Ps1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662540Ps1 extends C1H1M {
    public float LIZ = 1.0f;

    @Override // X.C1H1M, X.C1H1Q
    public final String LIZIZ() {
        return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nuniform sampler2D uTextureSampler;\nuniform highp float uTextureAlpha;\nvoid main() {\n gl_FragColor = texture2D(uTextureSampler, vTextureCoord);\nif( uTextureAlpha< 1.0) {\n     gl_FragColor.a *= uTextureAlpha;\n}\n}\n";
    }

    @Override // X.C1H1M, X.C1H1Q
    public final void LJ(C1H1K c1h1k) {
    }

    @Override // X.C1H1M, X.C1H1Q
    public final void LIZLLL(int i) {
        GLES20.glUniform1f(GLES20.glGetUniformLocation(i, "uTextureAlpha"), this.LIZ);
    }
}
