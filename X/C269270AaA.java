package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269270AaA {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("original_price")
    public final Float LIZIZ;

    @SerializedName("current_price")
    public final Float LIZJ;

    @SerializedName("pic_url")
    public final String LIZLLL;

    @SerializedName("background_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269270AaA)) {
            return false;
        }
        C269270AaA c269270AaA = (C269270AaA) obj;
        return Intrinsics.areEqual(this.LIZ, c269270AaA.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c269270AaA.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c269270AaA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c269270AaA.LIZLLL) && Intrinsics.areEqual(this.LJ, c269270AaA.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductInfo(name=");
        sb.append(this.LIZ);
        sb.append(", originalPrice=");
        sb.append(this.LIZIZ);
        sb.append(", currentPrice=");
        sb.append(this.LIZJ);
        sb.append(", picUrl=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C269270AaA() {
        this(null, null, null, null, null);
    }

    public C269270AaA(String str, Float f, Float f2, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
