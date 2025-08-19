package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "share_panel")
/* renamed from: X.0m9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389600m9j extends AbstractC1389580m9h {

    @SerializedName("private_account_privacy_text_share_me")
    public final String LIZ;

    @SerializedName("private_account_privacy_text_share_others")
    public final String LIZIZ;

    @SerializedName("privacy_text_share_me")
    public final String LIZJ;

    @SerializedName("privacy_text_share_others")
    public final String LIZLLL;

    @SerializedName("not_mate_can_see_privacy_text_share_me")
    public final String LJ;

    @SerializedName("stranger_aweme_privacy_text_share_others")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389600m9j)) {
            return false;
        }
        C1389600m9j c1389600m9j = (C1389600m9j) obj;
        return Intrinsics.areEqual(this.LIZ, c1389600m9j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1389600m9j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1389600m9j.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1389600m9j.LIZLLL) && Intrinsics.areEqual(this.LJ, c1389600m9j.LJ) && Intrinsics.areEqual(this.LJFF, c1389600m9j.LJFF);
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
        sb.append("SharePanel(privacyAccountTextShareMe=");
        sb.append(this.LIZ);
        sb.append(", privacyAccountTextShareOthers=");
        sb.append(this.LIZIZ);
        sb.append(", privacyTextShareMe=");
        sb.append(this.LIZJ);
        sb.append(", privacyTextShareOthers=");
        sb.append(this.LIZLLL);
        sb.append(", noMateCanSeePrivacyTextShareMe=");
        sb.append(this.LJ);
        sb.append(", noMateCanSeePrivacyTextShareOthers=");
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

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public C1389600m9j(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
