package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C782302uo {

    @SerializedName("is_local_hashtag_mode")
    public boolean LIZ;

    @SerializedName("local_hashtag_id")
    public String LIZIZ;

    @SerializedName("local_hashtag_name")
    public String LIZJ;

    @SerializedName("local_hashtag_city_code")
    public String LIZLLL;

    @SerializedName("local_hashtag_city_name")
    public String LJ;

    @SerializedName("local_hashtag_sticker_id")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C782302uo)) {
            return false;
        }
        C782302uo c782302uo = (C782302uo) obj;
        return this.LIZ == c782302uo.LIZ && Intrinsics.areEqual(this.LIZIZ, c782302uo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c782302uo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c782302uo.LIZLLL) && Intrinsics.areEqual(this.LJ, c782302uo.LJ) && Intrinsics.areEqual(this.LJFF, c782302uo.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalHashtagInfo(isLocalHashtagMode=");
        sb.append(this.LIZ);
        sb.append(", localHashtagId=");
        sb.append(this.LIZIZ);
        sb.append(", localHashtagName=");
        sb.append(this.LIZJ);
        sb.append(", localHashtagCityCode=");
        sb.append(this.LIZLLL);
        sb.append(", localHashtagCityName=");
        sb.append(this.LJ);
        sb.append(", localHashtagStickerId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C782302uo() {
        this(false, null, null, null, null, null);
    }

    public C782302uo(boolean z, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
    }
}
