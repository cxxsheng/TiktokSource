package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0TYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752880TYl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("mode")
    public final int LIZIZ;

    @SerializedName("low_threshold")
    public final int LIZJ;

    @SerializedName("high_threshold")
    public final int LIZLLL;

    @SerializedName("force_size")
    public final int LJ;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C752880TYl) {
            return CheckNpe.checkEqual(((C752880TYl) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLVParallelCompileUploadConfig$CompileLevelConfig:%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C752880TYl() {
        this(false, 0, 524288, 3145728, 524288);
    }

    public C752880TYl(boolean z, int i, int i2, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
