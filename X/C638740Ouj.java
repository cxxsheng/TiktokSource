package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ouj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638740Ouj {
    public final long LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public final Map<String, Float> LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ), this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C638740Ouj) {
            return CheckNpe.checkEqual(((C638740Ouj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerformanceData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C638740Ouj(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, Map<String, Float> extraDatas) {
        Intrinsics.checkNotNullParameter(extraDatas, "extraDatas");
        this.LIZ = j;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = f5;
        this.LJI = f6;
        this.LJII = f7;
        this.LJIIIIZZ = f8;
        this.LJIIIZ = f9;
        this.LJIIJ = extraDatas;
    }
}
