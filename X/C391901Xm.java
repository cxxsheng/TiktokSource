package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C391901Xm {

    @SerializedName("num_of_day_show_one_bubble")
    public final int LIZ;

    @SerializedName("num_of_bubble_can_show")
    public final int LIZIZ;

    @SerializedName("num_of_unfinished_play_need_show_bubble")
    public final int LIZJ;

    @SerializedName("num_can_label_show_one_day")
    public final int LIZLLL;

    @SerializedName("num_of_label_show_interval")
    public final int LJ;

    @SerializedName("num_to_under_clock")
    public final int LJFF;

    @SerializedName("num_of_label_show_interval_under_clock")
    public final int LJI;

    @SerializedName("is_label_frequency_effective")
    public final boolean LJII;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C391901Xm) {
            return CheckNpe.checkEqual(((C391901Xm) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyLabelJumpSettingConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C391901Xm() {
        this(7, 3, 15, 6, 15, 20, 30, true);
    }

    public C391901Xm(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = z;
    }
}
