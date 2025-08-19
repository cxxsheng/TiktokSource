package X;

import android.net.Uri;
import android.os.SystemClock;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.falconx.debug.WebOfflineDebug;
import com.bytedance.falconx.statistic.InterceptorModel;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.0qSC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554810qSC {
    public final C1540590q5G LIZ;
    public boolean LIZIZ = true;
    public final C1554800qSB LIZJ;

    public C1554810qSC(C1540590q5G c1540590q5G) {
        this.LIZ = c1540590q5G;
        if (C1554860qSH.LIZJ == null) {
            synchronized (C1554860qSH.class) {
                if (C1554860qSH.LIZJ == null) {
                    C1554860qSH.LIZJ = new C1554860qSH();
                }
            }
        }
        C1554860qSH.LIZJ.LIZIZ = c1540590q5G;
        this.LIZJ = new C1554800qSB(c1540590q5G);
        if (WebOfflineDebug.LIZ) {
            if (C1554880qSJ.LIZ == null) {
                C1554880qSJ.LIZ = new ArrayList();
            }
            final List<Pattern> list = c1540590q5G.LIZJ;
            final List<Uri> list2 = c1540590q5G.LIZLLL;
            Object obj = new Object(list, list2) { // from class: X.0qSL
                public final List<Pattern> LIZ;
                public final List<Uri> LIZIZ;

                {
                    this.LIZ = list;
                    this.LIZIZ = list2;
                }
            };
            if (!((ArrayList) C1554880qSJ.LIZ).contains(obj)) {
                ((ArrayList) C1554880qSJ.LIZ).add(obj);
            }
        }
    }

    public final WebResourceResponse LIZ(WebView webView, String str) {
        if (!this.LIZIZ) {
            return null;
        }
        try {
            List<InterfaceC1510450pIe> list = this.LIZ.LJ;
            if (list != null && !list.isEmpty()) {
                InterceptorModel interceptorModel = new InterceptorModel();
                for (InterfaceC1510450pIe interfaceC1510450pIe : list) {
                    interceptorModel.startTime = Long.valueOf(SystemClock.uptimeMillis());
                    WebResourceResponse webResourceResponseShouldInterceptRequest = interfaceC1510450pIe.shouldInterceptRequest(webView, str);
                    if (webResourceResponseShouldInterceptRequest != null) {
                        interceptorModel.loadFinish(true);
                        interceptorModel.url = str;
                        interceptorModel.mimeType = webResourceResponseShouldInterceptRequest.getMimeType();
                        C1554890qSK.LIZ(webView, interceptorModel, false);
                        return webResourceResponseShouldInterceptRequest;
                    }
                }
            }
            return this.LIZJ.shouldInterceptRequest(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.falconx.WebOffline", "shointre", "java/lang/Throwable", ProfileManager.VERSION);
            GeckoLogger.LJI("WebOffline-falcon", "shouldInterceptRequest:", th);
            return null;
        }
    }
}
