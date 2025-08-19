package X;

import com.ss.android.ugc.aweme.feed.util.ErrorType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20223313xs {
    public int LIZ;
    public int LIZIZ;
    public ErrorType LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public final long LJIIIIZZ;

    public C20223313xs() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI, this.LJII, Long.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20223313xs) {
            return CheckNpe.checkEqual(((C20223313xs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowQualityData:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final void LIZIZ(ErrorType errorType) {
        Intrinsics.checkNotNullParameter(errorType, "<set-?>");
        this.LIZJ = errorType;
    }

    public C20223313xs(int i) {
        ErrorType errorType = ErrorType.SUCCESS;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = errorType;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = jCurrentTimeMillis;
    }
}
