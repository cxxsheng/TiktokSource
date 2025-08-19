package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0oL9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473560oL9 {

    @SerializedName("record_value")
    public long LIZ;

    @SerializedName("timestamp")
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1473560oL9) {
            return CheckNpe.checkEqual(((C1473560oL9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HighIntentionPrefRecordItem:%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C1473560oL9() {
        this(0L, 0L);
    }

    public final void LIZLLL(long j) {
        this.LIZ = j;
    }

    public final void LJ(long j) {
        this.LIZIZ = j;
    }

    public C1473560oL9(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
