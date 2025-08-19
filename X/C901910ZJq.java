package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901910ZJq {

    @SerializedName("doc_id")
    public Long LIZ;

    @SerializedName("show_format")
    public String LIZIZ;

    @SerializedName("position")
    public String LIZJ;

    @SerializedName("index")
    public Integer LIZLLL;

    @SerializedName("button_type")
    public String LJ;

    @SerializedName("doc_type")
    public Integer LJFF;

    @SerializedName("ts")
    public Long LJI;

    @SerializedName("product_id")
    public String LJII;

    @SerializedName("cover_image_url")
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C901910ZJq)) {
            return false;
        }
        C901910ZJq c901910ZJq = (C901910ZJq) obj;
        return Intrinsics.areEqual(this.LIZ, c901910ZJq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c901910ZJq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c901910ZJq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c901910ZJq.LIZLLL) && Intrinsics.areEqual(this.LJ, c901910ZJq.LJ) && Intrinsics.areEqual(this.LJFF, c901910ZJq.LJFF) && Intrinsics.areEqual(this.LJI, c901910ZJq.LJI) && Intrinsics.areEqual(this.LJII, c901910ZJq.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c901910ZJq.LJIIIIZZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickItemInfo(docId=");
        sb.append(this.LIZ);
        sb.append(", showFormat=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(", index=");
        sb.append(this.LIZLLL);
        sb.append(", buttonType=");
        sb.append(this.LJ);
        sb.append(", docType=");
        sb.append(this.LJFF);
        sb.append(", ts=");
        sb.append(this.LJI);
        sb.append(", productId=");
        sb.append(this.LJII);
        sb.append(", coverImageUrl=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C901910ZJq() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void LIZ(String str) {
        this.LJ = str;
    }

    public final void LIZIZ(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LIZJ(Long l) {
        this.LIZ = l;
    }

    public final void LIZLLL(Integer num) {
        this.LJFF = num;
    }

    public final void LJ(Integer num) {
        this.LIZLLL = num;
    }

    public final void LJFF(String str) {
        this.LIZJ = str;
    }

    public final void LJI(String str) {
        this.LJII = str;
    }

    public final void LJII(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIIIZZ(Long l) {
        this.LJI = l;
    }

    public C901910ZJq(Long l, String str, String str2, Integer num, String str3, Integer num2, Long l2, String str4, String str5) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num;
        this.LJ = str3;
        this.LJFF = num2;
        this.LJI = l2;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
    }
}
