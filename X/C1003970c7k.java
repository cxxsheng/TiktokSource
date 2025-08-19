package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;

/* renamed from: X.0c7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003970c7k {

    @SerializedName("card_everyday_show_times")
    public final int LIZ;

    @SerializedName("card_uninterested_record_days")
    public final int LIZIZ;

    @SerializedName("card_skip_times")
    public final int LIZJ;

    @SerializedName("card_stay_time")
    public final int LIZLLL;

    @SerializedName("card_dislike_times")
    public final int LJ;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1003970c7k) {
            return CheckNpe.checkEqual(((C1003970c7k) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyFeedPoiDetailCardSettingConfig:%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C1003970c7k() {
        this(3, 7, 3, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1);
    }

    public C1003970c7k(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
