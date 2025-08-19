package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14BG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14BG {

    @SerializedName("offset")
    public final int LIZ;

    @SerializedName("search_keyword")
    public final String LIZIZ;

    @SerializedName("general_inner_enter_inner_doc_id")
    public final String LIZJ;

    @SerializedName("general_inner_enter_inner_token_type")
    public final String LIZLLL;

    @SerializedName("general_inner_trigger_search_id")
    public final String LJ;

    @SerializedName("general_inner_trigger_token_type")
    public final String LJFF;

    @SerializedName("general_inner_trigger_doc_id")
    public final String LJI;

    @SerializedName("general_inner_enter_inner_search_id")
    public final String LJII;

    @SerializedName("general_inner_real_time_push_info")
    public final String LJIIIIZZ;

    @SerializedName("pitaya_trace_id")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14BG)) {
            return false;
        }
        C14BG c14bg = (C14BG) obj;
        return this.LIZ == c14bg.LIZ && Intrinsics.areEqual(this.LIZIZ, c14bg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14bg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c14bg.LIZLLL) && Intrinsics.areEqual(this.LJ, c14bg.LJ) && Intrinsics.areEqual(this.LJFF, c14bg.LJFF) && Intrinsics.areEqual(this.LJI, c14bg.LJI) && Intrinsics.areEqual(this.LJII, c14bg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c14bg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c14bg.LJIIIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIZ;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSearchAlienCardPtyInfo(offset=");
        sb.append(this.LIZ);
        sb.append(", searchKeyword=");
        sb.append(this.LIZIZ);
        sb.append(", enterDocId=");
        sb.append(this.LIZJ);
        sb.append(", enterTokenType=");
        sb.append(this.LIZLLL);
        sb.append(", triggerSearchId=");
        sb.append(this.LJ);
        sb.append(", triggerTokenType=");
        sb.append(this.LJFF);
        sb.append(", triggerDocId=");
        sb.append(this.LJI);
        sb.append(", enterSearchId=");
        sb.append(this.LJII);
        sb.append(", pushInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(", pitayaTraceId=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }

    public C14BG() {
        this(1, null, null, null, null, null, null, null, null, null);
    }

    public C14BG(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = str9;
    }
}
