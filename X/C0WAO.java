package X;

import android.webkit.WebView;
import com.bytedance.pia.core.metrics.MetricsType;
import com.bytedance.pia.core.utils.ThreadUtil;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0WAO, reason: invalid class name */
/* loaded from: classes14.dex */
public final /* synthetic */ class C0WAO implements Runnable {
    public final /* synthetic */ C2332371GBk a;
    public final /* synthetic */ MetricsType b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ Map d = null;

    public /* synthetic */ C0WAO(C2332371GBk c2332371GBk, MetricsType metricsType, Map map) {
        this.a = c2332371GBk;
        this.b = metricsType;
        this.c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final WebView webView;
        C2332371GBk c2332371GBk = this.a;
        final MetricsType metricsType = this.b;
        final Map map = this.c;
        final Map map2 = this.d;
        Iterator it = ((HashSet) c2332371GBk.LIZJ).iterator();
        while (it.hasNext()) {
            final C0WA5 c0wa5 = (C0WA5) it.next();
            if (c0wa5 != null) {
                WeakReference<WebView> weakReference = c2332371GBk.LJFF;
                if (weakReference == null) {
                    webView = null;
                } else {
                    webView = weakReference.get();
                }
                ThreadUtil.LIZIZ(new Runnable() { // from class: X.0WAN
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0WA5 c0wa52 = c0wa5;
                        MetricsType metricsType2 = metricsType;
                        c0wa52.LIZ(metricsType2.getValue(), webView, map, map2);
                    }
                });
            }
        }
    }
}
