package X;

import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor;
import org.json.JSONObject;

/* renamed from: X.1GXQ, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1GXQ {
    public String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public JSONObject LJFF;
    public JSONObject LJI;
    public JSONObject LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public ITTLiveWebViewMonitor LJIIJ;

    public final C2338241GXz LIZ() {
        C2338241GXz c2338241GXz = new C2338241GXz();
        c2338241GXz.LIZJ = this.LIZJ;
        c2338241GXz.LIZ = this.LIZ;
        c2338241GXz.LIZIZ = this.LIZIZ;
        c2338241GXz.LIZLLL = this.LIZLLL;
        c2338241GXz.LJ = this.LJ;
        JSONObject jSONObject = this.LJFF;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        c2338241GXz.LJFF = jSONObject;
        c2338241GXz.LJI = this.LJI;
        JSONObject jSONObject2 = this.LJII;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        c2338241GXz.LJII = jSONObject2;
        c2338241GXz.LJIIIZ = this.LJIIIZ;
        c2338241GXz.LJIIIIZZ = this.LJIIIIZZ;
        ITTLiveWebViewMonitor customReportMonitor = this.LJIIJ;
        if (customReportMonitor == null) {
            customReportMonitor = HybridMonitor.getInstance().getCustomReportMonitor();
        }
        c2338241GXz.LJIIJ = customReportMonitor;
        return c2338241GXz;
    }

    public C1GXQ(String str) {
        this.LIZJ = str;
    }
}
