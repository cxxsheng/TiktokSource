package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import org.json.JSONObject;

/* renamed from: X.02hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C702002hr {
    public static JSONObject LIZ(JSONObject jSONObject) {
        boolean booleanValue;
        boolean z;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("playerType", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getPlayerType().toString());
        jSONObject.put("from", "PlayerCommonParamManager");
        PlayerHelper playerHelper = PlayerHelper.LIZ;
        playerHelper.getClass();
        jSONObject.put("is_break_resume_check_enabled", ((Boolean) PlayerHelper.LIZIZ.getValue()).booleanValue());
        playerHelper.getClass();
        jSONObject.put("is_force_request_validation", ((Boolean) PlayerHelper.LIZJ.getValue()).booleanValue());
        Boolean bool = C686902fQ.LIZ;
        boolean z2 = true;
        if (bool != null) {
            booleanValue = bool.booleanValue();
        } else {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_ies_route", 31744, true);
            C686902fQ.LIZ = Boolean.valueOf(booleanValue);
        }
        jSONObject.put("is_play_link_select_enabled", booleanValue);
        if (SharePrefCache.inst().getVideoPreload().getCache().booleanValue() && (C1326220kVV.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()) || SharePrefCache.inst().getWeakNetPreLoadSwitch().getCache().intValue() == 1)) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("is_preload_enabled", z);
        jSONObject.put("need_pre_load_in_settings", SharePrefCache.inst().getVideoPreload().getCache());
        jSONObject.put("weak_net_pre_load_switch_in_settings", SharePrefCache.inst().getWeakNetPreLoadSwitch().getCache());
        jSONObject.put("use_video_cache_http_dns", ABManager.getInstance().getBooleanValue(true, "use_video_cache_http_dns", 31744, false));
        if (ABManager.getInstance().getIntValue(true, "use_ttnet", 31744, 1) != 1) {
            z2 = false;
        }
        jSONObject.put("video_cache_use_ttnet", z2);
        return jSONObject;
    }
}
