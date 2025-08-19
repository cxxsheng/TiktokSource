package X;

import android.graphics.Shader;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F4T, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0F4T extends C0F22 {
    public Shader LIZIZ;
    public long LIZJ;

    public abstract Shader LIZIZ(long j);

    public C0F4T() {
        int i = C387000Ezf.LIZLLL;
        this.LIZJ = C387000Ezf.LIZJ;
    }

    @Override // X.C0F22
    public final void LIZ(float f, long j, C0FJN c0fjn) {
        Shader shaderLIZIZ = this.LIZIZ;
        if (shaderLIZIZ == null || !C387000Ezf.LIZ(this.LIZJ, j)) {
            if (C387000Ezf.LJ(j)) {
                shaderLIZIZ = null;
                this.LIZIZ = null;
                this.LIZJ = C387000Ezf.LIZJ;
            } else {
                shaderLIZIZ = LIZIZ(j);
                this.LIZIZ = shaderLIZIZ;
                this.LIZJ = j;
            }
        }
        long jLIZ = c0fjn.LIZ();
        long j2 = C0FBA.LIZIZ;
        if (!ULong.m2047equalsimpl0(jLIZ, j2)) {
            c0fjn.LJII(j2);
        }
        if (!Intrinsics.areEqual(c0fjn.LIZJ, shaderLIZIZ)) {
            c0fjn.LJIIIZ(shaderLIZIZ);
        }
        if (c0fjn.getAlpha() != f) {
            c0fjn.setAlpha(f);
        }
    }
}
