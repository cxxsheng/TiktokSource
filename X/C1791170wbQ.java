package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791170wbQ {

    @SerializedName("limit_day")
    public final Integer LIZ;

    @SerializedName("limit_time")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1791170wbQ)) {
            return false;
        }
        C1791170wbQ c1791170wbQ = (C1791170wbQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1791170wbQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1791170wbQ.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRelatePkgInfoLimitConfig(limitDay=");
        sb.append(this.LIZ);
        sb.append(", limitTime=");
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

    public C1791170wbQ() {
        this(null, null);
    }

    public C1791170wbQ(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
