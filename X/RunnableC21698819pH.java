package X;

import android.webkit.WebView;
import com.bytedance.lynx.webview.adblock.TTAdblockClient;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.internal.WebViewClientWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.19pH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class RunnableC21698819pH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WebView c;
    public final /* synthetic */ WebViewClientWrapper d;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        final String strLIZIZ;
        TTAdblockClient tTAdblockClient = C21697819p7.LIZ;
        String str = this.a;
        tTAdblockClient.getClass();
        if (Setting.LIZLLL().LIZJ("sdk_enable_scc_sys_element_hiding", false) && tTAdblockClient.LIZLLL()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C21699019pJ c21699019pJ = tTAdblockClient.LJ;
            synchronized (c21699019pJ) {
                if (c21699019pJ.LIZ != null) {
                    strLIZIZ = c21699019pJ.LIZ.LIZIZ(str);
                } else {
                    strLIZIZ = "";
                }
            }
            EventStatistics.LJ(EventType.ADBLOCK_CONTENT_FILTER_GET_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } else {
            strLIZIZ = "";
        }
        if (this.d.mRecvOnPageStarted) {
            TransmitHandler transmitHandler = TTWebContext.LJIILL;
            if (transmitHandler != null) {
                transmitHandler.post(new Runnable() { // from class: X.19pI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RunnableC21698819pH runnableC21698819pH = this.b;
                        if (runnableC21698819pH.b == runnableC21698819pH.d.mLoadUrlCount) {
                            RunnableC21698819pH runnableC21698819pH2 = this.b;
                            runnableC21698819pH2.d.injectContentFilter(runnableC21698819pH2.c, strLIZIZ);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (this.b != this.d.mLoadUrlCount) {
            return;
        }
        this.d.mAdblockContentFilter = strLIZIZ;
    }

    public RunnableC21698819pH(WebViewClientWrapper webViewClientWrapper, String str, int i, WebView webView) {
        this.d = webViewClientWrapper;
        this.a = str;
        this.b = i;
        this.c = webView;
    }
}
