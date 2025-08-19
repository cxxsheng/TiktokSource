package X;

import O.O;
import Y.ARunnableS386S0100000_50;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.bridge.channel.WebViewPort;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.pia.core.tracing.OnlineTracing;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332401GBn implements InterfaceC822740W9d {
    public final String LIZJ;
    public final Object LIZLLL;
    public final C1FSB LIZ = new C1FSB();
    public WeakReference<View> LIZIZ = null;
    public boolean LJ = false;
    public C2332391GBm LJFF = null;
    public InterfaceC1517400pTr LJI = null;

    @Override // X.InterfaceC822740W9d
    public final void LIZ() {
        LJIIIIZZ();
    }

    @Override // X.InterfaceC822740W9d
    public final void onDestroy() {
        this.LIZ.release();
        LJIIIIZZ();
        View view = this.LIZIZ.get();
        if (view instanceof WebView) {
            ThreadUtil.LIZIZ(new ARunnableS386S0100000_50((WebView) view, 12));
        }
    }

    public final void LJIIIIZZ() {
        String str;
        C2332391GBm c2332391GBm = this.LJFF;
        if (c2332391GBm != null) {
            final OnlineTracing onlineTracing = c2332391GBm.LJIJ;
            if (!onlineTracing.LIZLLL() && (str = onlineTracing.LJIIIIZZ) != null && str.length() != 0 && (onlineTracing.LIZIZ || Intrinsics.areEqual(onlineTracing.LJII, "ssr"))) {
                ThreadUtil.LIZLLL(new Runnable() { // from class: X.1GBs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("url", onlineTracing.LJIIIIZZ);
                            jSONObject.put("pia_mode", onlineTracing.LJII);
                            jSONObject.put("pia_version", onlineTracing.LJI);
                            jSONObject.put("st_prefetch", onlineTracing.LJIIIZ);
                            jSONObject.put("st_nsr", onlineTracing.LJIIJJI);
                            jSONObject.put("st_snapshot", onlineTracing.LJIIJ);
                            jSONObject.put("st_ssr", onlineTracing.LJIIL);
                            jSONObject.put("st_preload_html", onlineTracing.LJIILIIL);
                            JSONObject jSONObject2 = new JSONObject();
                            for (Map.Entry<String, List<Long>> entry : onlineTracing.LJIILJJIL.entrySet()) {
                                String key = entry.getKey();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("dr_");
                                sb.append(key);
                                jSONObject2.put(StringBuilderCache.release(sb), CollectionsKt___CollectionsKt.averageOfLong(entry.getValue()));
                            }
                            for (Map.Entry<String, String> entry2 : onlineTracing.LJIILL.entrySet()) {
                                jSONObject.put(entry2.getKey(), entry2.getValue());
                            }
                            onlineTracing.getClass();
                            OnlineTracing.LIZJ(jSONObject2);
                            ApmAgent.monitorEvent("pia_online_monitor", jSONObject, jSONObject2, null);
                            JSONObject jSONObject3 = new JSONObject();
                            GsonUtils.LIZJ(jSONObject3, jSONObject);
                            GsonUtils.LIZJ(jSONObject3, jSONObject2);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("PIA_REPORT: ");
                            sb2.append(jSONObject3);
                            C1GBK.LJIIIZ(6, StringBuilderCache.release(sb2), null);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.pi.co.tracing.OnlineTracing$reportMetrics$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            C1GBK.LIZLLL(4, "pia online metrics report error", e);
                        }
                    }
                });
            }
            View view = this.LIZIZ.get();
            if (view instanceof WebView) {
                WebViewPort.JSInterface jSInterface = WebViewPort.JSInterface.LIZJ.get(view);
                if (jSInterface != null) {
                    jSInterface.LIZ.set(null);
                    jSInterface.LIZIZ = null;
                }
                view.setTag(R.id.zxl, null);
            }
            this.LJFF.release();
            this.LJFF = null;
        }
    }

    @Override // X.InterfaceC822740W9d
    public final void onLoadFinish() {
        C2332391GBm c2332391GBm = this.LJFF;
        if (c2332391GBm != null) {
            if (c2332391GBm.LJJIIZI.get()) {
                C1GBK.LIZIZ("[Runtime] call onLoadFinished after release.");
                return;
            }
            if (!c2332391GBm.LJJIIZ.compareAndSet(false, true)) {
                C1GBK.LIZIZ("[Runtime] onLoadFinished more than once!");
                return;
            }
            C2332371GBk c2332371GBk = c2332391GBm.LJIIIZ;
            c2332371GBk.getClass();
            ThreadUtil.LIZLLL(new ARunnableS386S0100000_50(c2332371GBk, 13));
            c2332391GBm.LJIJ.LIZ(System.currentTimeMillis() - c2332391GBm.LJJII, ".pf");
            Iterator<AbstractC2332661GCn> it = c2332391GBm.LJIL.iterator();
            while (it.hasNext()) {
                AbstractC2332661GCn next = it.next();
                try {
                    next.getClass();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.PiaRuntime", "onLoadFinished", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Runtime] ");
                    sb.append(next.LIZ());
                    sb.append(" onLoadFinished error:");
                    C1GBK.LIZJ(StringBuilderCache.release(sb), th);
                }
            }
        }
    }

    @Override // X.InterfaceC822740W9d
    public final void onLoadStart() {
        this.LJ = false;
        C2332391GBm c2332391GBm = this.LJFF;
        if (c2332391GBm != null) {
            if (c2332391GBm.LJJIIZI.get()) {
                C1GBK.LIZIZ("[Runtime] call onLoadStarted after release.");
                return;
            }
            if (!c2332391GBm.LJJIIJZLJL.compareAndSet(false, true)) {
                C1GBK.LIZIZ("[Runtime] onLoadStarted more than once!");
                return;
            }
            Iterator<AbstractC2332661GCn> it = c2332391GBm.LJIL.iterator();
            while (it.hasNext()) {
                AbstractC2332661GCn next = it.next();
                try {
                    next.LJFF();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.PiaRuntime", "onLoadStarted", "java/lang/Throwable", ProfileManager.VERSION);
                    C1GBK.LIZJ(O.C("[Runtime] ", next.LIZ(), " onLoadStarted error:"), th);
                }
            }
        }
    }

    @Override // X.InterfaceC822740W9d
    public final void LIZJ(InterfaceC1517400pTr interfaceC1517400pTr) {
        this.LJI = interfaceC1517400pTr;
        C2332391GBm c2332391GBm = this.LJFF;
        if (c2332391GBm != null) {
            c2332391GBm.LJIIJJI("event-on-bind-bridge-handle", interfaceC1517400pTr);
        }
    }

    @Override // X.InterfaceC822740W9d
    public final void LIZLLL(String str) {
        if (!C029N.LIZLLL(str)) {
            return;
        }
        this.LJ = true;
        if (this.LJFF == null) {
            return;
        }
        LJIIIIZZ();
        this.LJFF = LJII(str);
    }

    @Override // X.InterfaceC822740W9d
    public final void loadUrl(String str) {
        C1GBK.LJFF("[Runtime] start loadUrl");
        if (!C029N.LIZLLL(str)) {
            return;
        }
        this.LJ = true;
        LJIIIIZZ();
        C2332391GBm c2332391GBmLJII = LJII(str);
        this.LJFF = c2332391GBmLJII;
        if (c2332391GBmLJII != null) {
            c2332391GBmLJII.LJIJ.LIZIZ("NLS");
        }
    }

    @Override // X.InterfaceC822740W9d
    public final boolean LJ(Uri uri) {
        C2332391GBm c2332391GBm = this.LJFF;
        if (c2332391GBm == null) {
            return false;
        }
        c2332391GBm.getClass();
        if (!C029N.LIZJ(uri)) {
            return false;
        }
        if (!uri.getBooleanQueryParameter("__pia_manifest__", false) && !uri.getBooleanQueryParameter("_pia_", false) && (!Settings.LIZ().LJIILJJIL() || !TextUtils.equals(uri.getHost(), c2332391GBm.LJI.getHost()) || !TextUtils.equals(uri.getPath(), c2332391GBm.LJI.getPath()))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC822740W9d
    public final void LJI(View view) {
        if (view == null) {
            return;
        }
        this.LIZIZ = new WeakReference<>(view);
        if (view instanceof WebView) {
            WebView webView = (WebView) view;
            String userAgentString = webView.getSettings().getUserAgentString();
            if (!userAgentString.contains("PIA/2.0.0")) {
                WebSettings settings = webView.getSettings();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(userAgentString);
                sb.append(" ");
                sb.append("PIA/2.0.0");
                GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, StringBuilderCache.release(sb));
            }
        }
        C2332391GBm c2332391GBm = this.LJFF;
        if (c2332391GBm != null) {
            c2332391GBm.LJIIJ(view);
        }
    }

    public final C2332391GBm LJII(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        C2332181GAr c2332181GAr = C2332121GAl.LIZ;
        String str2 = this.LIZJ;
        Object obj = this.LIZLLL;
        c2332181GAr.getClass();
        C2332391GBm c2332391GBmLIZ = C2332181GAr.LIZ(str, str2, obj, null, true);
        if (c2332391GBmLIZ != null) {
            C1FSB c1fsb = this.LIZ;
            c2332391GBmLIZ.LJJIJ = c1fsb;
            c1fsb.LIZ(c2332391GBmLIZ, "ctx-pia-runtime");
            if (!c2332391GBmLIZ.LJJIII.get()) {
                C1GBC.LIZIZ.LIZ(c2332391GBmLIZ);
                c2332391GBmLIZ.LJII();
            }
            View view = this.LIZIZ.get();
            if (view != null) {
                view.setTag(R.id.zxl, c2332391GBmLIZ);
                c2332391GBmLIZ.LJIIJ(view);
            }
            InterfaceC1517400pTr interfaceC1517400pTr = this.LJI;
            if (interfaceC1517400pTr != null) {
                c2332391GBmLIZ.LJIIJJI("event-on-bind-bridge-handle", interfaceC1517400pTr);
            }
        }
        return c2332391GBmLIZ;
    }

    @Override // X.InterfaceC822740W9d
    public final C0WAR LIZIZ(InterfaceC1526160phz interfaceC1526160phz) {
        C0WAR c0warLIZLLL;
        C1GBK.LJFF("[Runtime] start onBeforeLoadResource.");
        C0WAR c0war = null;
        if (!C029N.LIZJ(interfaceC1526160phz.getUrl())) {
            return null;
        }
        if (!this.LJ && this.LJFF != null && interfaceC1526160phz.isForMainFrame() && interfaceC1526160phz.getUrl() != null) {
            C2332201GAt c2332201GAt = new C2332201GAt();
            c2332201GAt.LIZIZ = interfaceC1526160phz.getUrl().toString();
            if (c2332201GAt.LIZIZ() != null) {
                LJIIIIZZ();
                this.LJFF = LJII(interfaceC1526160phz.getUrl().toString());
            }
        }
        if (this.LJFF != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2332391GBm c2332391GBm = this.LJFF;
            if (c2332391GBm.LJJIIZI.get()) {
                C1GBK.LIZIZ("[Runtime] call onBeforeLoadResource after release.");
            } else {
                Iterator<AbstractC2332661GCn> it = c2332391GBm.LJIL.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    AbstractC2332661GCn next = it.next();
                    try {
                        c0warLIZLLL = next.LIZLLL(interfaceC1526160phz);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.PiaRuntime", "obelores2", "java/lang/Throwable", ProfileManager.VERSION);
                        C1GBK.LIZJ("[Runtime] " + next.LIZ() + " error:", th);
                    }
                    if (c0warLIZLLL != null) {
                        C1GBK.LJFF("[Runtime] " + next.LIZ() + " intercepted resource loading, url=" + interfaceC1526160phz.getUrl());
                        c0war = c0warLIZLLL;
                        if (interfaceC1526160phz.isForMainFrame()) {
                            C2332391GBm c2332391GBm2 = this.LJFF;
                            if (c2332391GBm2 != null) {
                                c2332391GBm2.LJIILLIIL.LIZIZ("intercept_html.start", jCurrentTimeMillis);
                            }
                            C2332391GBm c2332391GBm3 = this.LJFF;
                            if (c2332391GBm3 != null) {
                                c2332391GBm3.LJIILLIIL.LIZIZ("intercept_html.end", System.currentTimeMillis());
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        C1GBK.LJFF("[Runtime] end onBeforeLoadResource.");
        return c0war;
    }

    public C2332401GBn(String str, Object obj) {
        this.LIZJ = str;
        this.LIZLLL = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.0WAR] */
    @Override // X.InterfaceC822740W9d
    public final C0WAR LJFF(InterfaceC1526160phz interfaceC1526160phz, C0WA1 c0wa1) {
        ?? LIZJ;
        C2332391GBm c2332391GBm = this.LJFF;
        if (c2332391GBm != null) {
            if (c2332391GBm.LJJIIZI.get()) {
                C1GBK.LIZIZ("[Runtime] call onAfterLoadResource after release.");
            } else {
                Iterator<AbstractC2332661GCn> it = c2332391GBm.LJIL.iterator();
                while (it.hasNext()) {
                    AbstractC2332661GCn next = it.next();
                    try {
                        LIZJ = next.LIZJ(interfaceC1526160phz, c0wa1);
                        if (LIZJ != c0wa1) {
                            try {
                                C1GBK.LJFF("[Runtime] " + next.LIZ() + " edited resource response, url=" + interfaceC1526160phz.getUrl());
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.PiaRuntime", "onAfterLoadResource", "java/lang/Throwable", ProfileManager.VERSION);
                                C1GBK.LIZJ("[Runtime] " + next.LIZ() + " error:", th);
                                c0wa1 = LIZJ;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        LIZJ = c0wa1;
                    }
                    c0wa1 = LIZJ;
                }
            }
            return c0wa1;
        }
        return null;
    }
}
