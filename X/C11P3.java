package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11P3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11P3 {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public int LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public List<String> LJIILIIL;
    public List<String> LJIILJJIL;
    public List<String> LJIILL;
    public List<String> LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public JSONObject LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public int LJIL;
    public boolean LJJ;
    public int LJJI;
    public boolean LJJIFFI;
    public String LJJII;
    public float LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public long LJJIIZ;
    public JSONObject LJJIIZI;
    public int LJJIJ = 1;
    public String LJJIJIIJI = "";
    public String LJJIJIIJIL = "";
    public int LJJIJIL = -1;

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        boolean z;
        boolean z2;
        int length;
        if (jSONObject == null) {
            return;
        }
        this.LIZ = jSONObject.optString("id");
        this.LIZJ = jSONObject.optLong("file_length", 0L);
        this.LIZLLL = jSONObject.optString("source");
        this.LJ = jSONObject.optString("card_type");
        jSONObject.optString("game_type");
        jSONObject.optString("media_id");
        jSONObject.optString("item_id");
        this.LJFF = jSONObject.optString("pkg_name");
        this.LJI = jSONObject.optInt("version_code", 0);
        this.LJII = jSONObject.optString("name");
        this.LJIIIIZZ = jSONObject.optString("download_url");
        this.LJIIIZ = jSONObject.optString("download_url");
        this.LJJIIJZLJL = jSONObject.optString("file_name");
        this.LJJII = jSONObject.optString("mime_type", "application/vnd.android.package-archive");
        this.LJJIII = (float) jSONObject.optDouble("package_size", 0.0d);
        this.LJJIJIIJI = jSONObject.optString("open_url", "");
        JSONObject jSONObjectLJII = GameCenterBase.LJIIIIZZ().LJII();
        if (jSONObjectLJII.optInt("enable_backup_urls", 0) == 1) {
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
                    this.LJIILIIL = arrayList;
                    int iOptInt = jSONObjectLJII.optInt("backup_url_strategy", -1);
                    if (iOptInt >= 0 && iOptInt < arrayList.size()) {
                        String str = (String) arrayList.get(iOptInt);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.LJIIIIZZ)) {
                            arrayList.remove(iOptInt);
                            arrayList.add(0, this.LJIIIIZZ);
                            this.LJIIIIZZ = str;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.mo.gam37", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            C11NK.LIZ(this, jSONObject);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.gam1.ba.mo.gam37", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (jSONObjectLJII.optInt("download_finish_check_ttmd5", 0) > 0) {
            this.LIZIZ = jSONObject.optString("ttmd5", null);
        }
        if (jSONObjectLJII.optInt("enable_notification_jump_url", 0) == 1) {
            this.LJIIZILJ = jSONObject.optString("notification_jump_url", null);
        }
        this.LJIJ = jSONObject.optString("icon", null);
        if (jSONObject.optInt("event_v3", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LJJIFFI = z;
        jSONObject.optString("from_page", null);
        this.LJIJJ = jSONObject.optString("log_extra", null);
        this.LJIJJLI = jSONObject.optString("event_tag", null);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject == null) {
            try {
                String strOptString2 = jSONObject.optString(MiPushMessage.KEY_EXTRA);
                if (strOptString2 != null) {
                    jSONObjectOptJSONObject = new JSONObject(strOptString2);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.gam1.ba.mo.gam37", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String strOptString3 = jSONObjectLJII.optString("setting_tag");
        if (!TextUtils.isEmpty(strOptString3)) {
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            try {
                jSONObjectOptJSONObject.put("setting_tag", strOptString3);
            } catch (JSONException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.gam1.ba.mo.gam37", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        this.LJIJI = jSONObjectOptJSONObject;
        int iOptInt2 = jSONObject.optInt("support_multiple", 0);
        this.LJJI = iOptInt2;
        if (iOptInt2 >= 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJJ = z2;
        this.LJIL = jSONObject.optInt("need_wifi", 0);
        this.LJJIIJ = jSONObject.optString("start_toast");
        this.LJJIIZ = jSONObject.optLong("throttle_net_speed");
        this.LJJIIZI = jSONObject.optJSONObject("download_settings");
        this.LJJIJ = jSONObject.optInt("auto_install", 1);
    }
}
