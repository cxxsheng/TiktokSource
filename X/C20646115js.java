package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20646115js {

    @SerializedName("tab_text")
    public final String LIZ;

    @SerializedName("tab_id")
    public final String LIZIZ;

    @SerializedName("tab_type")
    public final Integer LIZJ;

    @SerializedName("tab_num")
    public final int LIZLLL;

    @SerializedName("content_item")
    public final AnonymousClass1645 LJ;

    @SerializedName("text_gradient")
    public final String LJFF;

    @SerializedName("bg_gradient")
    public final String LJI;
    public String LJII;
    public int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20646115js)) {
            return false;
        }
        C20646115js c20646115js = (C20646115js) obj;
        return Intrinsics.areEqual(this.LIZ, c20646115js.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20646115js.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20646115js.LIZJ) && this.LIZLLL == c20646115js.LIZLLL && Intrinsics.areEqual(this.LJ, c20646115js.LJ) && Intrinsics.areEqual(this.LJFF, c20646115js.LJFF) && Intrinsics.areEqual(this.LJI, c20646115js.LJI) && Intrinsics.areEqual(this.LJII, c20646115js.LJII) && this.LJIIIIZZ == c20646115js.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL) * 31;
        AnonymousClass1645 anonymousClass1645 = this.LJ;
        int iHashCode4 = (iHashCode3 + (anonymousClass1645 == null ? 0 : anonymousClass1645.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        return ((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagItem(tabText=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(", tabType=");
        sb.append(this.LIZJ);
        sb.append(", tabNum=");
        sb.append(this.LIZLLL);
        sb.append(", contentItem=");
        sb.append(this.LJ);
        sb.append(", textGradient=");
        sb.append(this.LJFF);
        sb.append(", bgGradient=");
        sb.append(this.LJI);
        sb.append(", renderText=");
        sb.append(this.LJII);
        sb.append(", tabInnerIndex=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final AnonymousClass1645 LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public C20646115js(String str, String str2, Integer num, int i, AnonymousClass1645 anonymousClass1645, String str3, String str4, String str5, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = i;
        this.LJ = anonymousClass1645;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = i2;
    }
}
