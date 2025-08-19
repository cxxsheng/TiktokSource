package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01X1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01X1 {

    @SerializedName("biz_type")
    public final String LIZ;

    @SerializedName("task_id")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01X1)) {
            return false;
        }
        C01X1 c01x1 = (C01X1) obj;
        return Intrinsics.areEqual(this.LIZ, c01x1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01x1.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveShareTaskExt(bizType=");
        sb.append(this.LIZ);
        sb.append(", taskId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01X1() {
        this(null, null);
    }

    public C01X1(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
