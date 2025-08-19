package X;

import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.falconx.statistic.InterceptorModel;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qSG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1554850qSG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WebView a;
    public final /* synthetic */ InterceptorModel b;

    @Override // java.lang.Runnable
    public final void run() {
        if (C1554860qSH.LIZJ == null) {
            synchronized (C1554860qSH.class) {
                if (C1554860qSH.LIZJ == null) {
                    C1554860qSH.LIZJ = new C1554860qSH();
                }
            }
        }
        final C1554860qSH c1554860qSH = C1554860qSH.LIZJ;
        final WebView webView = this.a;
        final InterceptorModel interceptorModel = this.b;
        c1554860qSH.LIZ.execute(new Runnable() { // from class: X.0qSD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    try {
                        C1554890qSK.LIZ(webView, interceptorModel, true);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.falconx.sta4.StatisticThread$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GeckoLogger.LJ("WebOfflineGlobalMonitor.onInterceptRequest", th);
                    }
                    C1554860qSH c1554860qSH2 = c1554860qSH;
                    C1540590q5G c1540590q5G = c1554860qSH2.LIZIZ;
                    c1554860qSH2.LIZIZ(c1540590q5G.LJII, c1540590q5G.LJFF, c1540590q5G.LJIIIZ, interceptorModel);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.falconx.sta4.StatisticThread$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GeckoLogger.LJII("falconx intercept error:", e);
                }
            }
        });
    }

    public RunnableC1554850qSG(WebView webView, InterceptorModel interceptorModel) {
        this.a = webView;
        this.b = interceptorModel;
    }
}
