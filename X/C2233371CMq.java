package X;

import android.graphics.Matrix;
import android.graphics.Shader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233371CMq {
    public final int LIZ;
    public final Shader LIZIZ;
    public final Matrix LIZJ;
    public final int LIZLLL;
    public float[] LJ;

    public C2233371CMq(int i, Shader shader, int i2) {
        Matrix matrix = new Matrix();
        Intrinsics.checkNotNullParameter(shader, "shader");
        this.LIZ = i;
        this.LIZIZ = shader;
        this.LIZJ = matrix;
        this.LIZLLL = i2;
        this.LJ = null;
    }
}
