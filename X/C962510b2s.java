package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962510b2s {

    @SerializedName("watch_type")
    public final int LIZ;

    @SerializedName("watch_time")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962510b2s) {
            return CheckNpe.checkEqual(((C962510b2s) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WatchTimeData:%s,%s", LIZ());
    }

    public C962510b2s() {
        this(0, 0L);
    }

    public C962510b2s(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
