package X;

import android.text.TextUtils;
import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.NativeSiteConfig;
import com.ss.android.excitingvideo.model.WeChatMiniAppInfo;

/* renamed from: X.18w9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21486618w9 extends C21486318w6 {

    @SerializedName("ad_id")
    public long LJJIJIIJI;

    @SerializedName("button_list")
    public JsonObject LJJIJIIJIL;

    @SerializedName("inspire_ad_info")
    public C21486918wC LJJIJIL;

    @SerializedName("native_site_ad_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String LJJIJL;

    @SerializedName("native_site_config")
    public NativeSiteConfig LJJIJLIJ;

    @SerializedName("label")
    public String LJJIL;

    @SerializedName("app_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String LJJIZ;

    @SerializedName("site_id")
    public String LJJJ;

    @SerializedName("wc_miniapp_info")
    public WeChatMiniAppInfo LJJJI;

    public final long LJJIJIL() {
        return this.LJJIJIIJI;
    }

    public final String LJJIJL() {
        return this.LJJIZ;
    }

    public final C21486918wC LJJIL() {
        return this.LJJIJIL;
    }

    public final String LJJIZ() {
        return this.LJJIL;
    }

    public final String LJJJ() {
        return this.LJJIJL;
    }

    public final NativeSiteConfig LJJJI() {
        return this.LJJIJLIJ;
    }

    public final String LJJJJ() {
        return this.LJJJ;
    }

    public final WeChatMiniAppInfo LJJJJI() {
        return this.LJJJI;
    }

    public final String LJJJIL() {
        NativeSiteConfig nativeSiteConfig = this.LJJIJLIJ;
        if (nativeSiteConfig != null) {
            return nativeSiteConfig.toString();
        }
        return null;
    }

    public final String LJJIJLIJ() {
        JsonObject asJsonObject;
        JsonObject jsonObject = this.LJJIJIIJIL;
        if (jsonObject != null) {
            for (String str : jsonObject.keySet()) {
                if (!TextUtils.isEmpty(str) && (asJsonObject = jsonObject.getAsJsonObject(str)) != null) {
                    return asJsonObject.get("text").getAsString();
                }
            }
            return null;
        }
        return null;
    }
}
