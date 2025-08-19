package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.125L, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C125L {

    @SerializedName("total_times")
    public final int LIZ;

    @SerializedName("current_day_times")
    public final int LIZIZ;

    @SerializedName("update_date")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C125L) {
            return CheckNpe.checkEqual(((C125L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnouncementConfigTimes:%s,%s,%s", LIZ());
    }

    public C125L() {
        this(0, 0, 0L);
    }

    public C125L(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
