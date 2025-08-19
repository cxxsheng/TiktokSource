package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HB5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HB5 extends BaseJson {
    public final String a;
    public final List<String> b;
    public final boolean c;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("regText:");
        sb.append(this.a);
        sb.append(" blackFiledList:");
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    public C0HB5(JSONObject jSONObject) {
        try {
            this.a = jSONObject.optString("reg");
            this.c = jSONObject.optBoolean("need_intercept");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("black_field_list");
            this.b = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.b.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.no.TargetNotificationMonitorModel", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
