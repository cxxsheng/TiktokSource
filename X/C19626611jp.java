package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19626611jp {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("feedback_url")
    public final String LIZJ;

    @SerializedName("privacy_setting_url")
    public final String LIZLLL;

    @SerializedName("feedback_schema")
    public final String LJ;

    @SerializedName("feedback_title")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19626611jp)) {
            return false;
        }
        C19626611jp c19626611jp = (C19626611jp) obj;
        return Intrinsics.areEqual(this.LIZ, c19626611jp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19626611jp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19626611jp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19626611jp.LIZLLL) && Intrinsics.areEqual(this.LJ, c19626611jp.LJ) && Intrinsics.areEqual(this.LJFF, c19626611jp.LJFF);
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
        sb.append("GameSecurityInfoData(gameId=");
        sb.append(this.LIZ);
        sb.append(", gameName=");
        sb.append(this.LIZIZ);
        sb.append(", feedbackUrl=");
        sb.append(this.LIZJ);
        sb.append(", privacySettingUrl=");
        sb.append(this.LIZLLL);
        sb.append(", feedbackSchema=");
        sb.append(this.LJ);
        sb.append(", feedbackTitle=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public C19626611jp() {
        this(null, null, null, null, null, null);
    }

    public C19626611jp(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
