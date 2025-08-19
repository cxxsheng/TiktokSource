package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0c7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003950c7i {

    @SerializedName("video_play_insert_progress")
    public final int LIZ;

    @SerializedName("card_everyday_show_times")
    public final int LIZIZ;

    @SerializedName("card_cold_start_show_times")
    public final int LIZJ;

    @SerializedName("card_quit_times")
    public final int LIZLLL;

    @SerializedName("card_not_click_record_days")
    public final int LJ;

    @SerializedName("bar_everyday_show_times")
    public final int LJFF;

    @SerializedName("bar_cold_start_show_time")
    public final int LJI;

    @SerializedName("bar_not_click_record_days")
    public final int LJII;

    public final Object[] LJII() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1003950c7i) {
            return CheckNpe.checkEqual(((C1003950c7i) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyFeedLifeCardSettingConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public C1003950c7i() {
        this(80, 2, 1, 3, 3, 99, 99, 3);
    }

    public C1003950c7i(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
    }
}
