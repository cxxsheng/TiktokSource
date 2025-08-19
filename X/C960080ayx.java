package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960080ayx {

    @SerializedName("prefetch_type")
    public int LIZ;

    @SerializedName("client_ai_delay_time")
    public long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960080ayx) {
            return CheckNpe.checkEqual(((C960080ayx) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("YellowBarPrefetchConfig:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C960080ayx() {
        this(1, 0L);
    }

    public C960080ayx(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
