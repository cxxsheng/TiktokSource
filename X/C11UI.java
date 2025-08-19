package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11UI, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11UI implements C11UM {
    public long LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public C11UK LJII;
    public List<String> LJIIIIZZ;
    public JSONObject LJIIIZ;
    public String LJIIJ;
    public List<String> LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public Map<String, String> LJIILL;
    public boolean LJIJI;
    public JSONObject LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public boolean LJJ;
    public int LJJI;
    public String LJJIFFI;
    public C11UG LJJII;
    public boolean LJJIII;
    public String LJJIIJ;
    public long LJJIIJZLJL;
    public String LJJIIZI;
    public String LJJIJ;
    public boolean LJJIJIIJI;
    public int LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public long LJJIL;
    public long LJJIZ;
    public long LJJJ;
    public int LJJJI;
    public long LJJJJ;
    public String LJJJJI;
    public JSONObject LJJJJJL;
    public String LJJJJL;
    public String LJJJJLI;
    public BizLineType LJJJJLL;
    public boolean LJIILLIIL = true;
    public boolean LJIIZILJ = true;
    public boolean LJIJ = true;
    public int LJJIIZ = 2;
    public boolean LJJIJIIJIL = true;
    public int LJJJIL = 1;
    public boolean LJJJJIZL = true;
    public int LJJJJJ = -1;

    @Override // X.C11UM
    public final boolean distinctDir() {
        return this.LJJIJIIJI;
    }

    @Override // X.C11UM
    public final boolean enablePause() {
        return this.LJJIJIIJIL;
    }

    @Override // X.C11UM
    public final String getAppIcon() {
        return this.LJI;
    }

    @Override // X.C11UM
    public final BizLineType getBizLineType() {
        return this.LJJJJLL;
    }

    @Override // X.C11UM
    public final int getCallScene() {
        return this.LJJIJIL;
    }

    @Override // X.C11UM
    public final C11UK getDeepLink() {
        return this.LJII;
    }

    @Override // X.C11UM
    public final JSONObject getDownloadSettings() {
        return this.LJIJJ;
    }

    @Override // X.C11UM
    public final String getDownloadUrl() {
        return this.LJIIJ;
    }

    @Override // X.C11UM
    public final JSONObject getExtra() {
        return this.LJIIIZ;
    }

    @Override // X.C11UM
    public final String getFilePath() {
        return this.LJIJJLI;
    }

    @Override // X.C11UM
    public final long getId() {
        return this.LIZ;
    }

    @Override // X.C11UM
    public final String getLogExtra() {
        return this.LJ;
    }

    @Override // X.C11UM
    public final int getModelType() {
        return this.LIZLLL;
    }

    @Override // X.C11UM
    public final String getName() {
        return this.LJIILIIL;
    }

    @Override // X.C11UM
    public final String getPackageName() {
        return this.LJFF;
    }

    @Override // X.C11UM
    public final C11UG getQuickAppModel() {
        return this.LJJII;
    }

    @Override // X.C11UM
    public final int getVersionCode() {
        return this.LJJI;
    }

    @Override // X.C11UM
    public final String getVersionName() {
        return this.LJJIFFI;
    }

    @Override // X.C11UM
    public final boolean isAd() {
        return this.LIZJ;
    }

    @Override // X.C11UM
    public final boolean isNeedWifi() {
        return this.LJIJI;
    }

    @Override // X.C11UM
    public final boolean isShowToast() {
        return this.LJIILLIIL;
    }

    @Override // X.C11UM
    public final String getComplianceData() {
        String strOptString;
        if (this.LIZJ && TextUtils.isEmpty(this.LJJJJI)) {
            String str = this.LJ;
            if (TextUtils.isEmpty(str)) {
                C11XO.LIZJ().LIZ();
            } else {
                try {
                    strOptString = new JSONObject(str).optString("compliance_data");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.api.ut.ToolUtils", "getComplianceDataFromLogExtra", "org/json/JSONException", ProfileManager.VERSION);
                    C11XO.LIZJ().monitorException(false, true, e, "parseComplianceData error");
                }
                this.LJJJJI = strOptString;
                this.LJJJJIZL = true;
            }
            strOptString = "";
            this.LJJJJI = strOptString;
            this.LJJJJIZL = true;
        }
        return this.LJJJJI;
    }

    public final JSONObject LIZIZ() throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.LIZ);
            int i10 = 1;
            if (this.LIZJ) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_ad", i);
            jSONObject.putOpt("model_type", Integer.valueOf(this.LIZLLL));
            jSONObject.putOpt("mime_type", this.LJIILJJIL);
            jSONObject.putOpt("ext_value", Long.valueOf(this.LIZIZ));
            jSONObject.putOpt("log_extra", this.LJ);
            jSONObject.putOpt(Constants.PACKAGE_NAME, this.LJFF);
            jSONObject.putOpt("download_url", this.LJIIJ);
            jSONObject.putOpt("app_name", this.LJIILIIL);
            jSONObject.putOpt("app_icon", this.LJI);
            if (this.LJIILLIIL) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.putOpt("is_show_toast", Integer.valueOf(i2));
            if (this.LJIIZILJ) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.putOpt("show_notification", Integer.valueOf(i3));
            if (this.LJIJI) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            jSONObject.put("need_wifi", i4);
            jSONObject.put("md5", this.LJJIIJ);
            jSONObject.put("expect_file_length", this.LJJIIJZLJL);
            if (this.LJJ) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            jSONObject.put("independent_process", i5);
            jSONObject.put("version_code", this.LJJI);
            jSONObject.putOpt("version_name", this.LJJIFFI);
            jSONObject.putOpt("file_path", this.LJIJJLI);
            jSONObject.putOpt("file_name", this.LJIL);
            jSONObject.putOpt("notification_jump_url", this.LJIIL);
            if (this.LJJIII) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            jSONObject.putOpt("auto_install_without_notify", Integer.valueOf(i6));
            jSONObject.putOpt("executor_group", Integer.valueOf(this.LJJIIZ));
            jSONObject.putOpt("start_toast", this.LJJIIZI);
            jSONObject.putOpt("sdk_monitor_scene", this.LJJIJ);
            if (this.LJIJ) {
                i7 = 1;
            } else {
                i7 = 0;
            }
            jSONObject.putOpt("auto_install", Integer.valueOf(i7));
            if (this.LJJIJIIJI) {
                i8 = 1;
            } else {
                i8 = 0;
            }
            jSONObject.putOpt("distinct_dir", Integer.valueOf(i8));
            if (this.LJJIJIIJIL) {
                i9 = 1;
            } else {
                i9 = 0;
            }
            jSONObject.putOpt("enable_pause", Integer.valueOf(i9));
            jSONObject.putOpt("call_scene", Integer.valueOf(this.LJJIJIL));
            jSONObject.putOpt("ignore_intercept", Boolean.valueOf(this.LJJIJLIJ));
            jSONObject.putOpt("compliance_data", this.LJJJJI);
            jSONObject.putOpt("installed_date", Long.valueOf(this.LJJIL));
            jSONObject.putOpt("download_start_date", Long.valueOf(this.LJJIZ));
            jSONObject.putOpt("download_finish_date", Long.valueOf(this.LJJJ));
            jSONObject.putOpt("has_do_installation", Integer.valueOf(this.LJJJI));
            if (!this.LJJIJL) {
                i10 = 0;
            }
            jSONObject.putOpt("is_download_management", Integer.valueOf(i10));
            jSONObject.putOpt("taskkey_call_scene", Integer.valueOf(this.LJJJJJ));
            jSONObject.putOpt("order_id", this.LJJJJLI);
            jSONObject.putOpt("biz_line_type", this.LJJJJLL);
            Object obj = this.LJJJJJL;
            if (obj != null) {
                jSONObject.putOpt("taskkey_object", obj);
            }
            jSONObject.putOpt("download_handler_taskkey", this.LJJJJL);
            Object obj2 = this.LJIJJ;
            if (obj2 != null) {
                jSONObject.put("download_settings", obj2);
            }
            List<String> list = this.LJIIJJI;
            if (list != null && !list.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (String str : this.LJIIJJI) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray.put(str);
                    }
                }
                jSONObject.put("backup_urls", jSONArray);
            }
            C11UK c11uk = this.LJII;
            if (c11uk != null) {
                if (!TextUtils.isEmpty(c11uk.LIZJ)) {
                    jSONObject.put("open_url", this.LJII.LIZJ);
                }
                if (!TextUtils.isEmpty(this.LJII.LIZIZ)) {
                    jSONObject.put("web_url", this.LJII.LIZIZ);
                }
            }
            C11UG c11ug = this.LJJII;
            if (c11ug != null) {
                jSONObject.putOpt("quick_app_url", c11ug.LIZ);
            }
            List<String> list2 = this.LJIIIIZZ;
            if (list2 != null && !list2.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = this.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("click_track_urls", jSONArray2);
            }
            Object obj3 = this.LJIIIZ;
            if (obj3 != null) {
                jSONObject.put(MiPushMessage.KEY_EXTRA, obj3);
            }
            Map<String, String> map = this.LJIILL;
            if (map != null && !map.isEmpty()) {
                JSONArray jSONArray3 = new JSONArray();
                JSONArray jSONArray4 = new JSONArray();
                for (Map.Entry<String, String> entry : this.LJIILL.entrySet()) {
                    jSONArray3.put(entry.getKey());
                    jSONArray4.put(entry.getKey());
                }
                jSONObject.put("header_keys", jSONArray3);
                jSONObject.put("header_values", jSONArray4);
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.downloadad.api.do.AppDownloadModel", "tj", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "AdDownloadModel toJson");
        }
        return jSONObject;
    }

    @Override // X.C11UM
    public final C11UI setFilePath(String str) {
        this.LJIJJLI = str;
        return this;
    }

    public static C11UI LIZ(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        if (jSONObject == null) {
            return null;
        }
        C11P8 c11p8 = new C11P8();
        try {
            c11p8.LIZ.LIZ = C11UP.LJ(jSONObject, "id");
            boolean z11 = true;
            if (jSONObject.optInt("is_ad", 1) == 1) {
                z = true;
            } else {
                z = false;
            }
            c11p8.LIZ.LIZJ = z;
            c11p8.LIZ.LIZLLL = jSONObject.optInt("model_type");
            c11p8.LIZ.LJIILJJIL = jSONObject.optString("mime_type");
            c11p8.LIZ.LIZIZ = C11UP.LJ(jSONObject, "ext_value");
            c11p8.LIZ.LJ = jSONObject.optString("log_extra");
            c11p8.LIZ.LJFF = jSONObject.optString(Constants.PACKAGE_NAME);
            c11p8.LIZ.LJIIJ = jSONObject.optString("download_url");
            c11p8.LIZ.LJIILIIL = jSONObject.optString("app_name");
            c11p8.LIZ.LJI = jSONObject.optString("app_icon");
            if (jSONObject.optInt("is_show_toast", 1) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            c11p8.LIZ.LJIILLIIL = z2;
            if (jSONObject.optInt("show_notification", 1) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            c11p8.LIZ.LJIIZILJ = z3;
            c11p8.LIZ.LJJIIZ = jSONObject.optInt("executor_group");
            if (jSONObject.optInt("need_wifi") == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            c11p8.LIZ.LJIJI = z4;
            c11p8.LIZ.LJJIIJ = jSONObject.optString("md5");
            c11p8.LIZ.LJJIIJZLJL = jSONObject.optLong("expect_file_length");
            if (jSONObject.optInt("independent_process") == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            c11p8.LIZ.LJJ = z5;
            c11p8.LIZ.LJJI = jSONObject.optInt("version_code");
            c11p8.LIZ.LJJIFFI = jSONObject.optString("version_name");
            c11p8.LIZ.LJIJJLI = jSONObject.optString("file_path");
            c11p8.LIZ.LJIL = jSONObject.optString("file_name");
            c11p8.LIZ.LJIIL = jSONObject.optString("notification_jump_url");
            if (jSONObject.optInt("auto_install_without_notify") == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            c11p8.LIZ.LJJIII = z6;
            c11p8.LIZ.LJIJJ = jSONObject.optJSONObject("download_settings");
            c11p8.LIZ.LJIIIZ = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            c11p8.LIZ.LJJIIZI = jSONObject.optString("start_toast");
            c11p8.LIZ.LJJIJ = jSONObject.optString("sdk_monitor_scene");
            if (jSONObject.optInt("auto_install", 1) == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            c11p8.LIZ.LJIJ = z7;
            if (jSONObject.optInt("distinct_dir") == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            c11p8.LIZ.LJJIJIIJI = z8;
            if (jSONObject.optInt("enable_pause", 1) == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            c11p8.LIZ.LJJIJIIJIL = z9;
            c11p8.LIZ.LJJIJIL = jSONObject.optInt("call_scene", 0);
            if (jSONObject.optInt("ignore_intercept", 0) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            c11p8.LIZ.LJJIJLIJ = z10;
            c11p8.LIZ.LJJJJI = jSONObject.optString("compliance_data");
            c11p8.LIZ.LJJIL = jSONObject.optLong("installed_date");
            c11p8.LIZ.LJJIZ = jSONObject.optLong("download_start_date");
            c11p8.LIZ.LJJJ = jSONObject.optLong("download_finish_date");
            c11p8.LIZ.LJJJI = jSONObject.optInt("has_do_installation", 0);
            if (jSONObject.optInt("is_download_management", 0) != 1) {
                z11 = false;
            }
            c11p8.LIZ.LJJIJL = z11;
            c11p8.LIZ.LJJJJJ = jSONObject.optInt("taskkey_call_scene", -1);
            c11p8.LIZ.LJJJJJL = jSONObject.optJSONObject("taskkey_object");
            c11p8.LIZ.LJJJJL = jSONObject.optString("download_handler_taskkey");
            c11p8.LIZ.LJJJJLI = jSONObject.optString("order_id");
            c11p8.LIZ.LJII = new C11UK(jSONObject.optString("open_url"), jSONObject.optString("web_url"));
            String strOptString = jSONObject.optString("quick_app_url");
            if (!TextUtils.isEmpty(strOptString)) {
                C11UH c11uh = new C11UH();
                c11uh.LIZ = strOptString;
                c11p8.LIZ.LJJII = new C11UG(c11uh);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_track_urls");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i));
                }
                c11p8.LIZ.LJIIIIZZ = arrayList;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("header_keys");
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("header_values");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray3 != null) {
                HashMap map = new HashMap();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    map.put(jSONArrayOptJSONArray2.optString(i2), jSONArrayOptJSONArray3.optString(i2));
                }
                c11p8.LIZ.LJIILL = map;
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("backup_urls");
            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < jSONArrayOptJSONArray4.length(); i3++) {
                    arrayList2.add(jSONArrayOptJSONArray4.optString(i3));
                }
                c11p8.LIZ.LJIIJJI = arrayList2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.downloadad.api.do.AppDownloadModel", "fj", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "AdDownloadModel fromJson");
        }
        return c11p8.LIZ;
    }
}
