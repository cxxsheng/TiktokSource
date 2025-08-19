package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320000CZn {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("support_night_mode")
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320000CZn)) {
            return false;
        }
        C320000CZn c320000CZn = (C320000CZn) obj;
        return Intrinsics.areEqual(this.LIZ, c320000CZn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320000CZn.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", supportNight=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C320000CZn() {
        this(0, 0);
    }

    public C320000CZn(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
