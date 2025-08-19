package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14dU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20351714dU {

    @SerializedName("recommend_to_friend")
    public final long LIZ;

    @SerializedName("dislike_label")
    public final long LIZIZ;

    @SerializedName("watchLaterInfo")
    public final long LIZJ;

    @SerializedName("relation_privacy")
    public final long LIZLLL;

    @SerializedName("recommend_follow_reason")
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20351714dU) {
            return CheckNpe.checkEqual(((C20351714dU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InsertPriorityDict:%s,%s,%s,%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public C20351714dU() {
        this(0L, 0L, 0L, 0L, 100000L);
    }

    public C20351714dU(long j, long j2, long j3, long j4, long j5) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
    }
}
