package X;

import android.os.MessageQueue;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.1Bkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218121Bkt {
    public static WebView LIZ;
    public static boolean LIZLLL;
    public static volatile boolean LJFF;
    public static final ConcurrentLinkedQueue<Runnable> LIZIZ = new ConcurrentLinkedQueue<>();
    public static final ConcurrentLinkedQueue<Runnable> LIZJ = new ConcurrentLinkedQueue<>();
    public static final C2218131Bku LJ = new MessageQueue.IdleHandler() { // from class: X.1Bku
        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            Runnable runnablePoll;
            ConcurrentLinkedQueue<Runnable> concurrentLinkedQueue = C2218121Bkt.LIZJ;
            if (!concurrentLinkedQueue.isEmpty()) {
                runnablePoll = concurrentLinkedQueue.poll();
            } else {
                ConcurrentLinkedQueue<Runnable> concurrentLinkedQueue2 = C2218121Bkt.LIZIZ;
                if (!concurrentLinkedQueue2.isEmpty() && !C2218121Bkt.LJFF) {
                    C2218121Bkt.LJFF = true;
                    runnablePoll = concurrentLinkedQueue2.poll();
                }
                return true;
            }
            if (runnablePoll != null) {
                runnablePoll.run();
            }
            return true;
        }
    };

    public static WebView LIZ() {
        WebView webViewLIZ;
        WebSettings settings;
        WebSettings settings2;
        WebSettings settings3;
        if (LIZ == null) {
            IWebPreCreateService iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(IWebPreCreateService.class);
            if (iWebPreCreateService == null || (webViewLIZ = iWebPreCreateService.provideWebView(AppContextManager.INSTANCE.getApplicationContext(), null)) == null) {
                webViewLIZ = C0W97.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            }
            LIZ = webViewLIZ;
            if (webViewLIZ != null && (settings3 = webViewLIZ.getSettings()) != null) {
                settings3.setJavaScriptEnabled(true);
            }
            WebView webView = LIZ;
            if (webView != null && (settings2 = webView.getSettings()) != null) {
                settings2.setAllowFileAccess(false);
            }
            WebView webView2 = LIZ;
            if (webView2 != null && (settings = webView2.getSettings()) != null) {
                settings.setAllowContentAccess(false);
            }
        }
        return LIZ;
    }
}
