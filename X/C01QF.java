package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01QF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QF {

    @SerializedName("UserPossessionExpireTime")
    public Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01QF) && Intrinsics.areEqual(this.LIZ, ((C01QF) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserPossessionStruct(trailTime=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01QF() {
        this(null);
    }

    public C01QF(Integer num) {
        this.LIZ = num;
    }
}
