package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C388901Wi {

    @SerializedName("strategy")
    public final Integer LIZ;

    @SerializedName("value")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C388901Wi)) {
            return false;
        }
        C388901Wi c388901Wi = (C388901Wi) obj;
        return Intrinsics.areEqual(this.LIZ, c388901Wi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c388901Wi.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemePermissionProtectionStrategy(plan=");
        sb.append(this.LIZ);
        sb.append(", newPermission=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C388901Wi() {
        this(0, null);
    }

    public C388901Wi(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
