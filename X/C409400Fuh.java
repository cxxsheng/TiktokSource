package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fuh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409400Fuh {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("name")
    public String LIZIZ;

    @SerializedName("image_url")
    public UrlModel LIZJ;

    @SerializedName("currency_symbol")
    public String LIZLLL;

    @SerializedName("price")
    public String LJ;

    @SerializedName("origin_price")
    public String LJFF;

    @SerializedName("discount_info")
    public String LJI;

    @SerializedName("same_city")
    public int LJII;

    @SerializedName("schema")
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409400Fuh)) {
            return false;
        }
        C409400Fuh c409400Fuh = (C409400Fuh) obj;
        return Intrinsics.areEqual(this.LIZ, c409400Fuh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409400Fuh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409400Fuh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c409400Fuh.LIZLLL) && Intrinsics.areEqual(this.LJ, c409400Fuh.LJ) && Intrinsics.areEqual(this.LJFF, c409400Fuh.LJFF) && Intrinsics.areEqual(this.LJI, c409400Fuh.LJI) && this.LJII == c409400Fuh.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c409400Fuh.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJII) * 31;
        String str7 = this.LJIIIIZZ;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeProductInfo(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", imageUrl=");
        sb.append(this.LIZJ);
        sb.append(", currencySymbol=");
        sb.append(this.LIZLLL);
        sb.append(", price=");
        sb.append(this.LJ);
        sb.append(", originalPrice=");
        sb.append(this.LJFF);
        sb.append(", discountInfo=");
        sb.append(this.LJI);
        sb.append(", sameCity=");
        sb.append(this.LJII);
        sb.append(", schema=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJII;
    }

    public C409400Fuh() {
        this(null, null, null, null, null, null, null, 0, "");
    }

    public C409400Fuh(String str, String str2, UrlModel urlModel, String str3, String str4, String str5, String str6, int i, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = urlModel;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = i;
        this.LJIIIIZZ = str7;
    }
}
