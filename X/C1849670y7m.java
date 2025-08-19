package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0y7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849670y7m {

    @SerializedName("ui_style")
    public final int LIZ;

    @SerializedName("each_group_show_count")
    public final int LIZIZ;

    @SerializedName("one_day_max_show_count")
    public final int LIZJ;

    @SerializedName("total_show_count_to_exit")
    public final int LIZLLL;

    @SerializedName("exit_days")
    public final int LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1849670y7m) {
            return CheckNpe.checkEqual(((C1849670y7m) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialNetworkCreateGroupInfo:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public C1849670y7m() {
        this(0, 2, 5, 30, 7);
    }

    public C1849670y7m(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
