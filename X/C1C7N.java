package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1C7N, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C7N {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1C7N) {
            return CheckNpe.checkEqual(((C1C7N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendGameView$fourRecommendGameViewSize:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1C7N(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
        this.LJI = f7;
    }
}
