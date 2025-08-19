package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0APb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266320APb {

    @SerializedName("display")
    public final boolean LIZ;

    @SerializedName("duration_time")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C266320APb) {
            return CheckNpe.checkEqual(((C266320APb) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayApi$GuideInfo:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C266320APb() {
        this(false, 0L);
    }

    public C266320APb(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
