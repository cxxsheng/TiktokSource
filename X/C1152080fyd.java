package X;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckycat.impl.score.DeviceScoreApi;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152080fyd {
    public static volatile C1152080fyd LIZJ;
    public volatile boolean LIZ;
    public float LIZIZ;

    public C1152080fyd() {
        this.LIZIZ = -1.0f;
        C1150310fvm c1150310fvmLIZ = C1150310fvm.LIZ();
        c1150310fvmLIZ.LJ("key_device_score");
        this.LIZIZ = c1150310fvmLIZ.LIZ.getFloat("key_device_score", -1.0f);
    }

    public static C1152080fyd LIZ() {
        if (LIZJ == null) {
            synchronized (C1152080fyd.class) {
                if (LIZJ == null) {
                    LIZJ = new C1152080fyd();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZIZ() {
        int iOptInt;
        JSONObject jSONObjectLJIIIZ = C818870Vxa.LIZ.LJIIIZ();
        if (jSONObjectLJIIIZ != null && jSONObjectLJIIIZ.optBoolean("enable_device_score", false) && (iOptInt = jSONObjectLJIIIZ.optInt("device_score_version", -1)) != -1 && iOptInt >= 0) {
            C1150310fvm c1150310fvmLIZ = C1150310fvm.LIZ();
            c1150310fvmLIZ.LJ("device_score_version");
            if (iOptInt <= c1150310fvmLIZ.LIZ.getInt("device_score_version", -1) || this.LIZ) {
                return;
            }
            this.LIZ = true;
            HashMap map = new HashMap();
            map.put("device_type", Build.MODEL);
            ((DeviceScoreApi) RetrofitUtils.createSsService("https://api.toutiaoapi.com/", DeviceScoreApi.class)).getDeviceScore(map).enqueue(new Callback<String>() { // from class: X.0fyc
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r7v5, types: [float] */
                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> ssResponse) throws JSONException, NumberFormatException {
                    float f;
                    int iOptInt2;
                    String strOptString;
                    String str = "ores1";
                    C1160410gC4.LIZ("DeviceScoreManager", "phone score onResponse");
                    if (ssResponse == null) {
                        C1160410gC4.LIZIZ("DeviceScoreManager", "response is null");
                        return;
                    }
                    if (!ssResponse.isSuccessful()) {
                        C1160410gC4.LIZIZ("DeviceScoreManager", "request failed");
                        return;
                    }
                    String strBody = ssResponse.body();
                    if (strBody == null) {
                        C1160410gC4.LIZIZ("DeviceScoreManager", "device score bean is null");
                        return;
                    }
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strBody).optJSONObject("data");
                        strOptString = "";
                        if (jSONObjectOptJSONObject != null) {
                            strOptString = jSONObjectOptJSONObject.optString("overall_score");
                        }
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.sco5.DeviceScoreManager$1", str, "java/lang/NumberFormatException", ProfileManager.VERSION);
                        e.getMessage();
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.sco5.DeviceScoreManager$1", str, "org/json/JSONException", ProfileManager.VERSION);
                        e2.getMessage();
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        str = Float.parseFloat(strOptString);
                        f = str;
                    } else {
                        f = -1.0f;
                    }
                    C1160410gC4.LIZJ("DeviceScoreManager", "score : " + f);
                    if (f > 0.0f) {
                        C1152080fyd c1152080fyd = this.a;
                        c1152080fyd.getClass();
                        JSONObject jSONObjectLJIIIZ2 = C818870Vxa.LIZ.LJIIIZ();
                        if (jSONObjectLJIIIZ2 != null && (iOptInt2 = jSONObjectLJIIIZ2.optInt("device_score_version", -1)) != -1) {
                            c1152080fyd.LIZIZ = f;
                            C1150310fvm c1150310fvmLIZ2 = C1150310fvm.LIZ();
                            c1150310fvmLIZ2.LJ("device_score_version");
                            int i = c1150310fvmLIZ2.LIZ.getInt("device_score_version", -1);
                            C1150310fvm.LIZ().LJFF("device_score_version", iOptInt2);
                            C1150310fvm c1150310fvmLIZ3 = C1150310fvm.LIZ();
                            c1150310fvmLIZ3.LJ("key_device_score");
                            SharedPreferences.Editor editorEdit = c1150310fvmLIZ3.LIZ.edit();
                            editorEdit.putFloat("key_device_score", f);
                            editorEdit.apply();
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("pre_device_score", i);
                                jSONObject.put("cur_device_score", iOptInt2);
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.ug.sd.lu.im.sco5.dev22", "updateDeviceScore", "org/json/JSONException", ProfileManager.VERSION);
                                e3.getMessage();
                            }
                            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_device_score_updated", jSONObject);
                        }
                    }
                }
            });
        }
    }
}
