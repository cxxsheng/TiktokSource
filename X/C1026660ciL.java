package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026660ciL {

    @SerializedName("force_insert")
    public final Boolean LIZ;

    @SerializedName("same_good_str")
    public final String LIZIZ;

    @SerializedName("similar_recommend")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026660ciL)) {
            return false;
        }
        C1026660ciL c1026660ciL = (C1026660ciL) obj;
        return Intrinsics.areEqual(this.LIZ, c1026660ciL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026660ciL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026660ciL.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterMallStyle(forceInsert=");
        sb.append(this.LIZ);
        sb.append(", sameGoodsStr=");
        sb.append(this.LIZIZ);
        sb.append(", similarRecommend=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public C1026660ciL() {
        this(Boolean.FALSE, null, Boolean.FALSE);
    }

    public C1026660ciL(Boolean bool, String str, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = bool2;
    }
}
