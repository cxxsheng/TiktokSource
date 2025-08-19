package X;

/* renamed from: X.1H1P, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H1P implements C1H1Z {
    @Override // X.C1H1Z
    public String LIZ() {
        return "uniform mat4 uMatrix;\nattribute vec2 aPosition;\nvoid main() {\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n}\n";
    }

    @Override // X.C1H1Z
    public String LIZIZ() {
        return "precision mediump float;\nuniform vec4 uColor;\nvoid main() {\n  gl_FragColor = uColor;\n}\n";
    }

    @Override // X.C1H1Z
    public void LIZJ(int i, C1H1R[] c1h1rArr) {
    }
}
