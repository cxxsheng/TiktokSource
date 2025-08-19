package X;

import android.net.Uri;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.webview.HybridMonitorDefault;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pZ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class CallableC1520590pZ0 implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ CallableC1520590pZ0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method_name", str);
            jSONObject.put("_full_url", str2);
            jSONObject.put("type", str3);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("platform", 0);
            String string = Uri.parse(str2).buildUpon().clearQuery().toString();
            CustomInfo.Builder builder = new CustomInfo.Builder("bdx_monitor_bridge_pv");
            builder.setCategory(jSONObject);
            builder.setSample(2);
            builder.setCommon(jSONObject2);
            builder.setUrl(string);
            builder.setMonitor(new HybridMonitorDefault());
            HybridMultiMonitor.getInstance().customReport(builder.build());
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.jsb17", "lam4buljsb3pv$", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
