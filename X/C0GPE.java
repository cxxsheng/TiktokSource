package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GPE {

    @SerializedName("limit_exceeded_counts")
    public Long LIZ;

    @SerializedName("total_count")
    public Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GPE)) {
            return false;
        }
        C0GPE c0gpe = (C0GPE) obj;
        return Intrinsics.areEqual(this.LIZ, c0gpe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gpe.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIRecordListLimitModel(limitExceededCounts=");
        sb.append(this.LIZ);
        sb.append(", totalCounts=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public C0GPE() {
        this(null, null);
    }

    public final void LIZJ(Long l) {
        this.LIZ = l;
    }

    public final void LIZLLL(Long l) {
        this.LIZIZ = l;
    }

    public C0GPE(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
