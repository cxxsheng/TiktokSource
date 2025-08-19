package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441160HBn extends BaseJson {
    public int a;
    public long b;
    public List<Integer> c;

    public C441160HBn() {
        this.a = 0;
        this.b = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.c = new ArrayList();
    }

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "delay_start_child_process_mode", this.a);
        add(jSONObject, "delay_start_child_process_timeout_in_mill", this.b);
        JSONArray jSONArray = new JSONArray();
        Iterator<Integer> it = this.c.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        add(jSONObject, "need_disable_channel", jSONArray);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public C441160HBn(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optInt("delay_start_child_process_mode", 0);
            this.b = jSONObject.optLong("delay_start_child_process_timeout_in_mill", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("need_disable_channel");
            this.c = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    ((ArrayList) this.c).add((Integer) jSONArrayOptJSONArray.get(i));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.delay.sta40.DelayStartChildProcessSettingsModel", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.a = 0;
            this.b = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
            this.c = new ArrayList();
        }
    }
}
