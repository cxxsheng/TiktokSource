package X;

import android.os.ConditionVariable;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.19rD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21710819rD {
    public final ConditionVariable LIZ = new ConditionVariable();
    public final Object LIZIZ = new Object();
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final LinkedList<ValueCallback<TTWebSdk.QuickAppHandler.QuickAppAction>> LIZLLL = new LinkedList<>();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[Catch: all -> 0x0070, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0011, B:7:0x0017, B:9:0x001d, B:11:0x0021, B:16:0x0059, B:15:0x002e, B:17:0x0069), top: B:23:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.webkit.WebView r9, X.C21711219rH r10) {
        /*
            r8 = this;
            java.lang.Object r3 = r8.LIZIZ
            monitor-enter(r3)
            java.util.LinkedList<android.webkit.ValueCallback<com.bytedance.lynx.webview.TTWebSdk$QuickAppHandler$QuickAppAction>> r0 = r8.LIZLLL     // Catch: java.lang.Throwable -> L70
            r0.add(r10)     // Catch: java.lang.Throwable -> L70
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.LIZJ     // Catch: java.lang.Throwable -> L70
            r6 = 1
            boolean r0 = r0.getAndSet(r6)     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L69
            android.os.ConditionVariable r0 = r8.LIZ     // Catch: java.lang.Throwable -> L70
            r0.close()     // Catch: java.lang.Throwable -> L70
            r7 = 0
            com.bytedance.lynx.webview.TTWebSdk$QuickAppHandler r2 = com.bytedance.lynx.webview.internal.TTWebContext.LJIILIIL()     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L70
            if (r2 == 0) goto L59
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = com.bytedance.lynx.webview.internal.TTWebContext.LJIILL     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L70
            if (r1 == 0) goto L59
            X.19rN r0 = new X.19rN     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L70
            r0.<init>(r8, r2, r9)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L70
            boolean r0 = r1.post(r0)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L70
            if (r0 == 0) goto L59
            goto L69
        L2d:
            r5 = move-exception
            java.lang.String r4 = "c.b.ly.we.in.QuickAppDialogManager$QuickAppDialog"
            java.lang.String r2 = "allowJumpQuickApp"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)     // Catch: java.lang.Throwable -> L70
            r0 = 2
            java.lang.String[] r2 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "ttweb_quickapp"
            r2[r7] = r0     // Catch: java.lang.Throwable -> L70
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "call QickAppHandler popup error："
            r1.append(r0)     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L70
            r1.append(r0)     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L70
            r2[r6] = r0     // Catch: java.lang.Throwable -> L70
            X.C21704119q8.LIZLLL(r2)     // Catch: java.lang.Throwable -> L70
        L59:
            com.bytedance.lynx.webview.TTWebSdk$QuickAppHandler$QuickAppAction r0 = com.bytedance.lynx.webview.TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_PROCEED     // Catch: java.lang.Throwable -> L70
            r8.LIZIZ(r9, r0)     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = "ttweb_quickapp"
            java.lang.String r0 = "QickAppHandler post error, will exec callback sync"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}     // Catch: java.lang.Throwable -> L70
            X.C21704119q8.LIZLLL(r0)     // Catch: java.lang.Throwable -> L70
        L69:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            android.os.ConditionVariable r0 = r8.LIZ
            r0.block()
            return
        L70:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21710819rD.LIZ(android.webkit.WebView, X.19rH):void");
    }

    public final void LIZIZ(final WebView webView, TTWebSdk.QuickAppHandler.QuickAppAction quickAppAction) {
        final TTWebSdk.QuickAppHandler quickAppHandlerLJIILIIL;
        TransmitHandler transmitHandler;
        try {
            try {
                synchronized (this.LIZIZ) {
                    Iterator<ValueCallback<TTWebSdk.QuickAppHandler.QuickAppAction>> it = this.LIZLLL.iterator();
                    while (it.hasNext()) {
                        it.next().onReceiveValue(quickAppAction);
                    }
                    this.LIZLLL.clear();
                    this.LIZJ.set(false);
                }
                if (quickAppAction == TTWebSdk.QuickAppHandler.QuickAppAction.QUICK_APP_ACTION_COMPLAIN && (quickAppHandlerLJIILIIL = TTWebContext.LJIILIIL()) != null && (transmitHandler = TTWebContext.LJIILL) != null) {
                    transmitHandler.post(new Runnable() { // from class: X.19rJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TTWebSdk.QuickAppHandler quickAppHandler = quickAppHandlerLJIILIIL;
                            WebView webView2 = webView;
                            quickAppHandler.getClass();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView2, "https://zhanzhang.toutiao.com/page/outer/contact");
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.QuickAppDialogManager$QuickAppDialog", "notifyAllCustomers", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyAllCustomers exception: ");
                sb.append(e.toString());
                C21704119q8.LIZIZ("ttweb_quickapp", StringBuilderCache.release(sb));
            }
        } finally {
            this.LIZ.open();
        }
    }
}
