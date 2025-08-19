package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962520b2t {

    @SerializedName("period")
    public final int LIZ;

    @SerializedName("frequency_duration")
    public final int LIZIZ;

    @SerializedName("watch_time")
    public final int LIZJ;

    @SerializedName("frequency_24_hours")
    public final int LIZLLL;

    @SerializedName("content_bubble_frequency_24_hours")
    public final int LJ;

    @SerializedName("life_service_bubble_frequency_24_hours")
    public final int LJFF;

    @SerializedName("search_bubble_frequency_24_hours")
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962520b2t) {
            return CheckNpe.checkEqual(((C962520b2t) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyBubbleSettingConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public C962520b2t() {
        this(7, 3, 8000, 1, 1, 1, 1);
    }

    public C962520b2t(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
    }
}
