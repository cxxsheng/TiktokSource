package X;

import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXY, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXY implements C1GXO {
    public static volatile C1GXY LIZLLL;
    public final C2338081GXj LIZ = new C2338081GXj();
    public final C1GYE LIZIZ = new C1GYE();
    public final Map<WebView, List<C1GXZ>> LIZJ = new WeakHashMap();

    public static C1GXY LJJIII() {
        if (LIZLLL == null) {
            synchronized (C1GXY.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1GXY();
                }
            }
        }
        return LIZLLL;
    }

    @Override // X.C1GXO
    public final C2338141GXp LJIIJJI(WebView webView) {
        return new C2338141GXp(this, webView);
    }

    @Override // X.C1GXO
    public final void LJ(WebView webView) {
        ((WeakHashMap) this.LIZ.LJI).put(webView, Boolean.TRUE);
    }

    @Override // X.C1GXO
    public final String LJII(WebView webView) {
        C1GXZ c1gxzLJJIFFI = LJJIFFI(webView);
        if (c1gxzLJJIFFI != null) {
            return c1gxzLJJIFFI.LIZ.LIZ;
        }
        return null;
    }

    @Override // X.C1GXO
    public final boolean LJIJJ(WebView webView) {
        if (LJJIFFI(webView) != null) {
            return true;
        }
        return false;
    }

    @Override // X.C1GXO
    public final boolean LIZLLL(WebView webView) {
        Object obj = ((WeakHashMap) this.LIZ.LJII).get(webView);
        if (obj != null) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    @Override // X.C1GXO
    public final boolean LJIIJ(WebView webView) {
        Object obj = ((WeakHashMap) this.LIZ.LJI).get(webView);
        if (obj != null) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    @Override // X.C1GXO
    public final void LIZ(WebView webView) {
        ((WeakHashMap) this.LIZ.LJFF).put(webView, Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleViewDetach: ");
        sb.append(webView);
        StringBuilderCache.release(sb);
        C1553440qPz.LIZ("WebviewCache");
    }

    @Override // X.C1GXO
    public final void LJIILL(WebView webView) {
        ((WeakHashMap) this.LIZ.LJ).put(webView, Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleViewAttach: ");
        sb.append(webView);
        StringBuilderCache.release(sb);
        C1553440qPz.LIZ("WebviewCache");
    }

    @Override // X.C1GXO
    public final void LJIJJLI(WebView webView) {
        C1GXZ c1gxzLJJIFFI = LJJIFFI(webView);
        if (c1gxzLJJIFFI != null) {
            C2338011GXc c2338011GXcLIZLLL = c1gxzLJJIFFI.LIZLLL();
            c2338011GXcLIZLLL.getClass();
            c2338011GXcLIZLLL.LJIILJJIL = System.currentTimeMillis();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageExit: ");
        sb.append(webView);
        StringBuilderCache.release(sb);
        C1553440qPz.LIZ("MonitorCacheInfoHandler");
    }

    public final synchronized C1GXZ LJJIFFI(WebView webView) {
        List list = (List) ((WeakHashMap) this.LIZJ).get(webView);
        if (list != null && list.size() > 0) {
            return (C1GXZ) list.get(list.size() - 1);
        }
        return null;
    }

    @Override // X.C1GXO
    public final void handleViewCreate(WebView webView) {
        ((WeakHashMap) this.LIZ.LIZLLL).put(webView, Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleViewCreate: ");
        sb.append(webView);
        StringBuilderCache.release(sb);
        C1553440qPz.LIZ("WebviewCache");
    }

    public final JSONObject LJJI(WebView webView) {
        boolean zBooleanValue;
        C2338081GXj c2338081GXj = this.LIZ;
        c2338081GXj.getClass();
        JSONObject jSONObject = new JSONObject();
        C1GVX.LJII(jSONObject, "attach_ts", ((WeakHashMap) c2338081GXj.LJ).get(webView));
        C1GVX.LJII(jSONObject, "detach_ts", ((WeakHashMap) c2338081GXj.LJFF).get(webView));
        C1GVX.LJII(jSONObject, "container_init_ts", ((WeakHashMap) c2338081GXj.LIZLLL).get(webView));
        Boolean bool = (Boolean) ((WeakHashMap) c2338081GXj.LIZJ).get(webView);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C1GVX.LJII(jSONObject, "container_reuse", Boolean.valueOf(zBooleanValue));
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    @Override // X.C1GXO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(android.webkit.WebView r18) throws org.json.JSONException {
        /*
            r17 = this;
            r4 = r18
            r0 = r17
            X.1GXZ r0 = r0.LJJIFFI(r4)
            if (r0 == 0) goto Ldb
            X.1GXc r7 = r0.LIZLLL()
            long r1 = r7.LJIIIZ
            r5 = 0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto Ldb
            long r2 = java.lang.System.currentTimeMillis()
            r7.LJIIIZ = r2
            long r0 = r7.LJIIIIZZ
            long r2 = r2 - r0
            r7.LJIIJJI = r2
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 >= 0) goto L27
            r7.LJIIJJI = r5
        L27:
            com.bytedance.android.monitor.HybridMonitor r0 = com.bytedance.android.monitor.HybridMonitor.getInstance()
            boolean r0 = r0.isAbTestEnable()
            if (r0 == 0) goto Ldb
            X.1GXE r10 = X.C1GXE.LJII
            X.1GXg r0 = r7.LIZ
            java.lang.ref.SoftReference<android.webkit.WebView> r1 = r0.LJIIIZ
            if (r1 != 0) goto L3f
            java.lang.ref.SoftReference r1 = new java.lang.ref.SoftReference
            r0 = 0
            r1.<init>(r0)
        L3f:
            java.lang.Object r11 = r1.get()
            android.webkit.WebView r11 = (android.webkit.WebView) r11
            long r2 = r7.LJIIJJI
            r10.getClass()
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto Ldb
            if (r11 == 0) goto Ldb
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.String r0 = r11.getUrl()
            android.net.Uri r5 = android.net.Uri.parse(r0)
            java.lang.String r1 = r5.toString()
            java.lang.String r0 = "url"
            X.C1GVX.LJIIIIZZ(r6, r0, r1)
            java.lang.String r1 = "host"
            java.lang.String r0 = r5.getHost()
            X.C1GVX.LJIIIIZZ(r6, r1, r0)
            java.lang.String r1 = "path"
            java.lang.String r0 = r5.getPath()
            X.C1GVX.LJIIIIZZ(r6, r1, r0)
            boolean r0 = r10.LJIJI()
            java.lang.String r5 = "true"
            java.lang.String r9 = "false"
            if (r0 == 0) goto L95
            boolean r0 = r10.LJIJJ(r11)
            if (r0 == 0) goto L95
            r1 = r5
        L89:
            java.lang.String r0 = "hybrid_monitor_switch"
            X.C1GVX.LJIIIIZZ(r6, r0, r1)
            boolean r0 = r10.LJIJI()
            if (r0 == 0) goto Lb1
            goto L97
        L95:
            r1 = r9
            goto L89
        L97:
            X.1GXN r0 = r10.LJIILIIL(r11)     // Catch: java.lang.Exception -> La2
            if (r0 == 0) goto Lb1
            boolean r0 = r0.LJIIZILJ     // Catch: java.lang.Exception -> La2
            if (r0 == 0) goto Lb1
            goto Lb2
        La2:
            r8 = move-exception
            java.lang.String r7 = "c.b.a.mon.we.TTLiveWebViewMonitorHelper"
            java.lang.String r5 = "isJsInject"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r7, r5, r1, r0)
            X.C2337581GVl.LIZ()
        Lb1:
            r5 = r9
        Lb2:
            java.lang.String r0 = "js_inject_switch"
            X.C1GVX.LJIIIIZZ(r6, r0, r5)
            java.lang.String r1 = "container_type"
            java.lang.String r0 = "web"
            X.C1GVX.LJIIIIZZ(r6, r1, r0)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "web_page_cost"
            X.C1GVX.LJI(r1, r0, r2)
            java.lang.String r12 = r11.getUrl()
            java.lang.String r13 = "performance_test"
            java.lang.String r14 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
            java.lang.String r15 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
            r16 = 0
            r10.LJ(r11, r12, r13, r14, r15, r16)
        Ldb:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handlePageFinish: "
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MonitorCacheInfoHandler"
            X.C1553440qPz.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GXY.LJIIL(android.webkit.WebView):void");
    }

    @Override // X.C1GXO
    public final void LJIIIIZZ(WebView webView, long j) {
        C1GXZ c1gxzLJJIFFI = LJJIFFI(webView);
        if (c1gxzLJJIFFI != null) {
            c1gxzLJJIFFI.LIZLLL().LJIIL = j;
        }
    }

    @Override // X.C1GXO
    public final void handleFetchError(final WebView webView, final C1527180pjd c1527180pjd) {
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.0qIm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                C1GVX.LJIIIIZZ(jSONObject, "event_type", "fetchError");
                c1527180pjd.getClass();
                C1GVX.LJFF(jSONObject, "error_no", 0);
                c1527180pjd.getClass();
                C1GVX.LJIIIIZZ(jSONObject, "error_msg", null);
                C1GVX.LJIIIIZZ(jSONObject, "method", c1527180pjd.LIZ);
                C1GVX.LJIIIIZZ(jSONObject, "url", c1527180pjd.LIZIZ);
                C1GVX.LJFF(jSONObject, "status_code", c1527180pjd.LIZJ);
                C1GVX.LJFF(jSONObject, "request_error_code", c1527180pjd.LIZLLL);
                C1GVX.LJIIIIZZ(jSONObject, "request_error_msg", c1527180pjd.LJ);
                c1527180pjd.getClass();
                C1GVX.LJFF(jSONObject, "jsb_ret", 0);
                c1527180pjd.getClass();
                C1GVX.LJFF(jSONObject, "hit_prefetch", 0);
                this.c.LJJIIJ(webView, "fetchError", jSONObject, null);
                C1553440qPz.LIZ("MonitorCacheInfoHandler");
            }
        });
    }

    @Override // X.C1GXO
    public final void handleJSBError(final WebView webView, final C1517790pUU c1517790pUU) {
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.0qIo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                C1GVX.LJIIIIZZ(jSONObject, "event_type", "jsbError");
                C1GVX.LJIIIIZZ(jSONObject, "bridge_name", c1517790pUU.LIZIZ);
                c1517790pUU.getClass();
                C1GVX.LJIIIIZZ(jSONObject, "error_activity", null);
                C1GVX.LJFF(jSONObject, "error_code", c1517790pUU.LIZ);
                c1517790pUU.getClass();
                C1GVX.LJIIIIZZ(jSONObject, PushMessageHelper.ERROR_MESSAGE, null);
                c1517790pUU.getClass();
                C1GVX.LJIIIIZZ(jSONObject, "js_type", null);
                c1517790pUU.getClass();
                C1GVX.LJIIIIZZ(jSONObject, "error_url", null);
                c1517790pUU.getClass();
                C1GVX.LJFF(jSONObject, "is_sync", 0);
                this.c.LJJIIJ(webView, "jsbError", jSONObject, null);
                C1553440qPz.LIZ("MonitorCacheInfoHandler");
            }
        });
    }

    @Override // X.C1GXO
    public final void handleJSBInfo(final WebView webView, final C1519830pXm c1519830pXm) {
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.0qIn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                C1GVX.LJIIIIZZ(jSONObject, "event_type", "jsbPerf");
                C1GVX.LJIIIIZZ(jSONObject, "bridge_name", c1519830pXm.LIZ);
                C1GVX.LJFF(jSONObject, "status_code", c1519830pXm.LIZIZ);
                c1519830pXm.getClass();
                C1GVX.LJIIIIZZ(jSONObject, "status_description", null);
                c1519830pXm.getClass();
                C1GVX.LJIIIIZZ(jSONObject, "protocol_version", null);
                C1GVX.LJI(jSONObject, "cost_time", c1519830pXm.LIZJ);
                C1GVX.LJI(jSONObject, "invoke_ts", c1519830pXm.LIZLLL);
                C1GVX.LJI(jSONObject, "callback_ts", c1519830pXm.LJ);
                c1519830pXm.getClass();
                C1GVX.LJI(jSONObject, "fireEvent_ts", 0L);
                this.c.LJJIIJ(webView, "jsbPerf", jSONObject, null);
                C1553440qPz.LIZ("MonitorCacheInfoHandler");
            }
        });
    }

    @Override // X.C1GXO
    public final void LJIIIZ(WebView webView, int i) {
        C1GXZ c1gxzLJJIFFI = LJJIFFI(webView);
        if (c1gxzLJJIFFI != null) {
            C2338011GXc c2338011GXcLIZLLL = c1gxzLJJIFFI.LIZLLL();
            if (i == 100) {
                if (c2338011GXcLIZLLL.LJIIJ == 0) {
                    c2338011GXcLIZLLL.LJIIJ = System.currentTimeMillis();
                    return;
                }
                return;
            }
            c2338011GXcLIZLLL.getClass();
        }
    }

    @Override // X.C1GXO
    public final void LJIILLIIL(WebView webView, String str) {
        C2338081GXj c2338081GXj = this.LIZ;
        if (((WeakHashMap) c2338081GXj.LIZIZ).get(webView) != null) {
            ((WeakHashMap) c2338081GXj.LIZJ).put(webView, Boolean.TRUE);
        }
        ((WeakHashMap) c2338081GXj.LIZIZ).put(webView, Long.valueOf(System.currentTimeMillis()));
        ((WeakHashMap) c2338081GXj.LIZ).put(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleLoadUrl: ");
        sb.append(webView);
        StringBuilderCache.release(sb);
        C1553440qPz.LIZ("WebviewCache");
    }

    @Override // X.C1GXO
    public final void LJIIZILJ(WebView webView, String str) {
        C1GXZ c1gxzLJJIFFI = LJJIFFI(webView);
        if (c1gxzLJJIFFI != null) {
            C2338011GXc c2338011GXcLIZLLL = c1gxzLJJIFFI.LIZLLL();
            if (c2338011GXcLIZLLL.LIZ.LJIIJJI != 0) {
                c2338011GXcLIZLLL.LJIILLIIL = true;
                long j = Long.parseLong(str) - c2338011GXcLIZLLL.LIZ.LJIIJJI;
                c2338011GXcLIZLLL.LJIILL = j;
                if (j < 0) {
                    c2338011GXcLIZLLL.LJIILL = 0L;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" updateMonitorInitTimeData : ");
                sb.append(c2338011GXcLIZLLL.LJIILL);
                StringBuilderCache.release(sb);
                C1553440qPz.LIZ("WebPerfReportData");
            }
        }
    }

    public final synchronized C1GXZ LJJII(WebView webView, String str) {
        List list = (List) ((WeakHashMap) this.LIZJ).get(webView);
        if (list != null && list.size() > 0) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C1GXZ c1gxz = (C1GXZ) list.get(size);
                if (c1gxz != null && c1gxz.LIZ.LIZ.equals(str)) {
                    return c1gxz;
                }
            }
        }
        return null;
    }

    @Override // X.C1GXO
    public final void LJFF(WebView webView, String str) throws JSONException {
        String strLJII = LJII(webView);
        if (!TextUtils.isEmpty(strLJII)) {
            LJIJJLI(webView);
        }
        if (str.equals(strLJII) && LJJIFFI(webView).LIZ.LJ == C1907200zcZ.LIZ()) {
            C1553440qPz.LIZ("MonitorCacheInfoHandler");
            return;
        }
        if (str.equals("about:blank")) {
            return;
        }
        LJJ(webView, str);
        C1GXZ c1gxzLJJIFFI = LJJIFFI(webView);
        if (c1gxzLJJIFFI != null) {
            C2338011GXc c2338011GXcLIZLLL = c1gxzLJJIFFI.LIZLLL();
            c2338011GXcLIZLLL.getClass();
            c2338011GXcLIZLLL.LJIILIIL = System.currentTimeMillis();
            C2338011GXc c2338011GXcLIZLLL2 = c1gxzLJJIFFI.LIZLLL();
            if (c2338011GXcLIZLLL2.LJIIIIZZ == 0) {
                c2338011GXcLIZLLL2.LJIIIIZZ = System.currentTimeMillis();
            }
        }
        JSONObject jSONObject = new JSONObject();
        C1GVX.LJI(jSONObject, "invoke_ts", System.currentTimeMillis());
        LJJIIJ(webView, "navigationStart", jSONObject, null);
        C1553440qPz.LIZ("MonitorCacheInfoHandler");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageStart: ");
        sb.append(webView);
        sb.append("   url : ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1553440qPz.LIZ("MonitorCacheInfoHandler");
    }

    @Override // X.C1GXO
    public final void LJI(WebView webView, String str) {
        C1GXZ c1gxzLJJIFFI;
        List<C1GXZ> list;
        if ("loc_after_detach".equals(str)) {
            synchronized (this) {
                list = (List) ((WeakHashMap) this.LIZJ).remove(webView);
            }
            if (list != null) {
                for (C1GXZ c1gxz : list) {
                    c1gxz.LIZJ(LJJI(webView));
                    c1gxz.LJFF(webView);
                    for (InterfaceC2338321GYh interfaceC2338321GYh : ((HashMap) c1gxz.LIZLLL).values()) {
                        if (interfaceC2338321GYh.LIZ() && (interfaceC2338321GYh instanceof AbstractC2338001GXb)) {
                            C1GXZ.LJ(webView, (AbstractC2338001GXb) interfaceC2338321GYh);
                            interfaceC2338321GYh.reset();
                        }
                    }
                }
            }
        } else if (("loc_after_tti".equals(str) || "loc_force".equals(str)) && (c1gxzLJJIFFI = LJJIFFI(webView)) != null) {
            c1gxzLJJIFFI.LIZJ(LJJI(webView));
            c1gxzLJJIFFI.LJFF(webView);
        }
        ((WeakHashMap) this.LIZ.LJII).put(webView, Boolean.TRUE);
    }

    public final C1GXZ LJJ(WebView webView, String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildNewNavigation cache new url : ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1553440qPz.LIZ("MonitorCacheInfoHandler");
        if (C1GXE.LJIIIIZZ.LIZ(webView)) {
            str2 = "ttweb";
        } else {
            str2 = "web";
        }
        C1GXZ c1gxz = new C1GXZ(webView, str2, str, C1907200zcZ.LIZ(), ((Long) ((WeakHashMap) this.LIZ.LIZIZ).get(webView)).longValue());
        Map map = (Map) ((WeakHashMap) this.LIZ.LJIIIIZZ).remove(webView);
        if (map != null) {
            for (String str3 : map.keySet()) {
                int iIntValue = ((Integer) map.get(str3)).intValue();
                C2338051GXg c2338051GXg = c1gxz.LIZ;
                C1GVX.LJII(c2338051GXg.LJIILIIL, str3, Integer.valueOf(iIntValue));
            }
        }
        this.LIZ.getClass();
        C1549030qIs c1549030qIsLIZLLL = C1547090qFk.LIZLLL(webView);
        c1gxz.LJ = c1549030qIsLIZLLL;
        c1gxz.LIZLLL().LIZIZ = c1549030qIsLIZLLL;
        for (InterfaceC2338321GYh interfaceC2338321GYh : ((HashMap) c1gxz.LIZLLL).values()) {
            if (interfaceC2338321GYh instanceof AbstractC2338001GXb) {
                ((AbstractC2338001GXb) interfaceC2338321GYh).LIZIZ = c1549030qIsLIZLLL;
            }
        }
        this.LIZ.getClass();
        c1gxz.LIZLLL().LJIJI = C1547090qFk.LJ(webView);
        c1gxz.LIZJ = this.LIZ;
        List arrayList = (List) ((WeakHashMap) this.LIZJ).get(webView);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((WeakHashMap) this.LIZJ).put(webView, arrayList);
        }
        arrayList.add(c1gxz);
        return c1gxz;
    }

    @Override // X.C1GXO
    public final void LJIILIIL(WebView webView, C1549030qIs c1549030qIs, C1549050qIu c1549050qIu) {
        C2214831Bfa.LIZIZ(new RunnableC2338091GXk(this, webView, c1549050qIu, c1549030qIs));
    }

    @Override // X.C1GXO
    public final void LJIL(WebView webView, String str, JSONObject jSONObject) {
        InterfaceC2338321GYh interfaceC2338321GYh;
        C1GXZ c1gxzLJJIFFI = LJJIFFI(webView);
        if (c1gxzLJJIFFI != null && (interfaceC2338321GYh = (InterfaceC2338321GYh) ((HashMap) c1gxzLJJIFFI.LIZLLL).get(str)) != null) {
            interfaceC2338321GYh.LIZIZ(jSONObject);
        }
    }

    @Override // X.C1GXO
    public final void addContext(WebView webView, String str, Object obj) {
        C1GXZ c1gxzLJJIFFI = LJJIFFI(webView);
        if (c1gxzLJJIFFI != null) {
            C2338051GXg c2338051GXg = c1gxzLJJIFFI.LIZ;
            if (c2338051GXg.LJI == null) {
                c2338051GXg.LJI = new JSONObject();
            }
            C1GVX.LJII(c2338051GXg.LJI, str, obj);
        }
    }

    @Override // X.C1GXO
    public final void LJIILJJIL(WebView webView, String str, String str2) throws JSONException {
        String strLJ = C1GVX.LJ(C1GVX.LJIIIZ(str2), "url");
        if (TextUtils.isEmpty(strLJ)) {
            C1GXZ c1gxzLJJIFFI = LJJIFFI(webView);
            if (c1gxzLJJIFFI != null) {
                JSONObject jSONObjectLJIIIZ = C1GVX.LJIIIZ(str2);
                C2338051GXg c2338051GXg = c1gxzLJJIFFI.LIZ;
                C1GYF c1gyf = new C1GYF(c2338051GXg, str, c2338051GXg.LIZJ, null, str, null);
                c1gyf.LIZIZ = c1gxzLJJIFFI.LJ;
                c1gyf.LIZLLL(jSONObjectLJIIIZ);
                C1GXZ.LJ(webView, c1gyf);
                c1gxzLJJIFFI.LIZ(str);
                return;
            }
            return;
        }
        C1GXZ c1gxzLJJII = LJJII(webView, strLJ);
        if (c1gxzLJJII == null || !c1gxzLJJII.LIZIZ(str)) {
            return;
        }
        JSONObject jSONObjectLJIIIZ2 = C1GVX.LJIIIZ(str2);
        C2338051GXg c2338051GXg2 = c1gxzLJJII.LIZ;
        C1GYF c1gyf2 = new C1GYF(c2338051GXg2, str, c2338051GXg2.LIZJ, null, str, null);
        c1gyf2.LIZIZ = c1gxzLJJII.LJ;
        c1gyf2.LIZLLL(jSONObjectLJIIIZ2);
        C1GXZ.LJ(webView, c1gyf2);
        c1gxzLJJII.LIZ(str);
    }

    @Override // X.C1GXO
    public final void LJIJI(WebView webView, C1778130wGO c1778130wGO, InterfaceC2338391GYo interfaceC2338391GYo) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        C1GVX.LJIIIIZZ(jSONObject, "event_type", "blank");
        boolean z = false;
        if (c1778130wGO.LIZ == 1) {
            i = 1;
        } else {
            i = 0;
        }
        C1GVX.LJFF(jSONObject, "is_blank", i);
        C1GVX.LJFF(jSONObject, "detect_type", 0);
        C1GVX.LJI(jSONObject, "cost_time", c1778130wGO.LIZIZ);
        if (c1778130wGO.LIZ == 3) {
            C1GVX.LJFF(jSONObject, "error_code", c1778130wGO.LIZJ);
            C1GVX.LJIIIIZZ(jSONObject, "error_msg", c1778130wGO.LIZLLL);
        }
        if (interfaceC2338391GYo != null) {
            interfaceC2338391GYo.LIZIZ();
            interfaceC2338391GYo.LIZ(c1778130wGO.LIZ);
        }
        C1GXZ c1gxzLJJII = LJJII(webView, webView.getUrl());
        if (c1gxzLJJII == null) {
            c1gxzLJJII = LJJ(webView, webView.getUrl());
            z = true;
        }
        LJJIIJ(webView, "blank", jSONObject, null);
        if (z) {
            synchronized (this) {
                List list = (List) ((WeakHashMap) this.LIZJ).get(webView);
                if (list != null) {
                    list.remove(c1gxzLJJII);
                }
            }
        }
        C1553440qPz.LIZ("MonitorCacheInfoHandler");
    }

    @Override // X.C1GXO
    public final void LIZJ(WebView webView, String str, String str2, String str3) {
        C1GXZ c1gxzLJJII = LJJII(webView, str);
        if (c1gxzLJJII != null && !TextUtils.isEmpty(str2)) {
            c1gxzLJJII.LIZLLL().LIZLLL(C1GVX.LJIIIZ(str3));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1553440qPz.LIZ("MonitorCacheInfoHandler");
    }

    public final void LJJIIJ(WebView webView, String str, JSONObject jSONObject, C1549040qIt c1549040qIt) {
        C1GXZ c1gxzLJJIFFI = LJJIFFI(webView);
        if (c1gxzLJJIFFI != null && c1gxzLJJIFFI.LIZIZ(str)) {
            c1gxzLJJIFFI.LIZJ(LJJI(webView));
            C2338051GXg c2338051GXg = c1gxzLJJIFFI.LIZ;
            C1GYF c1gyf = new C1GYF(c2338051GXg, str, c2338051GXg.LIZJ, jSONObject, str, c1549040qIt);
            c1gyf.LIZIZ = c1gxzLJJIFFI.LJ;
            C1GXZ.LJ(webView, c1gyf);
            c1gxzLJJIFFI.LIZ(str);
        }
    }

    @Override // X.C1GXO
    public final void LIZIZ(final WebView webView, final String str, String str2, JSONObject jSONObject) {
        C1GXZ c1gxzLJJII = LJJII(webView, str);
        if (c1gxzLJJII != null) {
            InterfaceC2338321GYh interfaceC2338321GYh = (InterfaceC2338321GYh) ((HashMap) c1gxzLJJII.LIZLLL).get(str2);
            if (interfaceC2338321GYh != null) {
                interfaceC2338321GYh.LIZIZ(jSONObject);
            }
            C1GYE c1gye = this.LIZIZ;
            c1gye.getClass();
            List<C2338251GYa> list = (List) ((WeakHashMap) c1gye.LIZ).remove(new Object(webView, str) { // from class: X.1GYS
                public final WebView LIZ;
                public final String LIZIZ;

                public final int hashCode() {
                    int iHashCode;
                    WebView webView2 = this.LIZ;
                    int iHashCode2 = 0;
                    if (webView2 != null) {
                        iHashCode = webView2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    int i = iHashCode * 31;
                    String str3 = this.LIZIZ;
                    if (str3 != null) {
                        iHashCode2 = str3.hashCode();
                    }
                    return i + iHashCode2;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj == null || C1GYS.class != obj.getClass()) {
                        return false;
                    }
                    C1GYS c1gys = (C1GYS) obj;
                    WebView webView2 = this.LIZ;
                    if (webView2 != null) {
                        if (!webView2.equals(c1gys.LIZ)) {
                            return false;
                        }
                    } else if (c1gys.LIZ != null) {
                        return false;
                    }
                    String str3 = this.LIZIZ;
                    String str4 = c1gys.LIZIZ;
                    if (str3 != null) {
                        return str3.equals(str4);
                    }
                    if (str4 == null) {
                        return true;
                    }
                    return false;
                }

                {
                    this.LIZ = webView;
                    this.LIZIZ = str;
                }
            });
            if (list != null && list.size() > 0) {
                for (C2338251GYa c2338251GYa : list) {
                    LIZIZ(webView, str, c2338251GYa.LIZ, c2338251GYa.LIZIZ);
                }
                return;
            }
            return;
        }
        C1GYE c1gye2 = this.LIZIZ;
        c1gye2.getClass();
        Object obj = new Object(webView, str) { // from class: X.1GYS
            public final WebView LIZ;
            public final String LIZIZ;

            public final int hashCode() {
                int iHashCode;
                WebView webView2 = this.LIZ;
                int iHashCode2 = 0;
                if (webView2 != null) {
                    iHashCode = webView2.hashCode();
                } else {
                    iHashCode = 0;
                }
                int i = iHashCode * 31;
                String str3 = this.LIZIZ;
                if (str3 != null) {
                    iHashCode2 = str3.hashCode();
                }
                return i + iHashCode2;
            }

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (obj2 == null || C1GYS.class != obj2.getClass()) {
                    return false;
                }
                C1GYS c1gys = (C1GYS) obj2;
                WebView webView2 = this.LIZ;
                if (webView2 != null) {
                    if (!webView2.equals(c1gys.LIZ)) {
                        return false;
                    }
                } else if (c1gys.LIZ != null) {
                    return false;
                }
                String str3 = this.LIZIZ;
                String str4 = c1gys.LIZIZ;
                if (str3 != null) {
                    return str3.equals(str4);
                }
                if (str4 == null) {
                    return true;
                }
                return false;
            }

            {
                this.LIZ = webView;
                this.LIZIZ = str;
            }
        };
        C2338251GYa c2338251GYa2 = new C2338251GYa(str2, jSONObject);
        List arrayList = (List) ((WeakHashMap) c1gye2.LIZ).get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(c2338251GYa2);
    }

    @Override // X.C1GXO
    public final void LJIJ(final WebView webView, final String str, final boolean z, final int i, final String str2, final int i2) {
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.0qIp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str3;
                JSONObject jSONObject = new JSONObject();
                C1GVX.LJIIIIZZ(jSONObject, "event_type", "nativeError");
                C1GVX.LJFF(jSONObject, "error_code", i);
                C1GVX.LJIIIIZZ(jSONObject, "error_msg", str2);
                if (z) {
                    str3 = "main_frame";
                } else {
                    str3 = "child_resource";
                }
                C1GVX.LJIIIIZZ(jSONObject, Scene.SCENE_SERVICE, str3);
                C1GVX.LJIIIIZZ(jSONObject, "error_url", str);
                C1GVX.LJFF(jSONObject, "http_status", i2);
                this.g.LJJIIJ(webView, "nativeError", jSONObject, null);
                C1553440qPz.LIZ("MonitorCacheInfoHandler");
            }
        });
    }
}
