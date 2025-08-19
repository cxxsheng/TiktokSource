package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tm2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682430tm2 {

    @SerializedName("position_index_appear_in_unread_video")
    public final int LIZ;

    @SerializedName("position_index_appear_in_history_video")
    public final int LIZIZ;

    @SerializedName("maximum_times_show_recommend_card")
    public final int LIZJ;

    @SerializedName("maximum_times_insert_non_video")
    public final int LIZLLL;

    @SerializedName("maximum_number_show_non_video")
    public final int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1682430tm2) {
            return CheckNpe.checkEqual(((C1682430tm2) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FamiliarFeedRecommendCardSettingsData:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public C1682430tm2() {
        this(5, 3, 2, 3, 1);
    }

    public C1682430tm2(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
