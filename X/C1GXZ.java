package X;

import android.app.Activity;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXZ {
    public final C2338051GXg LIZ;
    public C2338011GXc LIZIZ;
    public C2338081GXj LIZJ;
    public final Map<String, InterfaceC2338321GYh> LIZLLL;
    public C1549030qIs LJ;

    public final C2338011GXc LIZLLL() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new C2338011GXc(this.LIZ);
        }
        return this.LIZIZ;
    }

    public final void LIZJ(JSONObject jSONObject) {
        C2338051GXg c2338051GXg = this.LIZ;
        c2338051GXg.getClass();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            C1GVX.LJII(c2338051GXg.LJIIL, next, C1GVX.LIZLLL(jSONObject, next));
        }
    }

    public final void LJFF(final WebView webView) {
        final C2338011GXc c2338011GXcLIZLLL = LIZLLL();
        LJ(webView, c2338011GXcLIZLLL);
        LIZLLL().reset();
        final C2338081GXj c2338081GXj = this.LIZJ;
        c2338081GXj.getClass();
        C2214831Bfa.LIZIZ(new Runnable(webView, c2338011GXcLIZLLL) { // from class: X.1GY3
            public CallbackRunnable _d_p;
            public final /* synthetic */ WebView a;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC2338451GYu> list = (List) ((WeakHashMap) this.b.LJIIIZ).get(this.a);
                if (list != null) {
                    for (InterfaceC2338451GYu interfaceC2338451GYu : list) {
                        if (interfaceC2338451GYu != null) {
                            interfaceC2338451GYu.LIZ();
                        }
                    }
                }
            }
        });
    }

    public final void LIZ(String str) throws JSONException {
        C2338011GXc c2338011GXcLIZLLL = LIZLLL();
        c2338011GXcLIZLLL.getClass();
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = c2338011GXcLIZLLL.LJIIZILJ;
            int iOptInt = 0;
            if (jSONObject != null) {
                iOptInt = jSONObject.optInt(str, 0);
            }
            C1GVX.LJFF(c2338011GXcLIZLLL.LJIIZILJ, str, iOptInt + 1);
            ((HashSet) c2338011GXcLIZLLL.LJIJ).add(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addCount: ");
            sb.append(str);
            StringBuilderCache.release(sb);
            C1553440qPz.LIZ("WebPerfReportData");
        }
    }

    public final boolean LIZIZ(String str) {
        if (((HashSet) LIZLLL().LJIJ).contains(str)) {
            if ("blank".equals(str) || "performance".equals(str) || "resource_performance".equals(str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LJ(WebView webView, final AbstractC2338001GXb abstractC2338001GXb) {
        if (webView == null || abstractC2338001GXb == null || !abstractC2338001GXb.LIZ()) {
            return;
        }
        C1GXE c1gxe = C1GXE.LJIIIIZZ;
        c1gxe.getClass();
        try {
            C1GXN c1gxnLJIILIIL = c1gxe.LJIILIIL(webView);
            if (c1gxnLJIILIIL != null) {
                InterfaceC1482320oZH interfaceC1482320oZH = c1gxnLJIILIIL.LJI;
                if (interfaceC1482320oZH != null) {
                    final C1GXR c1gxr = (C1GXR) interfaceC1482320oZH;
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                        C2214831Bfa.LIZ().submit(new Runnable() { // from class: X.1GYQ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1GXR.LIZ(abstractC2338001GXb, c1gxr.LIZ);
                            }
                        });
                    } else {
                        C1GXR.LIZ(abstractC2338001GXb, c1gxr.LIZ);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "gmo", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public C1GXZ(WebView webView, String str, String str2, long j, long j2) {
        String str3;
        HashMap map = new HashMap();
        this.LIZLLL = map;
        final C2338051GXg c2338051GXg = new C2338051GXg();
        this.LIZ = c2338051GXg;
        SoftReference<WebView> softReference = new SoftReference<>(webView);
        c2338051GXg.LJIIIZ = softReference;
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.1GY4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activityLIZ;
                WebView webView2 = c2338051GXg.LJIIIZ.get();
                if (webView2 != null && (activityLIZ = C1901330zT6.LIZ(webView2.getContext())) != null) {
                    HybridMonitor.getInstance().wrapTouchTraceCallback(activityLIZ);
                    c2338051GXg.LJIIJ = activityLIZ.getClass().getName();
                }
            }
        });
        C1GXN c1gxnLJIILIIL = C1GXE.LJIIIIZZ.LJIILIIL(softReference.get());
        if (c1gxnLJIILIIL != null) {
            str3 = c1gxnLJIILIIL.LIZ;
        } else {
            str3 = "";
        }
        c2338051GXg.LJFF = str3;
        c2338051GXg.LIZJ = "web";
        c2338051GXg.LIZLLL = str;
        c2338051GXg.LIZ = str2;
        c2338051GXg.LJ = j;
        c2338051GXg.LJIIJJI = j2;
        c2338051GXg.LIZIZ = C435040Gux.LIZ();
        map.put("falconPerf", new AbstractC2338001GXb(c2338051GXg) { // from class: X.1GY1
            public final C1GYA LJII;

            @Override // X.C1GY6
            public final InterfaceC2338381GYn getContainerInfo() {
                return null;
            }

            @Override // X.AbstractC2338001GXb
            /* renamed from: LIZJ */
            public final AbstractC2338291GYe getNativeInfo() {
                return this.LJII;
            }

            @Override // X.AbstractC2338001GXb, X.C1GY6
            public final C1GYK getNativeInfo() {
                return this.LJII;
            }

            @Override // X.AbstractC2338001GXb, X.InterfaceC2338321GYh
            public final boolean LIZ() {
                return this.LJII.LIZIZ;
            }

            @Override // X.AbstractC2338001GXb, X.InterfaceC2338321GYh
            public final void reset() {
                this.LJII.LIZIZ = false;
            }

            {
                super(c2338051GXg, "falconPerf", c2338051GXg.LIZJ);
                this.LJII = new C1GYA();
            }

            @Override // X.AbstractC2338001GXb, X.InterfaceC2338321GYh
            public final void LIZIZ(JSONObject jSONObject) {
                C1GYA c1gya = this.LJII;
                if (jSONObject == null) {
                    c1gya.getClass();
                } else {
                    c1gya.LIZJ.put(jSONObject);
                    c1gya.LIZIZ = true;
                }
            }
        });
    }
}
