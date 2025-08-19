package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14PF, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PF {

    @SerializedName("close_count")
    public Integer LIZ;

    @SerializedName("click_count")
    public Integer LIZIZ;

    @SerializedName("show_count")
    public Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14PF)) {
            return false;
        }
        C14PF c14pf = (C14PF) obj;
        return Intrinsics.areEqual(this.LIZ, c14pf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14pf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14pf.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(closeCount=");
        sb.append(this.LIZ);
        sb.append(", clickCount=");
        sb.append(this.LIZIZ);
        sb.append(", showCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C14PF() {
        this(1, 1, 5);
    }

    public C14PF(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
