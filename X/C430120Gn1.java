package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430120Gn1 {

    @SerializedName("star_permission")
    public Integer LIZ;

    @SerializedName("ecom_permission")
    public Integer LIZIZ;

    @SerializedName("life_permission")
    public Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C430120Gn1)) {
            return false;
        }
        C430120Gn1 c430120Gn1 = (C430120Gn1) obj;
        return Intrinsics.areEqual(this.LIZ, c430120Gn1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c430120Gn1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c430120Gn1.LIZJ);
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
        sb.append("ExtraModel(starPermission=");
        sb.append(this.LIZ);
        sb.append(", ecomPermission=");
        sb.append(this.LIZIZ);
        sb.append(", lifePermission=");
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

    public C430120Gn1() {
        this(0, 0, 0);
    }

    public C430120Gn1(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
