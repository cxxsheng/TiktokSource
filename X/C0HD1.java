package X;

import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HD1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HD1 {
    public long LIZ;
    public ServiceInfo LIZLLL;
    public Intent LJFF;
    public String LJI;
    public int LJII;
    public String LIZIZ = "";
    public final List<String> LIZJ = new ArrayList();
    public int LJ = 0;

    public final String toString() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
    }

    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("start_time", this.LIZ);
            jSONObject.put("process", this.LIZIZ);
            jSONObject.put("start_flag", this.LJ);
            jSONObject.put("screen_state", this.LJII);
            ServiceInfo serviceInfo = this.LIZLLL;
            if (serviceInfo != null) {
                jSONObject.put("start_component", serviceInfo.name);
            }
            Intent intent = this.LJFF;
            if (intent != null) {
                jSONObject.put("intent", intent.toString());
                jSONObject.put("intent_action", this.LJFF.getAction());
                if (this.LJFF.getComponent() != null) {
                    jSONObject.put("start_component", this.LJFF.getComponent().getClassName());
                }
                Bundle extras = this.LJFF.getExtras();
                JSONObject jSONObject2 = new JSONObject();
                if (extras != null && !extras.isEmpty()) {
                    for (String str : extras.keySet()) {
                        jSONObject2.put(str, extras.get(str));
                    }
                }
                Uri data = this.LJFF.getData();
                if (data != null) {
                    jSONObject2.put("intent_data_string", data.toString());
                }
                jSONObject.put("intent_data", jSONObject2);
            }
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < ((ArrayList) this.LIZJ).size(); i++) {
                jSONArray.put(((ArrayList) this.LIZJ).get(i));
            }
            jSONObject.put("message_list", jSONArray);
            if (!TextUtils.isEmpty(this.LJI)) {
                jSONObject.put("referrer", this.LJI);
                return jSONObject;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ProcessStartInfo", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return jSONObject;
    }
}
