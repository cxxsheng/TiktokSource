package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777100UTp {

    @SerializedName("enable")
    public Boolean LIZ;

    @SerializedName("min_gap")
    public Long LIZIZ;

    @SerializedName("max_gap")
    public Long LIZJ;

    @SerializedName("expose_id")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777100UTp)) {
            return false;
        }
        C777100UTp c777100UTp = (C777100UTp) obj;
        return Intrinsics.areEqual(this.LIZ, c777100UTp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777100UTp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777100UTp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c777100UTp.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdaptiveDowngradeConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", minGap=");
        sb.append(this.LIZIZ);
        sb.append(", maxGap=");
        sb.append(this.LIZJ);
        sb.append(", exposeId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public final Long LIZLLL() {
        return this.LIZIZ;
    }

    public C777100UTp() {
        this(Boolean.FALSE, 1L, 16L, "");
    }

    public C777100UTp(Boolean bool, Long l, Long l2, String str) {
        this.LIZ = bool;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = str;
    }
}
