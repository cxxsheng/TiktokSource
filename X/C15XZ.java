package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15XZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15XZ {

    @SerializedName("guide_style")
    public final int LIZ;

    @SerializedName("search_frequency")
    public final int LIZIZ;

    @SerializedName("search_time_out")
    public final int LIZJ;

    @SerializedName("limit_show_count_week")
    public final int LIZLLL;

    @SerializedName("limit_show_count_day")
    public final int LJ;

    @SerializedName("random_value")
    public final int LJFF;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15XZ) {
            return CheckNpe.checkEqual(((C15XZ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContinuedBroadcastGuideConfig:%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C15XZ() {
        this(0, 10, 10, 3, 1, 1);
    }

    public C15XZ(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
    }
}
