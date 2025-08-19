package X;

import O.O;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21701619pj {
    public static volatile C21701619pj LJII;
    public static String LJIIIIZZ;
    public static String LJIIIZ;
    public SharedPreferences LIZ;
    public C21701819pl LIZIZ;
    public JSONObject LIZJ;
    public volatile int LIZLLL = -1;
    public C21702019pn LJ;
    public Map<String, Integer> LJFF;
    public boolean LJI;

    public static C21701619pj LJ() {
        if (LJII == null) {
            synchronized (C21701619pj.class) {
                if (LJII == null) {
                    LJII = new C21701619pj();
                }
            }
        }
        return LJII;
    }

    public final void LJIIIZ() {
        Setting.RequestSource requestSource;
        LJIIIIZZ();
        if (TTWebContext.LJJJJI.get() && (requestSource = Setting.LIZLLL().LJIIIIZZ.get()) != Setting.RequestSource.PUSH_ASYNC && requestSource != Setting.RequestSource.PUSH_SYNC) {
            TTWebContext.LJIL(Setting.LIZLLL().LJ(20, "sdk_setting_pull_interval_mins") * 60 * 1000, new Runnable() { // from class: X.19qE
                @Override // java.lang.Runnable
                public final void run() {
                    C21701619pj c21701619pj = this.a;
                    c21701619pj.getClass();
                    Setting.LIZLLL().LJIILJJIL(Setting.RequestSource.LOOP);
                    c21701619pj.LJIIIZ();
                }
            });
        }
    }

    public final boolean LIZIZ() {
        C21701719pk c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI;
        if (c21701719pk == null) {
            return true;
        }
        try {
            C21702019pn c21702019pn = this.LJ;
            if (c21702019pn != null) {
                this.LIZJ.putOpt("sdk_app_id", c21702019pn.LJ);
            }
            c21701719pk.setJsonObject(this.LIZJ);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.in.JsonConfigManager", "applyToEngine", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JsonConfigManager::applyToEngine: ");
            sb.append(th.toString());
            C21695619ol.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("applyToEngine: Failed to invoke setJsonObject. ");
            sb2.append(th.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb2));
            return false;
        }
    }

    public final JSONObject LJFF() {
        if (C21699719pQ.LIZ) {
            this.LIZJ = C21699719pQ.LIZ();
        } else {
            JSONObject jSONObject = this.LIZJ;
            if (jSONObject != null) {
                return jSONObject;
            }
            SharedPreferences sharedPreferences = this.LIZ;
            JSONObject jSONObject2 = null;
            if (sharedPreferences == null) {
                C21704119q8.LIZLLL("getJsonObjectFromSharedPreferences: SharedPreferences is not initialized.");
            } else {
                String string = sharedPreferences.getString("json_config", null);
                if (string == null) {
                    C21704119q8.LIZLLL("getJsonObjectFromSharedPreferences: There is no json in SharedPrefernces.");
                } else {
                    try {
                        jSONObject2 = new JSONObject(string);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.in.JsonConfigManager", "getJsonObjectFromSharedPreferences", "org/json/JSONException", ProfileManager.VERSION);
                        C21695619ol.LIZ(O.C("JsonConfigManager::getJsonObjectFromSharedPreferences: ", e.toString()));
                        C21704119q8.LIZIZ("getJsonObjectFromSharedPreferences: Failed to create JsonObject from SharedPreferences.");
                    }
                }
            }
            this.LIZJ = jSONObject2;
        }
        return this.LIZJ;
    }

    public final void LJIIIIZZ() {
        if (this.LJ == null) {
            if (C21699719pQ.LIZ || !TTWebContext.LJJ) {
                if (Setting.LJIIIZ) {
                    TTWebContext.LJIIIZ().LIZLLL(4);
                }
                TTWebContext.LJIIIZ().LIZLLL(5);
            }
            C21702119po.LJFF(EventType.SETTING_INIT_ERROR);
        }
        if (this.LIZIZ != null && this.LJ != null) {
            String strLIZIZ = null;
            if (TextUtils.isEmpty(null)) {
                strLIZIZ = this.LJ.LIZIZ();
            }
            String strLIZ = this.LJ.LIZ(strLIZIZ);
            LJIIIIZZ = strLIZ;
            C21701819pl c21701819pl = this.LIZIZ;
            c21701819pl.getClass();
            synchronized (TTWebContext.class) {
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Settings] Start pulling settings through SDK. Url:");
            sb.append(strLIZ);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            C19838112cq c19838112cq = new C19838112cq(strLIZ);
            C19837912co c19837912co = new C19837912co();
            c19837912co.LIZ = c21701819pl;
            C19838812cx.LIZ().LIZ(c19838112cq, c19837912co);
        }
    }

    public final void LJIIJ() {
        try {
            Map<String, Integer> map = this.LJFF;
            if (map == null) {
                this.LJFF = new ConcurrentHashMap();
            } else {
                ((ConcurrentHashMap) map).clear();
            }
            String strOptString = "";
            synchronized (this) {
                JSONObject jSONObjectLJFF = LJFF();
                if (jSONObjectLJFF != null) {
                    strOptString = jSONObjectLJFF.optString("process_feature", "");
                }
            }
            for (String str : strOptString.split(";")) {
                String[] strArrSplit = str.split("#", 2);
                if (strArrSplit.length == 2) {
                    ((ConcurrentHashMap) this.LJFF).put(strArrSplit[0], Integer.valueOf(strArrSplit[1]));
                } else {
                    ((ConcurrentHashMap) this.LJFF).put(strArrSplit[0], 0);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.JsonConfigManager", "updateProcessFeatureMap", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateProcessFeatureMap error:");
            sb.append(e.toString());
            C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
        }
    }

    public final void LIZ(InterfaceC21706719qY interfaceC21706719qY) {
        C21701819pl c21701819pl = this.LIZIZ;
        if (c21701819pl != null) {
            if (interfaceC21706719qY == null) {
                c21701819pl.getClass();
                return;
            }
            synchronized (c21701819pl.LIZ) {
                ((HashSet) c21701819pl.LIZ).add(interfaceC21706719qY);
            }
        }
    }

    public final void LJI(JSONObject jSONObject) {
        if (this.LIZ == null) {
            C21704119q8.LIZIZ("saveJsonStringsToSharedPreferences: SharedPreferences is not initialized.");
            return;
        }
        C21704119q8.LIZLLL("saveJsonStringsToSharedPreferences save to sharedPreference.");
        try {
            this.LIZ.edit().putString("json_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.JsonConfigManager", "saveJsonStringsToSharedPreferences", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJII(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsonConfigManager setSettingLocal mDelegate ");
        sb.append(this.LIZIZ);
        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        if (this.LIZIZ != null) {
            try {
                this.LIZIZ.LIZJ(new JSONObject(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.JsonConfigManager", "setSettingLocal", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZIZ("Local setting failed!!");
            }
        }
    }

    public final boolean LIZJ(JSONObject jSONObject) {
        synchronized (this) {
            this.LIZJ = null;
            this.LJI = false;
            if (jSONObject != null) {
                if (C21699719pQ.LIZ) {
                    this.LIZJ = C21699719pQ.LIZ();
                } else {
                    this.LIZJ = jSONObject;
                }
                this.LJI = true;
                C21704119q8.LIZLLL("applyToEngineByJsonString: create JsonObject from config file successfully.");
            }
            if (this.LIZJ != null) {
                LJI(jSONObject);
                LJIIJ();
                return LIZIZ();
            }
            C21704119q8.LIZLLL("applyToEngineByJsonString: Won't apply JsonObject to engine.");
            return false;
        }
    }

    public final void LIZLLL(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = this.LIZJ;
        if (jSONObject3 != null && jSONObject3.length() != 0 && jSONObject.length() != 0) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!this.LIZJ.has(next)) {
                        jSONObject2.put(next, jSONObject.get(next));
                    } else if (!jSONObject.isNull(next) || !this.LIZJ.isNull(next)) {
                        if (jSONObject.isNull(next)) {
                            jSONObject2.put(next, JSONObject.NULL);
                        } else if (this.LIZJ.isNull(next)) {
                            jSONObject2.put(next, jSONObject.get(next));
                        } else if (!next.equals("settings_time")) {
                            Object objOpt = this.LIZJ.opt(next);
                            Object objOpt2 = jSONObject.opt(next);
                            if (!TextUtils.equals(String.valueOf(objOpt), String.valueOf(objOpt2))) {
                                jSONObject2.put(next, objOpt2);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.JsonConfigManager", "doDiff", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
