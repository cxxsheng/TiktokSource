package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.033V, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C033V {

    @SerializedName("mall_bubble_frequency_24_hours")
    public final int LIZ;

    @SerializedName("mall_auto_refresh_time_offset")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C033V) {
            return CheckNpe.checkEqual(((C033V) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyMallBubbleSettingForTestConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public C033V() {
        this(1, 10800000);
    }

    public C033V(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
