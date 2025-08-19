package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OG2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OG2 {

    @SerializedName("shop_id")
    public final Long LIZ;

    @SerializedName("shop_name")
    public final String LIZIZ;

    @SerializedName("avatar_url")
    public final String LIZJ;

    @SerializedName("browsing_title")
    public final String LIZLLL;

    @SerializedName("jump_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OG2)) {
            return false;
        }
        C0OG2 c0og2 = (C0OG2) obj;
        return Intrinsics.areEqual(this.LIZ, c0og2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0og2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0og2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0og2.LIZLLL) && Intrinsics.areEqual(this.LJ, c0og2.LJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderShopInfo(shopID=");
        sb.append(this.LIZ);
        sb.append(", shopName=");
        sb.append(this.LIZIZ);
        sb.append(", avatarURL=");
        sb.append(this.LIZJ);
        sb.append(", browsingTitle=");
        sb.append(this.LIZLLL);
        sb.append(", jumpURL=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0OG2() {
        this(null, null, null, null, null);
    }

    public C0OG2(Long l, String str, String str2, String str3, String str4) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
