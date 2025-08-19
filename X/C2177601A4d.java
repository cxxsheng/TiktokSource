package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.config.AppConfig;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177601A4d {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static final AtomicBoolean LJFF = new AtomicBoolean(true);
    public static final List<String> LJI = new CopyOnWriteArrayList();

    public static void LIZ(Object obj) {
        JSONObject jSONObjectOptJSONObject;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        try {
            if (obj instanceof C1281150jKo) {
                JSONObject jSONObjectLIZ = ((C1281150jKo) obj).LIZ();
                if (jSONObjectLIZ != null) {
                    jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("data");
                } else {
                    return;
                }
            } else if ((obj instanceof JSONObject) && !((JSONObject) obj).isNull("data")) {
                jSONObjectOptJSONObject = ((JSONObject) obj).optJSONObject("data");
            } else {
                jSONObjectOptJSONObject = (JSONObject) obj;
            }
            if (jSONObjectOptJSONObject != null) {
                AtomicBoolean atomicBoolean = LIZ;
                boolean z9 = true;
                if (jSONObjectOptJSONObject.optInt("enable_json_wrapper") > 0) {
                    z = true;
                } else {
                    z = false;
                }
                atomicBoolean.set(z);
                AtomicBoolean atomicBoolean2 = LIZIZ;
                if (jSONObjectOptJSONObject.optInt("enable_tnc_jsonopt") > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                atomicBoolean2.set(z2);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cronet_fallback_config");
                if (jSONObjectOptJSONObject2 != null) {
                    AtomicBoolean atomicBoolean3 = LIZJ;
                    if (jSONObjectOptJSONObject2.optInt("enable_with_contain_armabi") > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    atomicBoolean3.set(z5);
                    AtomicBoolean atomicBoolean4 = LIZLLL;
                    if (jSONObjectOptJSONObject2.optInt("disable_reason_boot") > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    atomicBoolean4.set(z6);
                    AtomicBoolean atomicBoolean5 = LJ;
                    if (jSONObjectOptJSONObject2.optInt("disable_reason_cronet_exception") > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    atomicBoolean5.set(z7);
                    AtomicBoolean atomicBoolean6 = LJFF;
                    if (jSONObjectOptJSONObject2.optInt("disable_reason_null_appconfig", 1) > 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    atomicBoolean6.set(z8);
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("merge_model_black_list");
                    List<String> list = LJI;
                    if (list != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                        copyOnWriteArrayList.clear();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                try {
                                    copyOnWriteArrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ttn.con1.ExperimentalSwitches", "convertJsonArrayToList", "org/json/JSONException", ProfileManager.VERSION);
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                    if (LIZLLL.get()) {
                        AppConfig.getInstance(TTNetInit.getTTNetDepend().getContext()).LJIIL();
                    }
                    if (((CopyOnWriteArrayList) LJI).contains(Build.MODEL)) {
                        AppConfig.L = true;
                    }
                    Logger.debug();
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("ttnet_okio");
                if (jSONObjectOptJSONObject3 != null) {
                    if (jSONObjectOptJSONObject3.optInt("okio_read_enabled", 1) > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    AbstractC2177981A5p.e = z3;
                    if (jSONObjectOptJSONObject3.optInt("zero_copy_enabled", 1) > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    AbstractC2177941A5l.i = z4;
                }
                if (jSONObjectOptJSONObject.optInt("enable_monitor_v2") <= 0) {
                    z9 = false;
                }
                C2178061A5x.LIZIZ = z9;
                NetworkParams.setUseMonitorV2ForDeprecatedApi(z9);
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ttn.con1.ExperimentalSwitches", "onServerConfigChanged", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e2);
        }
    }
}
