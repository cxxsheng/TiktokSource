package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0AXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268630AXy {

    @SerializedName("level")
    public final int LIZ;

    @SerializedName("interval")
    public final long LIZIZ;

    @SerializedName("scroll_size")
    public final int LIZJ;

    @SerializedName("fold_size")
    public final int LIZLLL;

    @SerializedName("ms_per_inch")
    public final int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C268630AXy) {
            return CheckNpe.checkEqual(((C268630AXy) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublicScreenSpeedConfigV2:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C268630AXy() {
        this(2, 1000L, 2, 1, 550);
    }

    public C268630AXy(int i, long j, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
