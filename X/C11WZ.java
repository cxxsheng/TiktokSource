package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11WZ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11WZ extends AbstractC19555311Wa {
    public final void LIZIZ(JSONObject jSONObject) throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj;
        if (jSONObject == null) {
            return;
        }
        this.LIZIZ = jSONObject.optString("id", null);
        jSONObject.optString("group_id", null);
        this.LIZJ = jSONObject.optString("source", null);
        jSONObject.optString("card_type", null);
        this.LIZLLL = jSONObject.optString("pkg_name", null);
        this.LJ = jSONObject.optString("name", null);
        jSONObject.optString("icon", null);
        this.LJFF = jSONObject.optString("download_url", null);
        boolean z6 = true;
        if (jSONObject.optInt("is_ad", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LJII = z;
        this.LJIIIIZZ = jSONObject.optString("log_extra", null);
        this.LJIIIZ = jSONObject.optString("event_tag", "game_room_app_ad");
        this.LJIIJ = jSONObject.optString("event_refer", null);
        this.LJI = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObject.optInt("support_multiple", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIIJJI = z2;
        this.LJIIL = jSONObject.optString("group_id", null);
        this.LJIILIIL = jSONObject.optString("quick_app_url", "");
        this.LJIILJJIL = jSONObject.optInt("download_mode", 0);
        this.LJIILL = jSONObject.optString("open_url", null);
        this.LJJ = jSONObject.optString("web_url", "");
        this.LJJI = jSONObject.optString("web_title", "");
        this.LJIILLIIL = jSONObject.optString("source_avatar", null);
        this.LJIIZILJ = jSONObject.optInt("auto_open", 0);
        if (jSONObject.optInt("is_landing_page_ad", 0) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LJIJ = z3;
        if (jSONObject.optInt("is_use_real_url", 0) == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.LJIJI = z4;
        if (jSONObject.optInt("disable_download_dialog", 1) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.LJIJJ = z5;
        this.LJIJJLI = jSONObject.optInt("download_scene", 0);
        if (jSONObject.optInt("enable_click_event", 1) != 1) {
            z6 = false;
        }
        this.LJIL = z6;
        this.LJJ = jSONObject.optString("web_url", "");
        this.LJJI = jSONObject.optString("web_title", "");
        this.LJJIII = jSONObject.optBoolean("disable_show_compliance_dialog", false);
        this.LJJIFFI = jSONObject.optString("version_name", "");
        this.LJJII = jSONObject.optInt("version_code", 0);
        jSONObject.optString("download_mode");
        try {
            if (this.LIZIZ.indexOf(46) >= 0) {
                long j = (long) Double.parseDouble(this.LIZIZ);
                this.LIZ = j;
                this.LIZIZ = String.valueOf(j);
            } else {
                this.LIZ = Long.parseLong(this.LIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.br.do.mo.BridgeAppAd", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_track_url_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    obj = jSONArrayOptJSONArray.get(i);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.ad.rif.br.do.mo.BridgeAppAd", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    obj = null;
                }
                if (obj instanceof String) {
                    ((LinkedList) this.LJJIIJ).add(obj);
                }
            }
        }
    }
}
