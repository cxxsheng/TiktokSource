package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LRU, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRU {

    @SerializedName("is_using")
    public final boolean LIZ;

    @SerializedName("max_display_count")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LRU) {
            return CheckNpe.checkEqual(((C0LRU) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NaturalDayCountFcConfig:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C0LRU() {
        this(false, 3L);
    }

    public C0LRU(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
