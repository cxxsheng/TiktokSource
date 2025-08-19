package X;

import android.os.SystemClock;
import com.bytedance.android.live.browser.ICustomWebViewMonitor;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.0oXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481490oXw {
    public long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final ICustomWebViewMonitor LIZLLL;

    public C1481490oXw(String str, String str2, ICustomWebViewMonitor iCustomWebViewMonitor) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = iCustomWebViewMonitor;
    }

    public final void LIZ(int i, int i2, String str) throws JSONException {
        long jUptimeMillis = 0;
        if (i == 0) {
            this.LIZ = SystemClock.uptimeMillis();
        } else {
            long j = this.LIZ;
            if (j <= 0) {
                return;
            }
            this.LIZ = 0L;
            jUptimeMillis = SystemClock.uptimeMillis() - j;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("webview_scene", this.LIZIZ);
        map.put("url", this.LIZJ);
        if (i2 != 0) {
            map.put("error_code", Integer.valueOf(i2));
            map.put("error_msg", str);
        }
        C936910aNa.LJIIIZ(i, C1461700o21.LIZ("ttlive_webview_load_status"), jUptimeMillis, map);
        if (i == 2) {
            C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_webview_load_status"), i, map);
        }
        ICustomWebViewMonitor iCustomWebViewMonitor = this.LIZLLL;
        if (iCustomWebViewMonitor != null) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            iCustomWebViewMonitor.onLoadCancel(jUptimeMillis, map);
                            return;
                        }
                        return;
                    }
                    iCustomWebViewMonitor.onPageFailed(jUptimeMillis, map);
                    return;
                }
                iCustomWebViewMonitor.onLoadSuccess(jUptimeMillis, map);
                return;
            }
            iCustomWebViewMonitor.onLoadPageStart(map);
        }
    }
}
