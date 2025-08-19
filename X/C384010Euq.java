package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Euq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384010Euq {

    @SerializedName("cover")
    public String LIZ;

    @SerializedName("cover_gen_cost")
    public Float LIZIZ;

    @SerializedName("template_id")
    public String LIZJ;

    @SerializedName("effect_id")
    public String LIZLLL;

    @SerializedName("background")
    public String LJ;

    @SerializedName("query")
    public String LJFF;

    @SerializedName("error_msg")
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384010Euq)) {
            return false;
        }
        C384010Euq c384010Euq = (C384010Euq) obj;
        return Intrinsics.areEqual(this.LIZ, c384010Euq.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c384010Euq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c384010Euq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c384010Euq.LIZLLL) && Intrinsics.areEqual(this.LJ, c384010Euq.LJ) && Intrinsics.areEqual(this.LJFF, c384010Euq.LJFF) && Intrinsics.areEqual(this.LJI, c384010Euq.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiAyncShareInfo(cover=");
        sb.append(this.LIZ);
        sb.append(", coverGenCost=");
        sb.append(this.LIZIZ);
        sb.append(", templateId=");
        sb.append(this.LIZJ);
        sb.append(", effectId=");
        sb.append(this.LIZLLL);
        sb.append(", background=");
        sb.append(this.LJ);
        sb.append(", query=");
        sb.append(this.LJFF);
        sb.append(", errorMsg=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Float LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public C384010Euq() {
        this(null, null, null, null, null, null, null);
    }

    public C384010Euq(String str, Float f, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
