package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2074307xi {

    @SerializedName("follow_feed_widget_consume_count")
    public int LIZ;

    @SerializedName("follow_feed_widget_max_guide_times")
    public int LIZIZ;

    @SerializedName("following_list_widget_max_guide_times")
    public int LIZJ;

    @SerializedName("follow_feed_widget_guide_disappear_time")
    public int LIZLLL;

    @SerializedName("following_list_widget_guide_disappear_time")
    public int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2074307xi) {
            return CheckNpe.checkEqual(((C2074307xi) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowWidgetSettingsConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public C2074307xi() {
        this(3, 2, 2, 10, 10);
    }

    public C2074307xi(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
