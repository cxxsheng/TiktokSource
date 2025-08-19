package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Z2, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10Z2 {

    @SerializedName("app_mix_create_page_url")
    public final String LIZ;

    @SerializedName("app_mix_edit_page_url")
    public final String LIZIZ;

    @SerializedName("app_mix_manage_page_url")
    public final String LIZJ;

    @SerializedName("app_mix_recommend_page_url")
    public final String LIZLLL;

    @SerializedName("post_mix_create_page_url")
    public final String LJ;

    @SerializedName("app_mix_recommend_page_url_v2")
    public final String LJFF;

    @SerializedName("app_mix_edit_page_url_v2")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10Z2)) {
            return false;
        }
        C10Z2 c10z2 = (C10Z2) obj;
        return Intrinsics.areEqual(this.LIZ, c10z2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10z2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10z2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10z2.LIZLLL) && Intrinsics.areEqual(this.LJ, c10z2.LJ) && Intrinsics.areEqual(this.LJFF, c10z2.LJFF) && Intrinsics.areEqual(this.LJI, c10z2.LJI);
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
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixManageUrls(appMixCreatePageUrl=");
        sb.append(this.LIZ);
        sb.append(", appMixEditPageUrl=");
        sb.append(this.LIZIZ);
        sb.append(", appMixManagePageUrl=");
        sb.append(this.LIZJ);
        sb.append(", appMixRecommendPageUrl=");
        sb.append(this.LIZLLL);
        sb.append(", postMixCreatePageUrl=");
        sb.append(this.LJ);
        sb.append(", appMixRecommendPageUrlV2=");
        sb.append(this.LJFF);
        sb.append(", appMixEditPageUrlV2=");
        sb.append(this.LJI);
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
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C10Z2() {
        this("https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=edit", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=preview", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=recommend", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=create", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=recommend_v2", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=preview_v2");
    }

    public C10Z2(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
