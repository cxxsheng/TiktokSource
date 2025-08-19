package X;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.webx.precreate.api.IMultiWebViewSupplier;
import com.bytedance.webx.precreate.api.IPreCreateMonitor;
import com.bytedance.webx.precreate.model.PreCreateInfo;
import com.bytedance.webx.precreate.util.PreCreateUtil;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0phi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525990phi implements IMultiWebViewSupplier {
    public static boolean LJIIIIZZ = true;
    public final Context LIZIZ;
    public MessageQueue LIZJ;
    public IPreCreateMonitor LJ;
    public PreCreateInfo LJI;
    public boolean LJFF = true;
    public final Object LJII = new Object();
    public final Object LIZ = new Object();
    public final Map<String, PreCreateInfo> LIZLLL = new HashMap();

    @Override // com.bytedance.webx.precreate.api.IMultiWebViewSupplier
    public final IMultiWebViewSupplier registerMonitorCallback(IPreCreateMonitor iPreCreateMonitor) {
        this.LJ = iPreCreateMonitor;
        return this;
    }

    public C1525990phi(Context context) {
        this.LIZIZ = context;
    }

    @Override // com.bytedance.webx.precreate.api.IMultiWebViewSupplier
    public final void setPreCreatActive(boolean z) {
        PreCreateInfo preCreateInfo;
        PreCreateInfo preCreateInfo2;
        synchronized (this.LJII) {
            this.LJFF = z;
            preCreateInfo = null;
            if (z && (preCreateInfo2 = this.LJI) != null) {
                this.LJI = null;
                preCreateInfo = preCreateInfo2;
            }
        }
        if (preCreateInfo != null) {
            LIZ(preCreateInfo);
        }
    }

    public final void LIZ(final PreCreateInfo preCreateInfo) {
        if (this.LIZJ != null) {
            synchronized (this.LJII) {
                if (!this.LJFF) {
                    this.LJI = preCreateInfo;
                    return;
                } else {
                    this.LIZJ.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0phj
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            synchronized (this.LIZIZ.LIZ) {
                                int size = preCreateInfo.webViews.size();
                                PreCreateInfo preCreateInfo2 = preCreateInfo;
                                if (size < preCreateInfo2.size) {
                                    WebView webViewCreate = preCreateInfo2.webViewFactory.create(new MutableContextWrapper(this.LIZIZ.LIZIZ), true);
                                    preCreateInfo.webViews.add(new SoftReference<>(webViewCreate));
                                    PreCreateUtil.markIsPreCreate(webViewCreate, true);
                                }
                            }
                            return false;
                        }
                    });
                    return;
                }
            }
        }
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue();
        LIZ(preCreateInfo);
    }

    @Override // com.bytedance.webx.precreate.api.IMultiWebViewSupplier
    public final void preCreate(String str) {
        PreCreateInfo preCreateInfo = (PreCreateInfo) ((HashMap) this.LIZLLL).get(str);
        if (preCreateInfo == null) {
            return;
        }
        synchronized (this.LIZ) {
            if (preCreateInfo.webViews.size() < preCreateInfo.size) {
                WebView webViewCreate = preCreateInfo.webViewFactory.create(new MutableContextWrapper(this.LIZIZ), true);
                preCreateInfo.webViews.add(new SoftReference<>(webViewCreate));
                PreCreateUtil.markIsPreCreate(webViewCreate, true);
            }
        }
    }

    @Override // com.bytedance.webx.precreate.api.IMultiWebViewSupplier
    public final IMultiWebViewSupplier registerWebView(String str, PreCreateInfo preCreateInfo) {
        if (!((HashMap) this.LIZLLL).containsKey(str) && preCreateInfo != null) {
            preCreateInfo.type = str;
            ((HashMap) this.LIZLLL).put(str, preCreateInfo);
            if (preCreateInfo.preCreateWebViewWhenRegister) {
                resize(str, preCreateInfo.size);
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    @Override // com.bytedance.webx.precreate.api.IMultiWebViewSupplier
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebView fetchCachedWebView(java.lang.String r4, int r5) {
        /*
            r3 = this;
            java.util.Map<java.lang.String, com.bytedance.webx.precreate.model.PreCreateInfo> r0 = r3.LIZLLL
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r2 = r0.get(r4)
            com.bytedance.webx.precreate.model.PreCreateInfo r2 = (com.bytedance.webx.precreate.model.PreCreateInfo) r2
            if (r2 == 0) goto L35
            java.util.List<java.lang.ref.SoftReference<android.webkit.WebView>> r0 = r2.webViews
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L35
            java.lang.Object r1 = r3.LIZ
            monitor-enter(r1)
            if (r5 < 0) goto L21
            java.util.List<java.lang.ref.SoftReference<android.webkit.WebView>> r0 = r2.webViews     // Catch: java.lang.Throwable -> L32
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L32
            if (r5 < r0) goto L22
        L21:
            r5 = 0
        L22:
            java.util.List<java.lang.ref.SoftReference<android.webkit.WebView>> r0 = r2.webViews     // Catch: java.lang.Throwable -> L32
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> L32
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0     // Catch: java.lang.Throwable -> L32
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L32
            android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Throwable -> L32
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            return r0
        L32:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            throw r0
        L35:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1525990phi.fetchCachedWebView(java.lang.String, int):android.webkit.WebView");
    }

    @Override // com.bytedance.webx.precreate.api.IMultiWebViewSupplier
    public final WebView get(Context context, String str) {
        WebView webViewCreate;
        boolean z;
        IPreCreateMonitor iPreCreateMonitor;
        long jUptimeMillis = SystemClock.uptimeMillis();
        PreCreateInfo preCreateInfo = (PreCreateInfo) ((HashMap) this.LIZLLL).get(str);
        if (preCreateInfo != null) {
            if (!preCreateInfo.webViews.isEmpty()) {
                synchronized (this.LIZ) {
                    webViewCreate = preCreateInfo.webViews.remove(0).get();
                    if (webViewCreate != null) {
                        PreCreateUtil.replaceContext(webViewCreate, context);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (preCreateInfo.webViews.size() < preCreateInfo.size) {
                        LIZ(preCreateInfo);
                    }
                }
                if (preCreateInfo != null && (iPreCreateMonitor = this.LJ) != null) {
                    iPreCreateMonitor.monitorGetWebViewCache(LJIIIIZZ, z, SystemClock.uptimeMillis() - jUptimeMillis, preCreateInfo);
                    LJIIIIZZ = false;
                }
                return webViewCreate;
            }
            webViewCreate = preCreateInfo.webViewFactory.create(new MutableContextWrapper(context), false);
            PreCreateUtil.markIsPreCreate(webViewCreate, false);
            resize(str, preCreateInfo.size);
        } else {
            webViewCreate = null;
        }
        z = false;
        if (preCreateInfo != null) {
            iPreCreateMonitor.monitorGetWebViewCache(LJIIIIZZ, z, SystemClock.uptimeMillis() - jUptimeMillis, preCreateInfo);
            LJIIIIZZ = false;
        }
        return webViewCreate;
    }

    @Override // com.bytedance.webx.precreate.api.IMultiWebViewSupplier
    public final void resize(String str, int i) {
        synchronized (this.LIZ) {
            PreCreateInfo preCreateInfo = (PreCreateInfo) ((HashMap) this.LIZLLL).get(str);
            if (preCreateInfo == null) {
                return;
            }
            int size = preCreateInfo.webViews.size();
            preCreateInfo.size = i;
            int i2 = 0;
            if (size < i) {
                while (i2 < i - size) {
                    LIZ(preCreateInfo);
                    i2++;
                }
            } else {
                while (i2 < size - i) {
                    PreCreateUtil.destroyWebView(preCreateInfo.webViews.remove((size - 1) - i2).get(), this.LIZIZ);
                    i2++;
                }
            }
        }
    }

    @Override // com.bytedance.webx.precreate.api.IMultiWebViewSupplier
    public final boolean remove(String str, WebView webView, boolean z) {
        PreCreateInfo preCreateInfo;
        boolean z2 = false;
        if (webView == null || (preCreateInfo = (PreCreateInfo) ((HashMap) this.LIZLLL).get(str)) == null) {
            return false;
        }
        List<SoftReference<WebView>> list = preCreateInfo.webViews;
        synchronized (this.LIZ) {
            Iterator<SoftReference<WebView>> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().get() == webView) {
                    it.remove();
                    z2 = true;
                    break;
                }
            }
        }
        if (z) {
            resize(str, preCreateInfo.size);
        }
        return z2;
    }
}
