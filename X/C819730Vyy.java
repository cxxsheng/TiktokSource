package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819730Vyy {

    @SerializedName("child_agreement_url")
    public final String LIZ;

    @SerializedName("community_policy_url")
    public final String LIZIZ;

    @SerializedName("privacy_policy_url")
    public final String LIZJ;

    @SerializedName("permission_list_url")
    public final String LIZLLL;

    @SerializedName("third_party_sdk_list_url")
    public final String LJ;

    @SerializedName("feed_back_url")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C819730Vyy)) {
            return false;
        }
        C819730Vyy c819730Vyy = (C819730Vyy) obj;
        return Intrinsics.areEqual(this.LIZ, c819730Vyy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c819730Vyy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c819730Vyy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c819730Vyy.LIZLLL) && Intrinsics.areEqual(this.LJ, c819730Vyy.LJ) && Intrinsics.areEqual(this.LJFF, c819730Vyy.LJFF);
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
        sb.append("TeenModeProtocolUrlModel(childAgreementUrl=");
        sb.append(this.LIZ);
        sb.append(", communityPolicyUrl=");
        sb.append(this.LIZIZ);
        sb.append(", privacyPolicyUrl=");
        sb.append(this.LIZJ);
        sb.append(", permissionListUrl=");
        sb.append(this.LIZLLL);
        sb.append(", thirdPartySdkListUrl=");
        sb.append(this.LJ);
        sb.append(", feedBackUrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C819730Vyy() {
        this("https://api.amemv.com/draft/douyin_agreement/79f8e7b6-e39d-4329-9cec-da7d38efc43a.html?hide_nav_bar=1", "https://api.amemv.com/magic/eco/runtime/release/6086d26dbe98180570886317?appType=douyin&showNavigationBar=1&hide_nav_bar=false", "https://api.amemv.com/draft/douyin_agreement/06c0b91e-829a-4742-9bdd-bbc23d9366a4.html?hide_nav_bar=1", "https://api.amemv.com/draft/douyin_agreement/4b946eba-cd9a-4717-bdab-47d6e85b18b0.html?hide_nav_bar=1", "https://api.amemv.com/draft/douyin_agreement/194077e3-5f6f-4fd8-b7ca-3b2c878bea30.html?hide_nav_bar=1", "aweme://webview/?url=https%3a%2f%2fhelpdesk.bytedance.com%2fsites%2fstandalone%2fhelpcenter%2ffeedback%2f%3fbiz_id%3d2%26qr_id%3d14108%26feedback_source%3dteen_mode%26hide_nav_bar%3d1%26should_full_screen%3d1");
    }

    public C819730Vyy(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
