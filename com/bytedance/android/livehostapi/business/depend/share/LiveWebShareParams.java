package com.bytedance.android.livehostapi.business.depend.share;

import X.C14PY;
import X.C1846610y2q;
import X.C20677015or;
import X.C20677315ou;
import X.C20732615xp;
import android.view.View;
import com.bytedance.android.livehostapi.utils.LiveObjectAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public final class LiveWebShareParams {

    @SerializedName("need_poster")
    public boolean LIZJ;

    @SerializedName("ug_share")
    public boolean LJ;

    @SerializedName("platform")
    public String LJI;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJII;

    @SerializedName("desc")
    public String LJIIIIZZ;

    @SerializedName("image_url")
    public String LJIIIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LJIIJ;

    @SerializedName("image")
    public String LJIIJJI;

    @SerializedName("im_image_url")
    public String LJIIL;

    @SerializedName("url")
    public String LJIILJJIL;

    @SerializedName("shareChannels")
    public List<C14PY> LJIILL;

    @SerializedName("hideContacts")
    public int LJIILLIIL;

    @SerializedName("hideShareItems")
    public int LJIIZILJ;

    @SerializedName("shareitems")
    public List<String> LJIJ;

    @SerializedName("shareEntriesForbidList")
    public List<String> LJIJI;

    @SerializedName("jump_schema_directly")
    public boolean LJIJJLI;

    @SerializedName("qrcode")
    public int LJJI;

    @SerializedName("needLogin")
    public boolean LJJIFFI;

    @SerializedName("pic_url")
    public String LJJII;

    @SerializedName("bg_url")
    public String LJJIII;

    @SerializedName("ui_extra")
    public String LJJIIJ;

    @SerializedName("awe_type")
    public String LJJIIJZLJL;

    @SerializedName("msg_track")
    public String LJJIIZ;

    @SerializedName("hint")
    public String LJJIIZI;

    @SerializedName("web_url_v2")
    public String LJJIJ;

    @SerializedName("web_url_v2_version")
    public String LJJIJIIJI;

    @SerializedName("type")
    public String LJJIJIIJIL;

    @SerializedName("item_id")
    public String LJJIJIL;

    @SerializedName("logParams")
    public Map<String, String> LJJIJL;

    @SerializedName("room_id")
    public long LJJIJLIJ;

    @SerializedName("command_share_params")
    public C20677015or LJJIL;

    @SerializedName("mob_event_map")
    public C20677315ou LJJIZ;

    @SerializedName("ecom_share_track_params")
    public Map<String, String> LJJJ;

    @SerializedName("use_return_data")
    public boolean LJJJI;

    @SerializedName("need_share_callback")
    public boolean LJJJIL;

    @SerializedName("im_extra")
    @JsonAdapter(LiveObjectAdapter.class)
    public Map<String, ? extends Object> LJJJJ;

    @SerializedName("disable_forward")
    public Integer LJJJJI;

    @SerializedName("custom_params")
    public String LJJJJIZL;

    @SerializedName("hide_dim")
    public boolean LJJJJJ;
    public transient View LJJJJJL;

    @SerializedName("background_info")
    public C20732615xp LJJJJL;

    @SerializedName("checkbox_config")
    public C1846610y2q LJJJJLI;

    @SerializedName("take_blessing_video_url")
    public String LJJJJLL;

    @SerializedName("is_pre_live")
    public boolean LJJJJZ;

    @SerializedName("live_share_extra_params")
    public HashMap<String, Object> LJJJJZI;

    @SerializedName("track_params")
    public HashMap<String, String> LJJJLIIL;

    @SerializedName("qrcodeForbidChannels")
    public List<String> LJJJLL;

    @SerializedName("is_live_share")
    public boolean LIZ = true;

    @SerializedName("live_share_type")
    public Integer LIZIZ = 0;

    @SerializedName("is_half_screen")
    public boolean LIZLLL = true;

    @SerializedName("url_extra")
    public String LJFF = "";

    @SerializedName("skip_permission")
    public Boolean LJIILIIL = Boolean.TRUE;

    @SerializedName("business_params")
    public String LJIJJ = "";

    @SerializedName("tips")
    public String LJIL = "";

    @SerializedName("innerUrl")
    public String LJJ = "";

    public final void LJJJJL() {
        this.LIZ = true;
    }

    public final void LJJJJLI() {
        this.LJJJJZ = true;
    }

    public final void LJJJLL() {
        this.LJJJI = true;
    }

    public final String LIZ() {
        return this.LJJIIJZLJL;
    }

    public final C20732615xp LIZIZ() {
        return this.LJJJJL;
    }

    public final String LIZJ() {
        return this.LJJIII;
    }

    public final C1846610y2q LIZLLL() {
        return this.LJJJJLI;
    }

    public final C20677015or LJ() {
        return this.LJJIL;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final Integer LJI() {
        return this.LJJJJI;
    }

    public final Map<String, String> LJII() {
        return this.LJJJ;
    }

    public final int LJIIIIZZ() {
        return this.LJIILLIIL;
    }

    public final boolean LJIIIZ() {
        return this.LJJJJJ;
    }

    public final int LJIIJ() {
        return this.LJIIZILJ;
    }

    public final String LJIIJJI() {
        return this.LJJIIZI;
    }

    public final Map<String, Object> LJIIL() {
        return this.LJJJJ;
    }

    public final String LJIILIIL() {
        return this.LJIIL;
    }

    public final String LJIILJJIL() {
        return this.LJIIJJI;
    }

    public final String LJIILL() {
        return this.LJJ;
    }

    public final String LJIILLIIL() {
        return this.LJJIJIL;
    }

    public final Integer LJIIZILJ() {
        return this.LIZIZ;
    }

    public final C20677315ou LJIJ() {
        return this.LJJIZ;
    }

    public final Map<String, String> LJIJI() {
        return this.LJJIJL;
    }

    public final String LJIJJ() {
        return this.LJJIIZ;
    }

    public final boolean LJIJJLI() {
        return this.LJJIFFI;
    }

    public final boolean LJIL() {
        return this.LIZJ;
    }

    public final boolean LJJ() {
        return this.LJJJIL;
    }

    public final String LJJI() {
        return this.LJI;
    }

    public final int LJJIFFI() {
        return this.LJJI;
    }

    public final List<String> LJJII() {
        return this.LJJJLL;
    }

    public final long LJJIII() {
        return this.LJJIJLIJ;
    }

    public final List<C14PY> LJJIIJ() {
        return this.LJIILL;
    }

    public final List<String> LJJIIJZLJL() {
        return this.LJIJI;
    }

    public final List<String> LJJIIZ() {
        return this.LJIJ;
    }

    public final Boolean LJJIIZI() {
        return this.LJIILIIL;
    }

    public final String LJJIJ() {
        return this.LJJJJLL;
    }

    public final String LJJIJIIJI() {
        return this.LJIL;
    }

    public final String LJJIJIIJIL() {
        return this.LJII;
    }

    public final String LJJIJIL() {
        return this.LJJIJIIJIL;
    }

    public final boolean LJJIJL() {
        return this.LJ;
    }

    public final String LJJIJLIJ() {
        return this.LJJIIJ;
    }

    public final String LJJIL() {
        return this.LJIILJJIL;
    }

    public final String LJJIZ() {
        return this.LJFF;
    }

    public final boolean LJJJ() {
        return this.LJJJI;
    }

    public final String LJJJI() {
        return this.LJJIJ;
    }

    public final String LJJJIL() {
        return this.LJJIJIIJI;
    }

    public final boolean LJJJJ() {
        return this.LIZLLL;
    }

    public final boolean LJJJJI() {
        return this.LIZ;
    }

    public final String getCustomParams() {
        return this.LJJJJIZL;
    }

    public final HashMap<String, Object> getShareExtraParams() {
        return this.LJJJJZI;
    }

    public final HashMap<String, String> getTrackParams() {
        return this.LJJJLIIL;
    }

    public final boolean isPreLive() {
        return this.LJJJJZ;
    }

    public final void LJJJJIZL(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJJJJJ(Map<String, ? extends Object> map) {
        this.LJJJJ = map;
    }

    public final void LJJJJJL(String str) {
        this.LJIIJJI = str;
    }

    public final void LJJJJLL(HashMap<String, Object> map) {
        this.LJJJJZI = map;
    }

    public final void LJJJJZ(String str) {
        this.LJII = str;
    }

    public final void LJJJJZI(HashMap<String, String> map) {
        this.LJJJLIIL = map;
    }

    public final void LJJJLIIL(String str) {
        this.LJIILJJIL = str;
    }
}
