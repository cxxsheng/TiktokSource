package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15Lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20548115Lw {

    @SerializedName("pet_guide_show_count_in_day")
    public final int LIZ;

    @SerializedName("pet_guide_show_day")
    public final int LIZIZ;

    @SerializedName("pet_guide_close_count")
    public final int LIZJ;

    @SerializedName("pet_guide_exit_day")
    public final int LIZLLL;

    @SerializedName("widget_update_interval")
    public final int LJ;

    @SerializedName("enable_widget")
    public final boolean LJFF;

    @SerializedName("stay_conversation_time")
    public final long LJI;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20548115Lw) {
            return CheckNpe.checkEqual(((C20548115Lw) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMStreakPetWidgetConfig:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final long LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LJ;
    }

    public C20548115Lw() {
        this(1, 2, 3, 30, 5000, true, PageSessionHandleDelay.DEFAULT);
    }

    public C20548115Lw(int i, int i2, int i3, int i4, int i5, boolean z, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = z;
        this.LJI = j;
    }
}
