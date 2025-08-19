package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1H1M, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H1M implements C1H1Q {
    @Override // X.C1H1Q
    public final void LIZ() {
    }

    @Override // X.C1H1Q
    public String LIZIZ() {
        return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nuniform sampler2D uTextureSampler;\nuniform int uEdgeFadeEffectEnable;\nuniform vec4 uEdgeFadeEffectRegion;\nvoid main() {\n  gl_FragColor = texture2D(uTextureSampler, vTextureCoord);\n  gl_FragColor *= uAlpha;\n  if (uEdgeFadeEffectEnable>0) {\n     float leftEdge = uEdgeFadeEffectRegion[0];\n     float topEdge = uEdgeFadeEffectRegion[1];\n     float rightEdge = uEdgeFadeEffectRegion[2];\n     float bottomEdge = uEdgeFadeEffectRegion[3];\n     if(leftEdge > 0.0 && gl_FragCoord.x < leftEdge) {} \n     if(topEdge > 0.0 && gl_FragCoord.y > topEdge) {}\n     if(rightEdge > 0.0 && gl_FragCoord.x > rightEdge) {}\n     if(bottomEdge > 0.0 && gl_FragCoord.y < bottomEdge) {\n        float percent = 1.0 - (bottomEdge - gl_FragCoord.y)/bottomEdge;\n        gl_FragColor *= percent;\n     }\n   }\n}\n";
    }

    @Override // X.C1H1Q
    public void LIZLLL(int i) {
    }

    @Override // X.C1H1Q
    public void LJ(C1H1K c1h1k) {
    }

    @Override // X.C1H1Q
    public void destroy() {
    }

    @Override // X.C1H1Q
    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#extension GL_OES_EGL_image_external : require\n");
        sb.append(LIZIZ().replace("sampler2D", "samplerExternalOES"));
        return StringBuilderCache.release(sb);
    }
}
