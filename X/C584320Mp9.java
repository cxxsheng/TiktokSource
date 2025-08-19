package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584320Mp9 {

    @SerializedName("drop_opt")
    public final Integer LIZ;

    @SerializedName("cache_btm")
    public final Integer LIZIZ;

    @SerializedName("cache_global_props")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584320Mp9)) {
            return false;
        }
        C584320Mp9 c584320Mp9 = (C584320Mp9) obj;
        return Intrinsics.areEqual(this.LIZ, c584320Mp9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584320Mp9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c584320Mp9.LIZJ);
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
        sb.append("MallDropOptByReport(dropOpt=");
        sb.append(this.LIZ);
        sb.append(", cacheBtm=");
        sb.append(this.LIZIZ);
        sb.append(", cacheGlobalProps=");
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

    public C584320Mp9() {
        this(null, null, null);
    }

    public C584320Mp9(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
