package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354181Gyr {

    @SerializedName("text_check_space_regex")
    public final String LIZ;

    @SerializedName("string_piece_prefix_regex")
    public final String LIZIZ;

    @SerializedName("string_piece_suffix_regex")
    public final String LIZJ;

    @SerializedName("get_number_regex")
    public final String LIZLLL;

    @SerializedName("number_prefix_regex")
    public final String LJ;

    @SerializedName("number_suffix_regex")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2354181Gyr)) {
            return false;
        }
        C2354181Gyr c2354181Gyr = (C2354181Gyr) obj;
        return Intrinsics.areEqual(this.LIZ, c2354181Gyr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2354181Gyr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2354181Gyr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2354181Gyr.LIZLLL) && Intrinsics.areEqual(this.LJ, c2354181Gyr.LJ) && Intrinsics.areEqual(this.LJFF, c2354181Gyr.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImNoticeRuleConfigInfo(textCheckSpaceRegex=");
        sb.append(this.LIZ);
        sb.append(", stringPiecePrefixRegex=");
        sb.append(this.LIZIZ);
        sb.append(", stringPieceSuffixRegex=");
        sb.append(this.LIZJ);
        sb.append(", getNumberRegex=");
        sb.append(this.LIZLLL);
        sb.append(", numberPrefixRegex=");
        sb.append(this.LJ);
        sb.append(", numberSuffixRegex=");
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
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C2354181Gyr() {
        this("^\\s|\\s$", "^[\\p{Punct}].*", ".*[\\p{Punct}]$", "(\\-|\\+|\\*|\\¥|\\#)?(([0-9]{1,})(\\.|\\,|\\/|\\*|\\-|\\:|\\+|\\-))?([0-9]{1,}(\\%|\\°C|\\°|s|km|m|kg)?)", ".*\\S{1,} $", "^ \\S{1,}.*");
    }

    public C2354181Gyr(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
