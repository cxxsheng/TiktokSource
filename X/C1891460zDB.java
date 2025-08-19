package X;

import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: X.0zDB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891460zDB extends AbstractC1891450zDA {
    public volatile Call<TypedInput> LJ;
    public C1891510zDG LJFF;
    public int LJI;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(com.bytedance.retrofit2.SsResponse r7) {
        /*
            r6 = 0
            java.lang.String r0 = "max-age=\\d+"
            java.util.regex.Pattern r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)     // Catch: java.lang.Exception -> L4a
            java.util.List r1 = r7.headers()     // Catch: java.lang.Exception -> L4a
            if (r1 == 0) goto L34
            int r0 = r1.size()     // Catch: java.lang.Exception -> L4a
            if (r0 <= 0) goto L34
            java.util.Iterator r3 = r1.iterator()     // Catch: java.lang.Exception -> L4a
        L17:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L34
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Exception -> L4a
            com.bytedance.retrofit2.client.Header r2 = (com.bytedance.retrofit2.client.Header) r2     // Catch: java.lang.Exception -> L4a
            java.lang.String r1 = "Cache-Control"
            java.lang.String r0 = r2.getName()     // Catch: java.lang.Exception -> L4a
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L17
            java.lang.String r5 = r2.getValue()     // Catch: java.lang.Exception -> L4a
            goto L35
        L34:
            r5 = r6
        L35:
            if (r5 != 0) goto L38
            return r6
        L38:
            java.util.regex.Matcher r1 = r4.matcher(r5)     // Catch: java.lang.Exception -> L48
            boolean r0 = r1.find()     // Catch: java.lang.Exception -> L48
            if (r0 == 0) goto L47
            java.lang.String r6 = r1.group()     // Catch: java.lang.Exception -> L48
            return r6
        L47:
            return r6
        L48:
            r4 = move-exception
            goto L4c
        L4a:
            r4 = move-exception
            r5 = r6
        L4c:
            java.lang.String r3 = "c.s.a.u.aw.ima.ttn1"
            java.lang.String r2 = "gcacon10"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891460zDB.LIZJ(com.bytedance.retrofit2.SsResponse):java.lang.String");
    }

    public static boolean LJIIJJI(SsResponse ssResponse) {
        List<Header> listHeaders;
        if (ssResponse == null) {
            return false;
        }
        String[] strArr = {"X-Cache", "X-Cache-new", "X-Cache-Status", "via", "X-Via-Ucdn", "X-Cache-Lookup", "X-Response-Cache", "Ctl-Cache-Status", "Via"};
        int i = 0;
        do {
            listHeaders = ssResponse.raw().headers(strArr[i]);
            if (listHeaders != null && listHeaders.size() > 0) {
                break;
            }
            i++;
        } while (i < 9);
        if (!CollectionUtils.isEmpty(listHeaders)) {
            for (Header header : listHeaders) {
                if (header != null) {
                    String value = header.getValue();
                    if (!TextUtils.isEmpty(value) && value.toLowerCase(Locale.getDefault()).contains("hit")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String LIZLLL(String str, List list) {
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                if (str.equalsIgnoreCase(header.getName())) {
                    return header.getValue();
                }
            }
            return null;
        }
        return null;
    }

    public static void LJFF(List list, String[] strArr) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Header header = (Header) it.next();
                        if ("x-net-info.remoteaddr".equals(header.getName())) {
                            strArr[0] = header.getValue();
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ttn1", "gouip", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static void LJI(List list, InterfaceC1888650z8e interfaceC1888650z8e) {
        if (list != null) {
            try {
                if (!list.isEmpty() && interfaceC1888650z8e != null) {
                    String strLIZLLL = LIZLLL("x-imagex-blurhash", list);
                    if (!TextUtils.isEmpty(strLIZLLL)) {
                        String strLIZLLL2 = LIZLLL("X-Length", list);
                        if (!TextUtils.isEmpty(strLIZLLL2)) {
                            ((C1888630z8c) interfaceC1888650z8e).LIZ(strLIZLLL, strLIZLLL2);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ttn1", "hbluhasfhea", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010 A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:4:0x0004, B:10:0x001c, B:6:0x0010, B:8:0x0014, B:12:0x0024), top: B:17:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.InterfaceC1888650z8e r6, java.lang.Throwable r7) {
        /*
            r5 = this;
            if (r6 == 0) goto L3b
            if (r7 == 0) goto L10
            java.lang.String r1 = "request canceled"
            java.lang.String r0 = r7.getMessage()     // Catch: java.lang.Throwable -> L2c
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L1c
        L10:
            com.bytedance.retrofit2.Call<com.bytedance.retrofit2.mime.TypedInput> r0 = r5.LJ     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L24
            com.bytedance.retrofit2.Call<com.bytedance.retrofit2.mime.TypedInput> r0 = r5.LJ     // Catch: java.lang.Throwable -> L2c
            boolean r0 = r0.isCanceled()     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L24
        L1c:
            X.0z8c r6 = (X.C1888630z8c) r6     // Catch: java.lang.Throwable -> L2c
            com.facebook.imagepipeline.producers.NetworkFetcher$Callback r0 = r6.LIZ     // Catch: java.lang.Throwable -> L2c
            r0.onCancellation()     // Catch: java.lang.Throwable -> L2c
            return
        L24:
            X.0z8c r6 = (X.C1888630z8c) r6     // Catch: java.lang.Throwable -> L2c
            com.facebook.imagepipeline.producers.NetworkFetcher$Callback r0 = r6.LIZ     // Catch: java.lang.Throwable -> L2c
            r0.onFailure(r7)     // Catch: java.lang.Throwable -> L2c
            return
        L2c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ima.ttn1"
            java.lang.String r2 = "hcan1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891460zDB.LJII(X.0z8e, java.lang.Throwable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d A[Catch: JSONException -> 0x0047, TryCatch #0 {JSONException -> 0x0047, blocks: (B:2:0x0000, B:5:0x000c, B:7:0x0012, B:9:0x001a, B:12:0x0022, B:14:0x0028, B:16:0x0030, B:19:0x0038, B:21:0x003e, B:23:0x0043, B:15:0x002d, B:8:0x0017), top: B:28:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017 A[Catch: JSONException -> 0x0047, TryCatch #0 {JSONException -> 0x0047, blocks: (B:2:0x0000, B:5:0x000c, B:7:0x0012, B:9:0x001a, B:12:0x0022, B:14:0x0028, B:16:0x0030, B:19:0x0038, B:21:0x003e, B:23:0x0043, B:15:0x002d, B:8:0x0017), top: B:28:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(org.json.JSONObject r10, X.C1891210zCm r11) throws org.json.JSONException {
        /*
            long r1 = r11.LIZIZ     // Catch: org.json.JSONException -> L47
            r8 = 0
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            java.lang.String r7 = "queue_time"
            r3 = -1
            if (r0 == 0) goto L17
            long r5 = r11.LIZ     // Catch: org.json.JSONException -> L47
            int r0 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r0 == 0) goto L17
            long r1 = r1 - r5
            r10.put(r7, r1)     // Catch: org.json.JSONException -> L47
            goto L1a
        L17:
            r10.put(r7, r3)     // Catch: org.json.JSONException -> L47
        L1a:
            long r1 = r11.LIZJ     // Catch: org.json.JSONException -> L47
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            java.lang.String r7 = "fetch_time"
            if (r0 == 0) goto L2d
            long r5 = r11.LIZIZ     // Catch: org.json.JSONException -> L47
            int r0 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r0 == 0) goto L2d
            long r1 = r1 - r5
            r10.put(r7, r1)     // Catch: org.json.JSONException -> L47
            goto L30
        L2d:
            r10.put(r7, r3)     // Catch: org.json.JSONException -> L47
        L30:
            long r1 = r11.LIZJ     // Catch: org.json.JSONException -> L47
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            java.lang.String r7 = "total_time"
            if (r0 == 0) goto L43
            long r5 = r11.LIZ     // Catch: org.json.JSONException -> L47
            int r0 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r0 == 0) goto L43
            long r1 = r1 - r5
            r10.put(r7, r1)     // Catch: org.json.JSONException -> L47
            return
        L43:
            r10.put(r7, r3)     // Catch: org.json.JSONException -> L47
            return
        L47:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ima.ttn1"
            java.lang.String r2 = "hreti"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891460zDB.LJIIJ(org.json.JSONObject, X.0zCm):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1891210zCm r23, X.InterfaceC1888650z8e r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891460zDB.LIZIZ(X.0zCm, X.0z8e):void");
    }

    public static void LJ(HttpRequestInfo httpRequestInfo, List list, C1891510zDG c1891510zDG, Exception exc) {
        if (httpRequestInfo == null) {
            return;
        }
        try {
            if (!StringUtils.isEmpty(httpRequestInfo.remoteIp)) {
                return;
            }
            String strLIZ = null;
            if (list != null && list.size() > 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Header header = (Header) it.next();
                    if ("x-net-info.remoteaddr".equalsIgnoreCase(header.getName())) {
                        strLIZ = header.getValue();
                    }
                }
            }
            if (StringUtils.isEmpty(strLIZ) && c1891510zDG != null) {
                strLIZ = c1891510zDG.remoteIp;
            }
            if (StringUtils.isEmpty(strLIZ)) {
                strLIZ = AbstractC1891450zDA.LIZ(exc);
            }
            if (StringUtils.isEmpty(strLIZ)) {
                return;
            }
            httpRequestInfo.remoteIp = strLIZ;
            T t2 = httpRequestInfo.reqContext;
            if (t2 != 0) {
                t2.remoteIp = strLIZ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ttn1", "gouip", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LJIIIIZZ(SsResponse ssResponse, C1891210zCm c1891210zCm, final Throwable th, long j, long j2) {
        final long j3;
        final String string;
        final HttpRequestInfo httpRequestInfo;
        final long j4 = j2;
        if (c1891210zCm != null) {
            try {
                String[] strArr = new String[1];
                if (ssResponse != null) {
                    LJFF(ssResponse.headers(), strArr);
                }
                if (StringUtils.isEmpty(strArr[0])) {
                    strArr[0] = AbstractC1891450zDA.LIZ(th);
                }
                j3 = c1891210zCm.LIZ;
                if (j > 0) {
                    j4 = j;
                }
                string = null;
                if (StringUtils.isEmpty(null)) {
                    if (ssResponse != null) {
                        string = ssResponse.raw().getUrl();
                    } else {
                        string = c1891210zCm.LJFF.toString();
                    }
                }
                Logger.debug();
                if (th instanceof CronetIOException) {
                    BaseHttpRequestInfo requestInfo = ((CronetIOException) th).getRequestInfo();
                    if (requestInfo instanceof HttpRequestInfo) {
                        httpRequestInfo = (HttpRequestInfo) requestInfo;
                    } else {
                        httpRequestInfo = new HttpRequestInfo();
                        httpRequestInfo.httpClientType = 0;
                        httpRequestInfo.requestLog = ((CronetIOException) th).getRequestLog();
                    }
                } else {
                    httpRequestInfo = new HttpRequestInfo();
                }
                httpRequestInfo.remoteIp = strArr[0];
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                InterfaceC1891570zDM interfaceC1891570zDM = this.LIZIZ;
                if (interfaceC1891570zDM != null) {
                    final C1A63 c1a63 = (C1A63) interfaceC1891570zDM;
                    Task.callInBackground(new Callable<Object>() { // from class: X.0jYv
                        public final /* synthetic */ JSONObject f = null;

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            C1A63 c1a632 = c1a63;
                            long j5 = j4;
                            long j6 = j3;
                            String str = string;
                            HttpRequestInfo httpRequestInfo2 = httpRequestInfo;
                            Throwable th3 = th;
                            c1a632.getClass();
                            TerminalMonitor.monitorCommonLog("aweme_image_api", "", C1A63.LIZIZ(false, j5, j6, str, httpRequestInfo2, th3));
                            try {
                                String[] strArr2 = new String[1];
                                C2178201A6l.LIZIZ(th, strArr2);
                                if (StringUtils.isEmpty(strArr2[0])) {
                                    HttpRequestInfo httpRequestInfo3 = httpRequestInfo;
                                }
                                JSONObject jSONObject = this.f;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                C1A63.LIZJ(httpRequestInfo, jSONObject);
                                if (ApmContext.isDebugMode()) {
                                    throw new RuntimeException("ImageMonitor has not worked, please use ByteFresco or ByteGlide");
                                }
                                return null;
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.ima.FrescoTTNetImageCallBack$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                                return null;
                            }
                        }
                    });
                }
            } catch (Throwable th3) {
                th = th3;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ttn1", "hexc", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final void LJIIIZ(SsResponse ssResponse, C1891210zCm c1891210zCm, Throwable th, HttpRequestInfo httpRequestInfo, int i, long j, long j2) {
        long j3 = j2;
        if (c1891210zCm != null) {
            try {
                long j4 = c1891210zCm.LIZ;
                if (j > 0) {
                    j3 = j;
                }
                String string = null;
                if (StringUtils.isEmpty(null)) {
                    if (ssResponse == null) {
                        string = c1891210zCm.LJFF.toString();
                    } else {
                        string = ssResponse.raw().getUrl();
                    }
                }
                Logger.debug();
                C1887030z62 c1887030z62 = new C1887030z62();
                c1887030z62.LIZ = ssResponse;
                c1887030z62.LIZIZ = string;
                if (this.LIZJ != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("requestId", c1891210zCm.LIZLLL);
                    jSONObject.put("retryCount", i);
                    this.LIZJ.LIZIZ(j3, j4, c1887030z62, httpRequestInfo, th, jSONObject);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ima.ttn1", "hexc", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }
}
