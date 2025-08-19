package X;

import android.webkit.WebView;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0WND, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WND implements C0WA5 {
    public static final C0WND LIZ = new C0WND();

    @Override // X.C0WA5
    public final void LIZ(String str, WebView webView, Map<String, Object> map, Map<String, Object> map2) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (map != null) {
            jSONObject = new JSONObject(map);
        } else {
            jSONObject = new JSONObject();
        }
        if (map2 != null) {
            jSONObject2 = new JSONObject(map2);
        } else {
            jSONObject2 = new JSONObject();
        }
        WebViewMonitorHelper.getInstance().LIZIZ(webView, str, jSONObject, jSONObject2);
    }
}
