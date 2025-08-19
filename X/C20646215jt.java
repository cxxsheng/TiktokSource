package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20646215jt {

    @SerializedName("tab_text")
    public final String LIZ;

    @SerializedName("tab_id")
    public final String LIZIZ;

    @SerializedName("tab_type")
    public final Integer LIZJ;

    @SerializedName("tab_num")
    public final int LIZLLL;

    @SerializedName("content_item")
    public final AnonymousClass1644 LJ;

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
        if (!(obj instanceof C20646215jt)) {
            return false;
        }
        C20646215jt c20646215jt = (C20646215jt) obj;
        return Intrinsics.areEqual(this.LIZ, c20646215jt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20646215jt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20646215jt.LIZJ) && this.LIZLLL == c20646215jt.LIZLLL && Intrinsics.areEqual(this.LJ, c20646215jt.LJ) && Intrinsics.areEqual(this.LJFF, c20646215jt.LJFF) && Intrinsics.areEqual(this.LJI, c20646215jt.LJI) && Intrinsics.areEqual(this.LJII, c20646215jt.LJII) && this.LJIIIIZZ == c20646215jt.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL) * 31;
        AnonymousClass1644 anonymousClass1644 = this.LJ;
        int iHashCode4 = (iHashCode3 + (anonymousClass1644 == null ? 0 : anonymousClass1644.hashCode())) * 31;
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

    public final AnonymousClass1644 LIZIZ() {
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

    public C20646215jt(String str, String str2, Integer num, int i, AnonymousClass1644 anonymousClass1644, String str3, String str4, String str5, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = i;
        this.LJ = anonymousClass1644;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = i2;
    }
}
