package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hT3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209380hT3 {

    @SerializedName("url_struct")
    public C01RY LIZ;

    @SerializedName("user_icon_url")
    public final String LIZIZ;

    @SerializedName("user_evaluation_date")
    public final String LIZJ;

    @SerializedName("user_nick_name")
    public final String LIZLLL;

    @SerializedName("digg_count")
    public final Integer LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName("doc_type")
    public final String LJI;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209380hT3)) {
            return false;
        }
        C1209380hT3 c1209380hT3 = (C1209380hT3) obj;
        return Intrinsics.areEqual(this.LIZ, c1209380hT3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1209380hT3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1209380hT3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1209380hT3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1209380hT3.LJ) && Intrinsics.areEqual(this.LJFF, c1209380hT3.LJFF) && Intrinsics.areEqual(this.LJI, c1209380hT3.LJI) && Intrinsics.areEqual(this.LJII, c1209380hT3.LJII);
    }

    public final int hashCode() {
        C01RY c01ry = this.LIZ;
        int iHashCode = (c01ry == null ? 0 : c01ry.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvaluationDetail(urlStruct=");
        sb.append(this.LIZ);
        sb.append(", userIconUrl=");
        sb.append(this.LIZIZ);
        sb.append(", userEvaluationDate=");
        sb.append(this.LIZJ);
        sb.append(", userNickName=");
        sb.append(this.LIZLLL);
        sb.append(", diggCount=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(", docType=");
        sb.append(this.LJI);
        sb.append(", title=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C1209380hT3() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1209380hT3(C01RY c01ry, String str, String str2, String str3, Integer num, String str4, String str5, String str6) {
        this.LIZ = c01ry;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
    }
}
