package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hR3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208140hR3 {

    @SerializedName("feedback")
    public C320260CaD LIZ;

    @SerializedName("doc_id")
    public String LIZIZ;

    @SerializedName("query")
    public String LIZJ;

    @SerializedName("ala_src")
    public String LIZLLL;

    @SerializedName("disable_operation")
    public List<String> LJ;

    @SerializedName("common_repeat_answer_schema")
    public String LJFF;

    @SerializedName("deepmode_repeat_answer_schema")
    public String LJI;

    @SerializedName("display")
    public C777400UUt LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1208140hR3)) {
            return false;
        }
        C1208140hR3 c1208140hR3 = (C1208140hR3) obj;
        return Intrinsics.areEqual(this.LIZ, c1208140hR3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1208140hR3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1208140hR3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1208140hR3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1208140hR3.LJ) && Intrinsics.areEqual(this.LJFF, c1208140hR3.LJFF) && Intrinsics.areEqual(this.LJI, c1208140hR3.LJI) && Intrinsics.areEqual(this.LJII, c1208140hR3.LJII);
    }

    public final int hashCode() {
        C320260CaD c320260CaD = this.LIZ;
        int iHashCode = (c320260CaD == null ? 0 : c320260CaD.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C777400UUt c777400UUt = this.LJII;
        return iHashCode7 + (c777400UUt != null ? c777400UUt.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiOperationRawData(feedback=");
        sb.append(this.LIZ);
        sb.append(", docId=");
        sb.append(this.LIZIZ);
        sb.append(", query=");
        sb.append(this.LIZJ);
        sb.append(", alaSrc=");
        sb.append(this.LIZLLL);
        sb.append(", disableOperation=");
        sb.append(this.LJ);
        sb.append(", commonRepeatAnswerSchema=");
        sb.append(this.LJFF);
        sb.append(", deepModeRepeatAnswerSchema=");
        sb.append(this.LJI);
        sb.append(", display=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final C777400UUt LIZLLL() {
        return this.LJII;
    }

    public final C320260CaD LJ() {
        return this.LIZ;
    }

    public C1208140hR3() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1208140hR3(C320260CaD c320260CaD, String str, String str2, String str3, List<String> list, String str4, String str5, C777400UUt c777400UUt) {
        this.LIZ = c320260CaD;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = list;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = c777400UUt;
    }
}
