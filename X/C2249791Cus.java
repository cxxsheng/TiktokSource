package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249791Cus {

    @SerializedName("version")
    public final Integer LIZ;

    @SerializedName("flags")
    public final Integer LIZIZ;

    @SerializedName("status")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2249791Cus)) {
            return false;
        }
        C2249791Cus c2249791Cus = (C2249791Cus) obj;
        return Intrinsics.areEqual(this.LIZ, c2249791Cus.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2249791Cus.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2249791Cus.LIZJ);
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
        sb.append("UrlCardBrief(version=");
        sb.append(this.LIZ);
        sb.append(", flags=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C2249791Cus() {
        this(0, 0, 0);
    }

    public final boolean LIZLLL() {
        Integer num = this.LIZIZ;
        if (num == null || (num.intValue() & 4) != 4) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        Integer num = this.LIZIZ;
        if (num == null || (num.intValue() & 1) != 1) {
            return false;
        }
        return true;
    }

    public final boolean LJFF() {
        Integer num = this.LIZIZ;
        if (num == null || (num.intValue() & 2) != 2) {
            return false;
        }
        return true;
    }

    public C2249791Cus(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
