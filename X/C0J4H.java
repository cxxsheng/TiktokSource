package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0J4H, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J4H {
    public static C0J4H LJJII;
    public boolean LIZ;
    public boolean LIZJ;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public String LJIJ;
    public String LIZIZ = "tt080d7eb09727b32c";
    public final String LIZLLL = "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/static/images/game_center_gameing_con_icon_xyg.png";
    public final String LJ = "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/static/images/game_center_gameing_con_icon_xyg_dark.png";
    public String LJFF = "https://lf3-static.bytednsdoc.com/obj/eden-cn/uldnuhojuloj/minigame/res/004fae59fce64e11473732dcb4b62af8.png";
    public String LJI = "https://lf3-static.bytednsdoc.com/obj/eden-cn/uldnuhojuloj/minigame/res/0eba1e6e97032cf4bc7479b5d94fe47f.png";
    public final List<String> LJIJI = Collections.synchronizedList(new ArrayList());
    public long LJIJJ = 3600;
    public long LJIJJLI = 1800;
    public int LJIL = 0;
    public long LJJ = 0;
    public int LJJI = 1;
    public int LJJIFFI = 10;

    public final String toString() {
        ArrayList arrayList = new ArrayList(this.LJIJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{isFromSettings=");
        sb.append(this.LIZ);
        sb.append(", gameCenterId='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", isSpecialCenter=");
        sb.append(this.LIZJ);
        sb.append(", jumpListMin=");
        sb.append(this.LJJI);
        sb.append(", jumpListMax=");
        sb.append(this.LJJIFFI);
        sb.append(", defButtonImg='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", defBannerImg='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", builtInAppIdList=");
        sb.append(Arrays.toString(arrayList.toArray()));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static C0J4H LIZ(C484670Iso c484670Iso) {
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        C0J4H c0j4h = new C0J4H();
        HostAppInfoUtil.getHostApplication();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_MORE_GAME_CENTER);
        if (jSONObjectLIZLLL == null) {
            return c0j4h;
        }
        c0j4h.LIZ = true;
        c0j4h.LIZIZ = jSONObjectLIZLLL.optString("tt_game_center_id", c0j4h.LIZIZ);
        if (1 == jSONObjectLIZLLL.optInt("mg_is_special_center", 1)) {
            z = true;
        } else {
            z = false;
        }
        c0j4h.LIZJ = z;
        c0j4h.LJJI = jSONObjectLIZLLL.optInt("mg_jump_list_min", c0j4h.LJJI);
        c0j4h.LJJIFFI = jSONObjectLIZLLL.optInt("mg_jump_list_max", c0j4h.LJJIFFI);
        c0j4h.LJFF = jSONObjectLIZLLL.optString("mg_default_btn_img", c0j4h.LJFF);
        c0j4h.LJI = jSONObjectLIZLLL.optString("mg_default_banner_img", c0j4h.LJI);
        c0j4h.LJIJJ = jSONObjectLIZLLL.optLong("mg_guide_cache_duration", c0j4h.LJIJJ);
        c0j4h.LJIJJLI = jSONObjectLIZLLL.optLong("mg_gold_cache_duration", c0j4h.LJIJJLI);
        c0j4h.LJIL = jSONObjectLIZLLL.optInt("mg_gold_bubble_switch", c0j4h.LJIL);
        JSONArray jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("mg_built_in_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    c0j4h.LJIJI.add(strOptString);
                }
            }
        }
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("bdp_mg_host_setting");
        if (jSONObjectLIZIZ != null) {
            c0j4h.LJJ = jSONObjectLIZIZ.optLong("mg_entrance_delay", c0j4h.LJJ);
        } else {
            c0j4h.LJJ = jSONObjectLIZLLL.optLong("mg_entrance_delay", c0j4h.LJJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadSetting: ");
        sb.append(jSONObjectLIZLLL);
        BdpLogger.d("_MG_Setting", StringBuilderCache.release(sb));
        if (c484670Iso == null) {
            return c0j4h;
        }
        String appId = c484670Iso.e.getAppId();
        if (!TextUtils.isEmpty(appId) && (jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("mg_jump_list_games")) != null) {
            if (jSONObjectOptJSONObject.has(appId)) {
                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(appId);
            } else if (jSONObjectOptJSONObject.has("default")) {
                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("default");
            }
            if (jSONObjectOptJSONObject2 != null) {
                c0j4h.LJII = jSONObjectOptJSONObject2.optString("box_game_center_id", "");
                c0j4h.LJIIIIZZ = jSONObjectOptJSONObject2.optString("box_game_center_host", "");
                c0j4h.LJIIIZ = jSONObjectOptJSONObject2.optString("box_icon", "");
                c0j4h.LJIIJ = jSONObjectOptJSONObject2.optString("box_icon_dark", "");
                c0j4h.LJIIJJI = jSONObjectOptJSONObject2.optString("box_icon_new", "");
                c0j4h.LJIIL = jSONObjectOptJSONObject2.optString("box_icon_new_dark", "");
                c0j4h.LJIILIIL = jSONObjectOptJSONObject2.optString("slogan", "");
                c0j4h.LJIILJJIL = jSONObjectOptJSONObject2.optString("target_mp_gid", "");
                jSONObjectOptJSONObject2.optString("target_mp_app_id", "");
                c0j4h.LJIILL = jSONObjectOptJSONObject2.optString("target_mp_name", "");
                c0j4h.LJIILLIIL = jSONObjectOptJSONObject2.optInt("own_game_switch_on", 0);
                c0j4h.LJIIZILJ = jSONObjectOptJSONObject2.optBoolean("allow_preload", false);
                c0j4h.LJIJ = jSONObjectOptJSONObject2.optString("box_game_center_schema", "");
            }
        }
        return c0j4h;
    }
}
