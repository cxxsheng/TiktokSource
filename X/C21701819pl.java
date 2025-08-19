package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21701819pl implements InterfaceC19838312cs {
    public int LIZIZ = 1;
    public final Set<InterfaceC21706719qY> LIZ = new HashSet();

    public static void LIZLLL(C19838012cp c19838012cp) {
        String str = c19838012cp.LIZ;
        String value = Setting.LIZLLL().LJIIIIZZ.get().getValue();
        String strLJIIIIZZ = Setting.LIZLLL().LJIIIIZZ("sdk_upto_so_versioncode", "0620010001");
        HashMap map = new HashMap();
        map.put("code", str);
        map.put("source", value);
        map.put("upto_so", strLJIIIIZZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Settings] reportRequestResult: ");
        sb.append(map);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        EventStatistics.LIZLLL("ttweb_settings_request_pv", map, new HashMap());
    }

    public final void LIZJ(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsonConfigManager applyConfigByJsonObject in ");
        sb.append(((HashSet) this.LIZ).size());
        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        if (!C21701619pj.LJ().LIZJ(jSONObject)) {
            return;
        }
        boolean z = C21701619pj.LJ().LJI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("JsonConfigManager applyConfigByJsonObject ");
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
        synchronized (this.LIZ) {
            Iterator it = ((HashSet) this.LIZ).iterator();
            while (it.hasNext()) {
                InterfaceC21706719qY interfaceC21706719qY = (InterfaceC21706719qY) it.next();
                if (interfaceC21706719qY != null) {
                    interfaceC21706719qY.LIZIZ(jSONObject, z);
                } else {
                    it.remove();
                }
            }
        }
    }

    @Override // X.InterfaceC19838312cs
    public final void LIZIZ(C19838012cp c19838012cp) {
        JSONObject jSONObject;
        C21702119po.LJFF(EventType.SETTING_PULL_ERROR_OCCURRED);
        C21704019q7.LIZIZ("[Settings] Error when pulling settings.");
        LIZLLL(c19838012cp);
        if (!TTWebContext.LJJJJI.get()) {
            TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.edit().putBoolean("json_config_retry_flag", true).apply();
            Setting.LIZLLL().LJIILJJIL(Setting.RequestSource.RETRY);
            this.LIZIZ = Math.min((int) (this.LIZIZ * 2.0f), 60);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Settings] Retry after ");
            sb.append(this.LIZIZ);
            sb.append(" minutes.");
            C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            TTWebContext.LJIL(this.LIZIZ * 60 * 1000, new Runnable() { // from class: X.19qV
                @Override // java.lang.Runnable
                public final void run() {
                    C21701619pj.LJ().LJIIIZ();
                }
            });
        }
        TTWebContext.LJIIIZ().LIZLLL(6);
        synchronized (this.LIZ) {
            Iterator it = ((HashSet) this.LIZ).iterator();
            while (it.hasNext()) {
                InterfaceC21706719qY interfaceC21706719qY = (InterfaceC21706719qY) it.next();
                if (interfaceC21706719qY != null) {
                    try {
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("SettingStatusCode", c19838012cp.LIZ);
                            jSONObject.put("SettingErrorMsg", c19838012cp.LIZLLL);
                        } catch (JSONException e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.JsonConfigManager$JsonDownloadDelegate", "ofa", "org/json/JSONException", ProfileManager.VERSION);
                            interfaceC21706719qY.LIZ(jSONObject);
                        }
                    } catch (JSONException e2) {
                        e = e2;
                        jSONObject = null;
                    }
                    interfaceC21706719qY.LIZ(jSONObject);
                } else {
                    it.remove();
                }
            }
        }
    }

    @Override // X.InterfaceC19838312cs
    public final void LIZ(C19838012cp c19838012cp) throws JSONException {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            Object obj2 = new JSONObject(new String(c19838012cp.LIZIZ)).get("data");
            try {
                int i = Integer.parseInt(JSONObjectProtectorUtils.getString((JSONObject) obj2, "settings_time"));
                if (i > 0) {
                    jSONObject.put("settings_time", i);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.in.JsonConfigManager$ResponseHelper", "parserSettingsTime", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (obj2 != null && (obj = ((JSONObject) obj2).get("app")) != null && ((JSONObject) obj).length() > 0) {
                Iterator<String> itKeys = ((JSONObject) obj).keys();
                while (itKeys.hasNext()) {
                    jSONObject = C435640Gvv.LIZ(jSONObject, JSONObjectProtectorUtils.getJSONObject((JSONObject) obj, itKeys.next()));
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ly.we.in.JsonConfigManager$ResponseHelper", "parserResponse", "java/lang/Throwable", ProfileManager.VERSION);
            EventStatistics.LJ(EventType.JSON_OUT_FORMAT_ERROR, th2.toString());
            jSONObject = null;
        }
        SharedPreferences sharedPreferences = C21701619pj.LJ().LIZ;
        if (sharedPreferences == null) {
            C21704119q8.LIZLLL("getPredefinedJsonConfig: SharedPreferences is not initialized.");
        } else {
            try {
                C435640Gvv.LIZ(jSONObject, new JSONObject(sharedPreferences.getString("predefined_json_config", "")));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.JsonConfigManager", "getPredefinedJsonConfig", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (jSONObject.optBoolean("sdk_enable_differed_settings_upload", true)) {
            try {
                C21701619pj.LJ().LIZLLL(jSONObject);
                synchronized (TTWebContext.class) {
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ly.we.in.JsonConfigManager$JsonDownloadDelegate", "osu", "java/lang/Exception", ProfileManager.VERSION);
                C21704019q7.LIZJ("[Settings] Setting pull failed. ", e2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        LIZJ(jSONObject);
        C21702119po.LIZIZ.LIZIZ.edit().remove("settingError").apply();
        C21704019q7.LIZLLL("[Settings] Settings is pulled successfully.");
        LIZLLL(c19838012cp);
        if (!TTWebContext.LJJJJI.get()) {
            TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.edit().putBoolean("json_config_retry_flag", false).apply();
            this.LIZIZ = 1;
        }
    }
}
