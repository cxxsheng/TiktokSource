package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555340LjV {

    @SerializedName("topbar_sum_count_24hour")
    public final int LIZ;

    @SerializedName("topbar_show_count")
    public final int LIZIZ;

    @SerializedName("topbar_exit_day")
    public final int LIZJ;

    @SerializedName("dialog_sum_count_24hour")
    public final int LIZLLL;

    @SerializedName("dialog_close_count")
    public final int LJ;

    @SerializedName("dialog_exit_day")
    public final int LJFF;

    @SerializedName("enable_change_init_layout")
    public final boolean LJI;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C555340LjV) {
            return CheckNpe.checkEqual(((C555340LjV) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMFireWidgetGuideConfig:%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public C555340LjV() {
        this(2, 3, 30, 2, 3, 30, true);
    }

    public C555340LjV(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = z;
    }
}
