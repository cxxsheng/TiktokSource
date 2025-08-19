package X;

import android.opengl.GLES20;

/* renamed from: X.1H1S, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H1S extends C1H1P {
    @Override // X.C1H1P, X.C1H1Z
    public final String LIZ() {
        return "uniform mat4 uMatrix;\nattribute vec2 aPosition;\nvarying vec2 vDrawRegionCoord;\nvoid main() {\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n  vDrawRegionCoord = pos.xy;\n}\n";
    }

    @Override // X.C1H1P, X.C1H1Z
    public final String LIZIZ() {
        return "precision mediump float;\nvarying vec2 vDrawRegionCoord;\nuniform vec4 uColor;\nuniform float lineWidth;\nvoid main() {\n  float dx = vDrawRegionCoord.x - 0.5;\n  float dy = vDrawRegionCoord.y - 0.5;\n  float powVal = dx*dx + dy*dy; \n  float subRadius = 0.5 - lineWidth; \n  if(powVal >= subRadius * subRadius && powVal <= 0.5 * 0.5) {\n    gl_FragColor = uColor;\n  } else {\n    gl_FragColor = vec4(0, 0, 0, 0);\n  }\n \n}\n";
    }

    @Override // X.C1H1P, X.C1H1Z
    public final void LIZJ(int i, C1H1R[] c1h1rArr) {
        GLES20.glUniform1f(GLES20.glGetUniformLocation(i, "lineWidth"), 0.0f);
    }
}
