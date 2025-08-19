package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ykv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873940ykv {
    public final String LIZ;
    public final double LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final double LJI;
    public final String LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Double.valueOf(this.LJI), this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1873940ykv) {
            return CheckNpe.checkEqual(((C1873940ykv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnimationInfo:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1873940ykv(String animationName, double d, String str, String str2, String str3, String str4, double d2, String str5) {
        Intrinsics.checkNotNullParameter(animationName, "animationName");
        this.LIZ = animationName;
        this.LIZIZ = d;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = d2;
        this.LJII = str5;
    }
}
