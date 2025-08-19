package X;

import android.net.Uri;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONObject;

/* renamed from: X.1GVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337571GVk {
    public long LIZ;

    public final void LIZ(WebView webView, String str) {
        if (!HybridMonitor.getInstance().isAbTestEnable()) {
            return;
        }
        long j = this.LIZ;
        if (j != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (jCurrentTimeMillis > 0) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    Uri uri = Uri.parse(str);
                    C1GVX.LJIIIIZZ(jSONObject, "url", uri.toString());
                    C1GVX.LJIIIIZZ(jSONObject, "host", uri.getHost());
                    C1GVX.LJIIIIZZ(jSONObject, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
                    C1GVX.LJIIIIZZ(jSONObject, "hybrid_monitor_switch", "false");
                    C1GVX.LJIIIIZZ(jSONObject, "js_inject_switch", "false");
                    C1GVX.LJIIIIZZ(jSONObject, "container_type", "web");
                    JSONObject jSONObject2 = new JSONObject();
                    C1GVX.LJI(jSONObject2, "web_page_cost", jCurrentTimeMillis);
                    C1GXE c1gxe = C1GXE.LJII;
                    c1gxe.LJ(webView, str, "performance_test", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), null);
                    c1gxe.LJJIFFI(webView);
                    this.LIZ = 0L;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.we.ab.AbData", "onPageEnd", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }
}
