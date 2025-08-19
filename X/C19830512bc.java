package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxConfig;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxHostInfo;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Lazy;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19830512bc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, String str3) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                C19836212cX.LIZ("BDLynxJsReporter", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                try {
                    Object objOpt = jSONObject2.opt("error");
                    if (objOpt != null) {
                        if (objOpt instanceof String) {
                            try {
                                jSONObject = new JSONObject((String) objOpt);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.sd.bdl1.rep1.bdl3", "mod3job", "org/json/JSONException", ProfileManager.VERSION);
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("type", "INTERNAL_RUNTIME_ERROR");
                                jSONObject3.put("value", objOpt);
                                JSONArray jSONArrayPut = new JSONArray().put(jSONObject3);
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("values", jSONArrayPut);
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, jSONObject4);
                                jSONObject = new JSONObject();
                                jSONObject.put("sentry", jSONObject5);
                                jSONObject.put("url", jSONObject2.opt("url"));
                            }
                            objOpt = jSONObject;
                        }
                    } else {
                        objOpt = new JSONObject();
                    }
                    if (objOpt instanceof JSONObject) {
                        JSONObject jSONObject6 = (JSONObject) objOpt;
                        jSONObject6.put("bid", "bdlynx_core");
                        jSONObject6.put("context", "{}");
                        jSONObject6.put("ev_type", "jserr");
                        jSONObject6.put("hostname", "");
                        String strOptString = jSONObject6.optString("pid");
                        if (strOptString == null || strOptString.length() == 0) {
                            jSONObject6.put("pid", "INTERNAL_ERROR");
                        }
                        jSONObject6.put("protocol", "file://");
                        jSONObject6.put("sample_rate", ProfileManager.VERSION);
                        jSONObject6.put("slardar_session_id", C1292070jcQ.LIZIZ());
                        Lazy lazy = BDLynxHostInfo.LIZ;
                        jSONObject6.put("slardar_web_id", ((InterfaceC19830712be) lazy.getValue()).getDeviceId());
                        jSONObject6.put("timestamp", System.currentTimeMillis());
                        JSONObject jSONObjectOptJSONObject = jSONObject6.optJSONObject("sentry");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                            jSONObject6.put("sentry", jSONObjectOptJSONObject);
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("tags");
                        if (jSONObjectOptJSONObject2 == null) {
                            jSONObjectOptJSONObject2 = new JSONObject();
                            jSONObjectOptJSONObject.put("tags", jSONObjectOptJSONObject2);
                            jSONObjectOptJSONObject2.put("jscrash", true);
                        }
                        jSONObjectOptJSONObject2.put("app_type", "card");
                        jSONObjectOptJSONObject2.put("did", ((InterfaceC19830712be) lazy.getValue()).getDeviceId());
                        jSONObjectOptJSONObject2.put("aid", ((InterfaceC19830712be) lazy.getValue()).getAppId());
                        jSONObjectOptJSONObject2.put("app_name", ((InterfaceC19830712be) lazy.getValue()).getAppName());
                        jSONObjectOptJSONObject2.put("group_id", str2);
                        jSONObjectOptJSONObject2.put("card_id", str3);
                        jSONObjectOptJSONObject2.put("native_lynx_sdk_version", C19834512cG.LIZ);
                        jSONObjectOptJSONObject2.put("native_bdlynx_sdk_version", "3.3.4-pgo");
                        jSONObjectOptJSONObject2.put("system", "android");
                        ((InterfaceC19830812bf) BDLynxConfig.LIZ.getValue()).LIZ();
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sd.bdl1.rep1.bdl3", "mod3job", "org/json/JSONException", ProfileManager.VERSION);
                }
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.sd.bdl1.rep1.bdl3", "pajob", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
