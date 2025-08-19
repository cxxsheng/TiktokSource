package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ujw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784930Ujw {

    @SerializedName("remove_ad_recommendation_entrance")
    public Boolean LIZ;

    @SerializedName("rename_ad_recommendation_entrance")
    public Boolean LIZIZ;

    @SerializedName("ad_recommendation_entrance_name")
    public String LIZJ;

    @SerializedName("ad_recommendation_tags")
    public Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784930Ujw)) {
            return false;
        }
        C784930Ujw c784930Ujw = (C784930Ujw) obj;
        return Intrinsics.areEqual(this.LIZ, c784930Ujw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c784930Ujw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c784930Ujw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c784930Ujw.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdRecommendationEntrance(removeAdRecommendationEntrance=");
        sb.append(this.LIZ);
        sb.append(", renameAdRecommendationEntrance=");
        sb.append(this.LIZIZ);
        sb.append(", adRecommendationEntranceName=");
        sb.append(this.LIZJ);
        sb.append(", adRecommendationTags=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public C784930Ujw() {
        this(Boolean.FALSE, Boolean.FALSE, "了解与管理广告推送", null);
    }

    public final boolean LIZIZ() {
        Boolean bool = this.LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean LIZJ() {
        Boolean bool = this.LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String LIZLLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("remove_ad_recommendation_entrance", this.LIZ);
        jSONObject.put("rename_ad_recommendation_entrance", this.LIZIZ);
        jSONObject.put("ad_recommendation_entrance_name", this.LIZJ);
        jSONObject.put("ad_recommendation_tags", this.LIZLLL);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C784930Ujw(Boolean bool, Boolean bool2, String str, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = str;
        this.LIZLLL = bool3;
    }
}
