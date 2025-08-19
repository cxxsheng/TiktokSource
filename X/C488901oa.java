package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C488901oa {

    @SerializedName("limit_start_time")
    public final Long LIZ;

    @SerializedName("limit_end_time")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C488901oa)) {
            return false;
        }
        C488901oa c488901oa = (C488901oa) obj;
        return Intrinsics.areEqual(this.LIZ, c488901oa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c488901oa.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FireBasicConfig(startTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C488901oa() {
        this(null, null);
    }

    public C488901oa(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
