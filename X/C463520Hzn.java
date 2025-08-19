package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463520Hzn {
    public final transient boolean LIZ;

    @SerializedName("data")
    public final List<C463540Hzp> LIZIZ;
    public final transient String LIZJ;
    public transient String LIZLLL;
    public final transient int LJ;
    public final transient int LJFF;

    @SerializedName("delete_all_result")
    public final int LJI;
    public final transient boolean LJII;

    @SerializedName("donation_time")
    public final long LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C463520Hzn) {
            return CheckNpe.checkEqual(((C463520Hzn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BatchDonationResult:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C463520Hzn(boolean z, List<C463540Hzp> resultList, String errorMsg, String extra, int i, int i2, int i3, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = z;
        this.LIZIZ = resultList;
        this.LIZJ = errorMsg;
        this.LIZLLL = extra;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = z2;
        this.LJIIIIZZ = j;
    }
}
