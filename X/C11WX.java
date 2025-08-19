package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11WX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11WX {
    public long LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public DeepLink LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public JSONObject LJIIJJI;
    public boolean LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public boolean LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public int LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public int LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public int LJJIFFI;
    public boolean LJJII;
    public String LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public int LJJIIZ;
    public boolean LJJIIZI;
    public final List<String> LJJIJ = new LinkedList();

    public C11WX() {
    }

    public final String LIZLLL() {
        if (TextUtils.isEmpty(this.LJIILIIL)) {
            return "";
        }
        return this.LJIILIIL;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.downloadad.api.download.AdDownloadModel LIZIZ() throws java.lang.NumberFormatException {
        /*
            r9 = this;
            r1 = -1
            java.lang.String r0 = r9.LIZIZ     // Catch: java.lang.NumberFormatException -> L11
            long r3 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L11
            java.lang.String r0 = r9.LJIIZILJ     // Catch: java.lang.NumberFormatException -> Lf
            long r1 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> Lf
            goto L28
        Lf:
            r8 = move-exception
            goto L14
        L11:
            r8 = move-exception
            r3 = -1
        L14:
            java.lang.String r7 = "c.b.a.ad.bri.do.mo.BridgeAppAd"
            java.lang.String r6 = "createDownloadModelForBridge"
            java.lang.String r5 = "java/lang/NumberFormatException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r7, r6, r5, r0)
            java.lang.String r0 = r8.getMessage()
            if (r0 == 0) goto L28
            r8.getMessage()
        L28:
            java.lang.String r5 = r9.LIZJ
            java.lang.String r0 = "game_room"
            boolean r6 = r0.equals(r5)
            com.ss.android.downloadad.api.download.AdDownloadModel$Builder r5 = new com.ss.android.downloadad.api.download.AdDownloadModel$Builder
            r5.<init>()
            boolean r0 = r9.LJIIL
            r5.setIsAd(r0)
            r5.setAdId(r3)
            java.util.List<java.lang.String> r0 = r9.LJJIJ
            r5.setClickTrackUrl(r0)
            if (r6 == 0) goto Lca
            r0 = 2
        L45:
            r5.setModelType(r0)
            java.lang.String r0 = r9.LIZLLL()
            r5.setLogExtra(r0)
            java.lang.String r0 = r9.LJIIJ
            r5.setDownloadUrl(r0)
            java.lang.String r0 = r9.LIZLLL
            r5.setPackageName(r0)
            java.lang.String r0 = r9.LJ
            r5.setAppName(r0)
            java.lang.String r0 = r9.LJIJJLI
            r5.setAppIcon(r0)
            org.json.JSONObject r0 = r9.LJIIJJI
            r5.setExtra(r0)
            r5.setExtraValue(r1)
            com.ss.android.download.api.model.QuickAppModel$Builder r1 = new com.ss.android.download.api.model.QuickAppModel$Builder
            r1.<init>()
            java.lang.String r0 = r9.LJI
            r1.setOpenUrl(r0)
            com.ss.android.download.api.model.QuickAppModel r0 = r1.build()
            r5.setQuickAppModel(r0)
            com.ss.android.download.api.model.DeepLink r3 = new com.ss.android.download.api.model.DeepLink
            java.lang.String r2 = r9.LJIJJ
            java.lang.String r1 = r9.LJJIII
            java.lang.String r0 = r9.LJJIIJ
            r3.<init>(r2, r1, r0)
            r5.setDeepLink(r3)
            int r0 = r9.LJJIIZ
            r5.setVersionCode(r0)
            if (r6 == 0) goto Lc7
            java.lang.String r4 = r9.LJIIJ
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto Lc5
            java.lang.String r0 = "/"
            int r3 = r4.lastIndexOf(r0)
            r0 = 45
            int r2 = r4.lastIndexOf(r0)
            java.lang.String r0 = ".apk"
            int r1 = r4.lastIndexOf(r0)
            int r0 = r4.length()
            if (r2 <= 0) goto Lc5
            if (r3 >= r2) goto Lc5
            if (r2 >= r1) goto Lc5
            if (r1 >= r0) goto Lc5
            int r0 = r2 + 1
            java.lang.String r0 = r4.substring(r0, r1)
        Lbd:
            r5.setVersionName(r0)
            com.ss.android.downloadad.api.download.AdDownloadModel r0 = r5.build()
            return r0
        Lc5:
            r0 = 0
            goto Lbd
        Lc7:
            java.lang.String r0 = r9.LJJIIJZLJL
            goto Lbd
        Lca:
            r0 = 0
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11WX.LIZIZ():com.ss.android.downloadad.api.download.AdDownloadModel");
    }

    public C11WX(int i) {
    }

    public final void LIZJ(JSONObject jSONObject) throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object obj;
        if (jSONObject == null) {
            return;
        }
        this.LIZIZ = jSONObject.optString("id", "");
        this.LIZJ = jSONObject.optString("source", "");
        jSONObject.optString("card_type", "");
        this.LIZLLL = jSONObject.optString("pkg_name", "");
        this.LJ = jSONObject.optString("name", "");
        this.LJFF = jSONObject.optString("icon", "");
        this.LJIIJ = jSONObject.optString("download_url", "");
        boolean z5 = true;
        if (jSONObject.optInt("is_ad", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIL = z;
        this.LJIILIIL = jSONObject.optString("log_extra", "");
        this.LJIILJJIL = jSONObject.optString("event_tag", "game_room_app_ad");
        this.LJIILL = jSONObject.optString("event_refer", "");
        this.LJIIJJI = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObject.optInt("support_multiple", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIILLIIL = z2;
        this.LJIIZILJ = jSONObject.optString("group_id", "");
        this.LJI = jSONObject.optString("quick_app_url", "");
        this.LJIJI = jSONObject.optInt("download_mode", 0);
        this.LJIJJ = jSONObject.optString("open_url", "");
        this.LJJIII = jSONObject.optString("web_url", "");
        this.LJJIIJ = jSONObject.optString("web_title", "");
        this.LJIJJLI = jSONObject.optString("source_avatar", "");
        this.LJIL = jSONObject.optInt("auto_open", 0);
        if (jSONObject.optInt("is_landing_page_ad", 0) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LJJ = z3;
        jSONObject.optInt("is_use_real_url", 0);
        if (jSONObject.optInt("disable_download_dialog", 1) == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.LJJI = z4;
        this.LJJIFFI = jSONObject.optInt("download_scene", -1);
        if (jSONObject.optInt("enable_click_event", 1) != 1) {
            z5 = false;
        }
        this.LJJII = z5;
        this.LJJIII = jSONObject.optString("web_url", "");
        this.LJJIIJ = jSONObject.optString("web_title", "");
        this.LJJIIZI = jSONObject.optBoolean("disable_show_compliance_dialog", false);
        this.LJJIIJZLJL = jSONObject.optString("version_name", "");
        this.LJJIIZ = jSONObject.optInt("version_code", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_track_url_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    obj = jSONArrayOptJSONArray.get(i);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.mo.BridgeAppAd", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
                    if (e.getMessage() != null) {
                        e.getMessage();
                    }
                    obj = null;
                }
                if (obj instanceof String) {
                    ((LinkedList) this.LJJIJ).add(obj);
                }
            }
        }
    }

    public static AdDownloadEventConfig LIZ(int i, String str, String str2) {
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setClickButtonTag(str);
        builder.setClickItemTag(str);
        builder.setClickStartLabel("click_start_detail");
        builder.setClickPauseLabel("click_pause_detail");
        builder.setClickContinueLabel("click_continue_detail");
        builder.setClickInstallLabel("click_install_detail");
        builder.setClickOpenLabel("click_open_detail");
        builder.setStorageDenyLabel("storage_deny_detail");
        builder.setRefer(str2);
        builder.setDownloadScene(i);
        builder.setIsEnableClickEvent(false);
        builder.setIsEnableNoChargeClickEvent(true);
        builder.setIsEnableV3Event(false);
        return builder.build();
    }
}
