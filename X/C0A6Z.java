package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A6Z, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6Z {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("create_time")
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A6Z)) {
            return false;
        }
        C0A6Z c0a6z = (C0A6Z) obj;
        return Intrinsics.areEqual(this.LIZ, c0a6z.LIZ) && this.LIZIZ == c0a6z.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConsecutiveRelationInfo(type=");
        sb.append(this.LIZ);
        sb.append(", createTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C0A6Z() {
        this(null, 0L);
    }

    public C0A6Z(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
