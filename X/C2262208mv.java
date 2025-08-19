package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2262208mv {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("price")
    public String LIZIZ;

    @SerializedName("icon_url")
    public String LIZJ;

    @SerializedName("schema")
    public String LIZLLL;

    @SerializedName("product_id")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2262208mv)) {
            return false;
        }
        C2262208mv c2262208mv = (C2262208mv) obj;
        return Intrinsics.areEqual(this.LIZ, c2262208mv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2262208mv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2262208mv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2262208mv.LIZLLL) && Intrinsics.areEqual(this.LJ, c2262208mv.LJ);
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
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductInfo(title=");
        sb.append(this.LIZ);
        sb.append(", price=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", productId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public C2262208mv() {
        this("", "", "", "", "");
    }

    public C2262208mv(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
