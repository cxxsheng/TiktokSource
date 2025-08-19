package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11F5, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11F5 {

    @SerializedName("dialog_id")
    public int LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("question")
    public String LIZJ;

    @SerializedName("answer1")
    public String LIZLLL;

    @SerializedName("answer2")
    public String LJ;

    @SerializedName("end_title")
    public String LJFF;

    @SerializedName("end_sub_title")
    public String LJI;

    @SerializedName("orig_question")
    public String LJII;

    @SerializedName("original_id")
    public int LJIIIIZZ;

    @SerializedName("orig_answer1")
    public String LJIIIZ;

    @SerializedName("orig_answer2")
    public String LJIIJ;

    @SerializedName("schema")
    public String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11F5)) {
            return false;
        }
        C11F5 c11f5 = (C11F5) obj;
        return this.LIZ == c11f5.LIZ && Intrinsics.areEqual(this.LIZIZ, c11f5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c11f5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c11f5.LIZLLL) && Intrinsics.areEqual(this.LJ, c11f5.LJ) && Intrinsics.areEqual(this.LJFF, c11f5.LJFF) && Intrinsics.areEqual(this.LJI, c11f5.LJI) && Intrinsics.areEqual(this.LJII, c11f5.LJII) && this.LJIIIIZZ == c11f5.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c11f5.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c11f5.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c11f5.LJIIJJI);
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
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJJI;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        return O.C("SurveyData(dialogId=", Integer.valueOf(this.LIZ), ", title=", this.LIZIZ, ", question=", this.LIZJ, ", answer1=", this.LIZLLL, ", answer2=", this.LJ, ", resultTitle=", this.LJFF, ", resultDesc=", this.LJI, ", originalQuestion=", this.LJII, ", originId=", Integer.valueOf(this.LJIIIIZZ), ", originAnswer1=", this.LJIIIZ, ", originAnswer2=", this.LJIIJ, ", schema=", this.LJIIJJI, ')');
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJIIJJI;
    }

    public C11F5(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, String str8, String str9, String str10) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = str8;
        this.LJIIJ = str9;
        this.LJIIJJI = str10;
    }
}
