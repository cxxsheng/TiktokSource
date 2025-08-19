package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11We, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19555711We {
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
    public boolean LJJIFFI;
    public int LJJII;
    public boolean LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public String LJJIIZ;
    public int LJJIIZI;
    public boolean LJJIJ;
    public final List<String> LJJIJIIJI = new LinkedList();

    public void LJFF(AdDownloadEventConfig.Builder builder) {
    }

    public void LJI(AdDownloadEventConfig.Builder builder) {
    }

    public final String LJ() {
        if (TextUtils.isEmpty(this.LJIILIIL)) {
            return "";
        }
        return this.LJIILIIL;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.downloadad.api.download.AdDownloadModel LIZIZ() {
        /*
            r9 = this;
            r1 = -1
            java.lang.String r0 = r9.LIZIZ     // Catch: java.lang.Exception -> L19
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L19
            long r3 = r0.longValue()     // Catch: java.lang.Exception -> L19
            java.lang.String r0 = r9.LJIIZILJ     // Catch: java.lang.Exception -> L17
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L17
            long r1 = r0.longValue()     // Catch: java.lang.Exception -> L17
            goto L27
        L17:
            r8 = move-exception
            goto L1c
        L19:
            r8 = move-exception
            r3 = -1
        L1c:
            java.lang.String r7 = "c.b.ie.a.rif.ini2.ha.BridgeAppAd"
            java.lang.String r6 = "createDownloadModelForBridge"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r7, r6, r5, r0)
        L27:
            java.lang.String r5 = r9.LIZJ
            java.lang.String r0 = "game_room"
            boolean r6 = r0.equals(r5)
            com.ss.android.downloadad.api.download.AdDownloadModel$Builder r5 = new com.ss.android.downloadad.api.download.AdDownloadModel$Builder
            r5.<init>()
            boolean r0 = r9.LJIIL
            r5.setIsAd(r0)
            r5.setAdId(r3)
            java.util.List<java.lang.String> r0 = r9.LJJIJIIJI
            r5.setClickTrackUrl(r0)
            if (r6 == 0) goto Lc9
            r0 = 2
        L44:
            r5.setModelType(r0)
            java.lang.String r0 = r9.LJ()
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
            java.lang.String r1 = r9.LJJIIJ
            java.lang.String r0 = r9.LJJIIJZLJL
            r3.<init>(r2, r1, r0)
            r5.setDeepLink(r3)
            int r0 = r9.LJJIIZI
            r5.setVersionCode(r0)
            if (r6 == 0) goto Lc6
            java.lang.String r4 = r9.LJIIJ
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto Lc4
            java.lang.String r0 = "/"
            int r3 = r4.lastIndexOf(r0)
            r0 = 45
            int r2 = r4.lastIndexOf(r0)
            java.lang.String r0 = ".apk"
            int r1 = r4.lastIndexOf(r0)
            int r0 = r4.length()
            if (r2 <= 0) goto Lc4
            if (r3 >= r2) goto Lc4
            if (r2 >= r1) goto Lc4
            if (r1 >= r0) goto Lc4
            int r0 = r2 + 1
            java.lang.String r0 = r4.substring(r0, r1)
        Lbc:
            r5.setVersionName(r0)
            com.ss.android.downloadad.api.download.AdDownloadModel r0 = r5.build()
            return r0
        Lc4:
            r0 = 0
            goto Lbc
        Lc6:
            java.lang.String r0 = r9.LJJIIZ
            goto Lbc
        Lc9:
            r0 = 0
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19555711We.LIZIZ():com.ss.android.downloadad.api.download.AdDownloadModel");
    }

    public final void LIZLLL(JSONObject jSONObject) throws JSONException {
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
        this.LIZJ = jSONObject.optString("source", null);
        jSONObject.optString("card_type", null);
        this.LIZLLL = jSONObject.optString("pkg_name", null);
        this.LJ = jSONObject.optString("name", null);
        this.LJIIJ = jSONObject.optString("download_url", null);
        boolean z6 = true;
        if (jSONObject.optInt("is_ad", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIL = z;
        this.LJIILIIL = jSONObject.optString("log_extra", null);
        this.LJIILJJIL = jSONObject.optString("event_tag", "game_room_app_ad");
        this.LJIILL = jSONObject.optString("event_refer", null);
        this.LJIIJJI = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObject.optInt("support_multiple", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIILLIIL = z2;
        this.LJIIZILJ = jSONObject.optString("group_id", null);
        this.LJI = jSONObject.optString("quick_app_url", "");
        this.LJIJI = jSONObject.optInt("download_mode", 0);
        this.LJIJJ = jSONObject.optString("open_url", null);
        this.LJJIIJ = jSONObject.optString("web_url", "");
        this.LJJIIJZLJL = jSONObject.optString("web_title", "");
        this.LJIJJLI = jSONObject.optString("source_avatar", null);
        this.LJIL = jSONObject.optInt("auto_open", 0);
        if (jSONObject.optInt("is_landing_page_ad", 0) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LJJ = z3;
        if (jSONObject.optInt("is_use_real_url", 0) == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.LJJI = z4;
        if (jSONObject.optInt("disable_download_dialog", 1) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.LJJIFFI = z5;
        this.LJJII = jSONObject.optInt("download_scene", -1);
        if (jSONObject.optInt("enable_click_event", 1) != 1) {
            z6 = false;
        }
        this.LJJIII = z6;
        this.LJJIIJ = jSONObject.optString("web_url", "");
        this.LJJIIJZLJL = jSONObject.optString("web_title", "");
        this.LJJIJ = jSONObject.optBoolean("disable_show_compliance_dialog", false);
        this.LJJIIZ = jSONObject.optString("version_name", "");
        this.LJJIIZI = jSONObject.optInt("version_code", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_track_url_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    obj = jSONArrayOptJSONArray.get(i);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ha.BridgeAppAd", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    obj = null;
                }
                if (obj instanceof String) {
                    ((LinkedList) this.LJJIJIIJI).add(obj);
                }
            }
        }
    }

    public void LIZJ(C1548480qHz c1548480qHz, C1545410qD2 c1545410qD2) {
        int iIntValue;
        boolean z;
        int iIntValue2;
        if (c1548480qHz == null) {
            return;
        }
        this.LIZIZ = c1548480qHz.LJII().getValue();
        this.LJIJ = c1548480qHz.LJIIJJI();
        this.LJIILIIL = c1548480qHz.LJIILIIL();
        this.LIZLLL = c1548480qHz.LJIIIZ();
        this.LJIIJ = c1548480qHz.LJIIJ();
        this.LJ = c1548480qHz.LJIIIIZZ();
        StringParam stringParam = c1548480qHz.LJIJI;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadAppIcon");
        }
        String value = stringParam.getValue();
        String str = "";
        if (value == null) {
            value = "";
        }
        this.LJFF = value;
        StringParam stringParam2 = c1548480qHz.LJIJJLI;
        if (stringParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadAppExtra");
        }
        stringParam2.getValue();
        IntegerParam integerParam = c1548480qHz.LJJIIZI;
        if (integerParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadMode");
        }
        if (integerParam.getValue() != null) {
            IntegerParam integerParam2 = c1548480qHz.LJJIIZI;
            if (integerParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadMode");
            }
            iIntValue = integerParam2.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        this.LJIJI = iIntValue;
        BooleanParam booleanParam = c1548480qHz.LJJIJLIJ;
        if (booleanParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multipleDownload");
        }
        if (booleanParam.getValue() == Boolean.TRUE) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILLIIL = z;
        this.LJI = c1548480qHz.LJIILL();
        IntegerParam integerParam3 = c1548480qHz.LJJIJ;
        if (integerParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkMode");
        }
        if (integerParam3.getValue() != null) {
            IntegerParam integerParam4 = c1548480qHz.LJJIJ;
            if (integerParam4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkMode");
            }
            iIntValue2 = integerParam4.getValue().intValue();
        } else {
            iIntValue2 = 0;
        }
        this.LJIIIZ = iIntValue2;
        String value2 = null;
        if (c1545410qD2 != null) {
            StringParam stringParam3 = c1545410qD2.LJJ;
            if (stringParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bundleWebTitle");
            }
            value2 = stringParam3.getValue();
        }
        StringParam stringParam4 = c1548480qHz.LJJIJIIJIL;
        if (stringParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bundleOpenUrl");
        }
        String value3 = stringParam4.getValue();
        StringParam stringParam5 = c1548480qHz.LJJIJIL;
        if (stringParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bundleWebUrl");
        }
        this.LJII = new DeepLink(value3, stringParam5.getValue(), value2);
        StringParam stringParam6 = c1548480qHz.LJJIJIIJI;
        if (stringParam6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appAdEvent");
        }
        String value4 = stringParam6.getValue();
        if (value4 != null) {
            str = value4;
        }
        this.LJIIIIZZ = str;
        try {
            JSONArray jSONArray = new JSONArray(c1548480qHz.LJIILLIIL());
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    ((LinkedList) this.LJJIJIIJI).add(JSONArrayProtectorUtils.getString(jSONArray, i));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ha.BridgeAppAd", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.ini2.ha.BridgeAppAd", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        try {
            this.LIZ = Long.parseLong(this.LIZIZ);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.a.rif.ini2.ha.BridgeAppAd", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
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
