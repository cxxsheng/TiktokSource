package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611130NrI {

    @SerializedName("discount_prefix")
    public final String LIZ;

    @SerializedName("discount_desc")
    public final String LIZIZ;

    @SerializedName("discount_suffix")
    public final String LIZJ;

    @SerializedName("discount_extra_desc")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C611130NrI)) {
            return false;
        }
        C611130NrI c611130NrI = (C611130NrI) obj;
        return Intrinsics.areEqual(this.LIZ, c611130NrI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c611130NrI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c611130NrI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c611130NrI.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowCouponCollectDiscountDesc(discountPrefix=");
        sb.append(this.LIZ);
        sb.append(", discountDesc=");
        sb.append(this.LIZIZ);
        sb.append(", discountSuffix=");
        sb.append(this.LIZJ);
        sb.append(", discountExtraDesc=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C611130NrI() {
        this(null, null, null, null);
    }

    public C611130NrI(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
