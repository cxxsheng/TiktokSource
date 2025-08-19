package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960710azy {

    @SerializedName("simple_addr")
    public final String LIZ;

    @SerializedName("addr_with_extra_info")
    public final String LIZIZ;

    @SerializedName("address")
    public final String LIZJ;

    @SerializedName("city")
    public final String LIZLLL;

    @SerializedName("city_code")
    public final String LJ;

    @SerializedName("province")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960710azy)) {
            return false;
        }
        C960710azy c960710azy = (C960710azy) obj;
        return Intrinsics.areEqual(this.LIZ, c960710azy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c960710azy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c960710azy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c960710azy.LIZLLL) && Intrinsics.areEqual(this.LJ, c960710azy.LJ) && Intrinsics.areEqual(this.LJFF, c960710azy.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAddress(simpleAddr=");
        sb.append(this.LIZ);
        sb.append(", addrWithExtraInfo=");
        sb.append(this.LIZIZ);
        sb.append(", address=");
        sb.append(this.LIZJ);
        sb.append(", city=");
        sb.append(this.LIZLLL);
        sb.append(", cityCode=");
        sb.append(this.LJ);
        sb.append(", province=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C960710azy() {
        this(null, null, null, null, null, null);
    }

    public C960710azy(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
