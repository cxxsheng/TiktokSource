package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11P6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11P6 {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public int LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public List<String> LJIIJJI;
    public List<String> LJIIL;
    public List<String> LJIILIIL;
    public List<String> LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public JSONObject LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;
    public String LJIJJ;
    public float LJIJJLI;
    public String LJIL;
    public String LJJ;
    public long LJJI;
    public JSONObject LJJIFFI;
    public int LJJII = 1;
    public String LJJIII = "";
    public String LJJIIJ = "";
    public int LJJIIJZLJL = -1;

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        boolean z;
        int length;
        if (jSONObject == null) {
            return;
        }
        this.LIZ = jSONObject.optString("id");
        this.LIZJ = jSONObject.optLong("file_length", 0L);
        jSONObject.optString("source");
        jSONObject.optString("card_type");
        jSONObject.optString("game_type");
        jSONObject.optString("media_id");
        jSONObject.optString("item_id");
        this.LIZLLL = jSONObject.optString("pkg_name");
        this.LJ = jSONObject.optInt("version_code", 0);
        this.LJFF = jSONObject.optString("name");
        this.LJI = jSONObject.optString("download_url");
        this.LJII = jSONObject.optString("download_url");
        this.LJJ = jSONObject.optString("file_name");
        this.LJIJJ = jSONObject.optString("mime_type", "application/vnd.android.package-archive");
        this.LJIJJLI = (float) jSONObject.optDouble("package_size", 0.0d);
        this.LJJIII = jSONObject.optString("open_url", "");
        JSONObject jSONObjectLIZIZ = C11LQ.LIZIZ();
        if (jSONObjectLIZIZ.optInt("enable_backup_urls", 0) == 1) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("backup_urls");
                if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                    ArrayList arrayList = new ArrayList(length);
                    int i = 0;
                    do {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList.add(strOptString);
                        }
                        i++;
                    } while (i < length);
                    this.LJIIJJI = arrayList;
                    int iOptInt = jSONObjectLIZIZ.optInt("backup_url_strategy", -1);
                    if (iOptInt >= 0 && iOptInt < arrayList.size()) {
                        String str = (String) arrayList.get(iOptInt);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.LJI)) {
                            arrayList.remove(iOptInt);
                            arrayList.add(0, this.LJI);
                            this.LJI = str;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.mo.gam37", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            C11NL.LIZ(this, jSONObject);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.orderdownload.ord.mo.gam37", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (jSONObjectLIZIZ.optInt("download_finish_check_ttmd5", 0) > 0) {
            this.LIZIZ = jSONObject.optString("ttmd5", null);
        }
        if (jSONObjectLIZIZ.optInt("enable_notification_jump_url", 0) == 1) {
            this.LJIILL = jSONObject.optString("notification_jump_url", null);
        }
        this.LJIILLIIL = jSONObject.optString("icon", null);
        if (jSONObject.optInt("event_v3", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LJIJI = z;
        jSONObject.optString("from_page", null);
        jSONObject.optString("log_extra", null);
        jSONObject.optString("event_tag", null);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject == null) {
            try {
                String strOptString2 = jSONObject.optString(MiPushMessage.KEY_EXTRA);
                if (strOptString2 != null) {
                    jSONObjectOptJSONObject = new JSONObject(strOptString2);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.orderdownload.ord.mo.gam37", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String strOptString3 = jSONObjectLIZIZ.optString("setting_tag");
        if (!TextUtils.isEmpty(strOptString3)) {
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            try {
                jSONObjectOptJSONObject.put("setting_tag", strOptString3);
            } catch (JSONException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.g.bu.orderdownload.ord.mo.gam37", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        this.LJIIZILJ = jSONObjectOptJSONObject;
        jSONObject.optInt("support_multiple", 0);
        this.LJIJ = jSONObject.optInt("need_wifi", 0);
        this.LJIL = jSONObject.optString("start_toast");
        this.LJJI = jSONObject.optLong("throttle_net_speed");
        this.LJJIFFI = jSONObject.optJSONObject("download_settings");
        this.LJJII = jSONObject.optInt("auto_install", 1);
    }
}
