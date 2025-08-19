package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999100bzt {

    @SerializedName("banner_guide_show_days")
    public final int LIZ;

    @SerializedName("second_bubble_show_times")
    public final int LIZIZ;

    @SerializedName("second_bubble_show_time_gap")
    public final int LIZJ;

    @SerializedName("groupon_tab_dot_show_times")
    public final int LIZLLL;

    @SerializedName("groupon_tab_dot_show_time_gap")
    public final int LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C999100bzt) {
            return CheckNpe.checkEqual(((C999100bzt) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GrouponTabMovingRemindEntity:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C999100bzt() {
        this(90, 3, 15, 3, 15);
    }

    public C999100bzt(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
