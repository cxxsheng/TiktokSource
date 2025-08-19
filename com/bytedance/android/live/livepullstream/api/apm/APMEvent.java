package com.bytedance.android.live.livepullstream.api.apm;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class APMEvent {

    @SerializedName("level")
    public Level LIZ;

    @SerializedName("key")
    public String LIZIZ;

    @SerializedName("message")
    public String LIZJ;

    @SerializedName("timestamp")
    public long LIZLLL;

    public enum Level {
        I,
        E
    }

    public String getKey() {
        return this.LIZIZ;
    }

    public Level getLevel() {
        return this.LIZ;
    }

    public String getMessage() {
        return this.LIZJ;
    }

    public JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("level", this.LIZ);
            jSONObject.put("key", this.LIZIZ);
            if (!TextUtils.isEmpty(this.LIZJ)) {
                jSONObject.put("message", this.LIZJ);
            }
            jSONObject.put("timestamp", this.LIZLLL);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv42.api.apm.apm6", "tjsonob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final void LIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZIZ(Level level) {
        this.LIZ = level;
    }

    public final void LIZJ(String str) {
        this.LIZJ = str;
    }

    public final void LIZLLL(long j) {
        this.LIZLLL = j;
    }
}
