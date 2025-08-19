package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.155M, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C155M {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("delay")
    public final Integer LIZIZ;

    @SerializedName("report_type")
    public final Integer LIZJ;

    @SerializedName("threshold")
    public final Integer LIZLLL;

    @SerializedName("compare_count")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C155M)) {
            return false;
        }
        C155M c155m = (C155M) obj;
        return Intrinsics.areEqual(this.LIZ, c155m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c155m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c155m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c155m.LIZLLL) && Intrinsics.areEqual(this.LJ, c155m.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryMonitorWhitelist(schema=");
        sb.append(this.LIZ);
        sb.append(", delay=");
        sb.append(this.LIZIZ);
        sb.append(", reportType=");
        sb.append(this.LIZJ);
        sb.append(", threshold=");
        sb.append(this.LIZLLL);
        sb.append(", compareCount=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public C155M() {
        this(null, null, null, null, null);
    }

    public C155M(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
    }
}
