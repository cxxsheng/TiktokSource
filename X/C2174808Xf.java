package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2174808Xf {

    @SerializedName("rate_img")
    public final UrlModel LIZ;

    @SerializedName("rate_content")
    public final String LIZIZ;

    @SerializedName("next_rate_content")
    public final String LIZJ;

    @SerializedName("schema_content")
    public final String LIZLLL;

    @SerializedName("schema_url")
    public final String LJ;

    @SerializedName("mob_params")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2174808Xf)) {
            return false;
        }
        C2174808Xf c2174808Xf = (C2174808Xf) obj;
        return Intrinsics.areEqual(this.LIZ, c2174808Xf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2174808Xf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2174808Xf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2174808Xf.LIZLLL) && Intrinsics.areEqual(this.LJ, c2174808Xf.LJ) && Intrinsics.areEqual(this.LJFF, c2174808Xf.LJFF);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUgcRateListEmptyModel(icon=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(", highlight=");
        sb.append(this.LIZJ);
        sb.append(", btnContent=");
        sb.append(this.LIZLLL);
        sb.append(", btnSchema=");
        sb.append(this.LJ);
        sb.append(", mobParams=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final UrlModel LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public C2174808Xf() {
        this(null, null, null, null, null, null);
    }

    public C2174808Xf(UrlModel urlModel, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = urlModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
    }
}
