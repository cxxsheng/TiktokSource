package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21665119jq {
    public static final List<String> LIZLLL = Collections.singletonList("Api");
    public static final String[] LJ = {"GET", "POST"};
    public JSONObject LIZ;
    public final C21664919jo LIZIZ;
    public final C0IE7 LIZJ;

    public static URLConnection LIZ(URL url, Proxy proxy) {
        if (HeliosOptimize.shouldSkip(8400103, url)) {
            return url.openConnection(proxy);
        }
        Object[] objArr = {proxy};
        if (HeliosOptimize.shouldSkip(8400103, url, objArr)) {
            return url.openConnection(proxy);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/net/Proxy;)Ljava/net/URLConnection;");
        extraInfo.setHashTokenValue(746630695);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400103, "java/net/URL", "openConnection", url, objArr, "java.net.URLConnection", extraInfo);
        return resultPreInvoke.isIntercept() ? (URLConnection) resultPreInvoke.getReturnValue() : url.openConnection(proxy);
    }

    public C21665119jq(C21664919jo c21664919jo) {
        this.LIZIZ = c21664919jo;
        this.LIZJ = new C0IE7(c21664919jo);
    }

    public final void LJIIIZ(JSONObject jSONObject) throws JSONException {
        try {
            long jOptLong = jSONObject.optLong("server_time");
            if (jOptLong > 0) {
                final JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("server_time", jOptLong);
                jSONObject2.put("local_time", System.currentTimeMillis() / 1000);
                this.LIZ = jSONObject2;
                if (!C21667519kE.LIZIZ()) {
                    C21667519kE.LIZJ("server_time_sync", new C0H2H() { // from class: X.19j7
                        @Override // X.C0H2H
                        public final Object fetch() {
                            JSONObject jSONObject3 = new JSONObject();
                            C0WNT.LIZIZ(jSONObject2, jSONObject3);
                            try {
                                jSONObject3.put("appId", this.LIZIZ.LIZIZ.LJIIIIZZ);
                                return jSONObject3;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.app1.ser4.Api$1", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                                return jSONObject3;
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.ser4.Api", "updateTimeDiff", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZIZ.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
        }
    }

    public static String LIZJ(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        HashMap map = new HashMap(strArr.length);
        for (String str2 : strArr) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                map.put(str2, queryParameter);
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str3 : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str3, (String) map.get(str3));
        }
        return builderBuildUpon.build().toString();
    }

    public final void LIZIZ(JSONObject jSONObject, boolean z) {
        try {
            if (z) {
                if (this.LIZIZ.LJJ) {
                    jSONObject.put("uid_enable", 1);
                } else {
                    return;
                }
            } else if (this.LIZIZ.getInitConfig() != null && this.LIZIZ.getInitConfig().LJJII) {
                jSONObject.put("event_filter", 1);
            } else {
                return;
            }
            if (this.LIZIZ.LJIJJ) {
                String[] strArrLIZLLL = C0IE7.LIZLLL();
                if (C0IE7.LJFF(strArrLIZLLL)) {
                    jSONObject.put("key", strArrLIZLLL[0]);
                    jSONObject.put("iv", strArrLIZLLL[1]);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.ser4.Api", "fillKeyIvForEncryptResp", "org/json/JSONException", ProfileManager.VERSION);
            this.LIZIZ.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
            this.LIZIZ.LJJLIL.LJIIIIZZ(11, LIZLLL, "fillKeyIvForEncryptResp error", e, new Object[0]);
        }
    }

    public final HashMap LIZLLL(int i, String str, boolean z) {
        HashMap map = new HashMap(2);
        if (this.LIZIZ.LJIJJ) {
            map.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            map.put("Content-Type", "application/json; charset=utf-8");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.ser4.Api", "getHeaders", "java/lang/Throwable", ProfileManager.VERSION);
                this.LIZIZ.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                if (i == 0) {
                    map.put("log-encode-type", "gzip");
                } else if (i == 1 || i == 2) {
                    map.put("log-encode-type", "zstd");
                    map.put("log-encode-token", String.valueOf(0));
                }
            }
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("t=0;n=");
            sb.append(0);
            map.put("x-tt-request-tag", StringBuilderCache.release(sb));
        }
        return map;
    }

    public final void LJI(final int i, final String str, final String str2, final byte[] bArr) {
        if (C21667519kE.LIZIZ()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C21667519kE.LIZJ("do_request_end", new C0H2H() { // from class: X.0IEJ
            @Override // X.C0H2H
            public final Object fetch() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("appId", this.LJFF.LIZIZ.LJIIIIZZ);
                    jSONObject.put("nid", str);
                    jSONObject.put("statusCode", i);
                    jSONObject.put("responseByte", bArr);
                    jSONObject.put("responseString", str2);
                    jSONObject.put("time", jCurrentTimeMillis);
                    return jSONObject;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.app1.ser4.Api$4", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                    this.LJFF.LIZIZ.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                    return jSONObject;
                }
            }
        });
    }

    public final void LJII(final String str, final String str2, final Map map, final byte[] bArr) {
        if (C21667519kE.LIZIZ()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C21667519kE.LIZJ("do_request_begin", new C0H2H() { // from class: X.0IEH
            public final /* synthetic */ int LJ = 1;

            /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
            @Override // X.C0H2H
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object fetch() {
                /*
                    r10 = this;
                    org.json.JSONObject r4 = new org.json.JSONObject
                    r4.<init>()
                    org.json.JSONObject r2 = new org.json.JSONObject
                    r2.<init>()
                    java.util.Map r0 = r3
                    java.lang.String r8 = "1"
                    java.lang.String r7 = "java/lang/Throwable"
                    java.lang.String r6 = "fet"
                    java.lang.String r5 = "c.b.app1.ser4.Api$3"
                    if (r0 == 0) goto L3c
                    java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L38
                    java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L38
                L1e:
                    boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L38
                    if (r0 == 0) goto L3c
                    java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> L38
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L38
                    java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L38
                    java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L38
                    java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L38
                    r2.put(r1, r0)     // Catch: java.lang.Throwable -> L38
                    goto L1e
                L38:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
                L3c:
                    byte[] r9 = r4
                    r3 = 1
                    if (r9 == 0) goto L8a
                    int r0 = r9.length
                    if (r0 <= 0) goto L8a
                    java.lang.String r1 = new java.lang.String
                    r1.<init>(r9)
                    boolean r0 = X.C12ZC.LJII(r1)
                    r9 = 0
                    if (r0 != 0) goto L73
                    java.lang.String r0 = "{"
                    boolean r0 = r1.startsWith(r0)
                    if (r0 == 0) goto L62
                    java.lang.String r0 = "}"
                    boolean r0 = r1.startsWith(r0)
                    if (r0 != 0) goto L72
                L62:
                    java.lang.String r0 = "["
                    boolean r0 = r1.startsWith(r0)
                    if (r0 == 0) goto L73
                    java.lang.String r0 = "]"
                    boolean r0 = r1.endsWith(r0)
                    if (r0 == 0) goto L73
                L72:
                    r9 = 1
                L73:
                    if (r9 == 0) goto L8a
                    org.json.JSONObject r9 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7b
                    r9.<init>(r1)     // Catch: java.lang.Throwable -> L7b
                    goto L8b
                L7b:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
                    X.19jq r0 = r10.LJI
                    X.19jo r0 = r0.LIZIZ
                    X.14wQ r1 = r0.LJJJJL
                    com.bytedance.applog.monitor.v3.StatsCountKeys r0 = com.bytedance.applog.monitor.v3.StatsCountKeys.JSON_ERROR_COUNT
                    r1.LJ(r0, r3)
                L8a:
                    r9 = 0
                L8b:
                    java.lang.String r1 = "appId"
                    X.19jq r0 = r10.LJI     // Catch: java.lang.Throwable -> Lbf
                    X.19jo r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> Lbf
                    java.lang.String r0 = r0.LJIIIIZZ     // Catch: java.lang.Throwable -> Lbf
                    r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lbf
                    java.lang.String r1 = "nid"
                    java.lang.String r0 = r5     // Catch: java.lang.Throwable -> Lbf
                    r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lbf
                    java.lang.String r1 = "url"
                    java.lang.String r0 = r6     // Catch: java.lang.Throwable -> Lbf
                    r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lbf
                    java.lang.String r0 = "data"
                    r4.put(r0, r9)     // Catch: java.lang.Throwable -> Lbf
                    java.lang.String r0 = "header"
                    r4.put(r0, r2)     // Catch: java.lang.Throwable -> Lbf
                    java.lang.String r1 = "method"
                    int r0 = r10.LJ     // Catch: java.lang.Throwable -> Lbf
                    r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lbf
                    java.lang.String r2 = "time"
                    long r0 = r7     // Catch: java.lang.Throwable -> Lbf
                    r4.put(r2, r0)     // Catch: java.lang.Throwable -> Lbf
                    return r4
                Lbf:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
                    X.19jq r0 = r10.LJI
                    X.19jo r0 = r0.LIZIZ
                    X.14wQ r1 = r0.LJJJJL
                    com.bytedance.applog.monitor.v3.StatsCountKeys r0 = com.bytedance.applog.monitor.v3.StatsCountKeys.JSON_ERROR_COUNT
                    r1.LJ(r0, r3)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0IEH.fetch():java.lang.Object");
            }
        });
    }

    public final void LJIIIIZZ(final String str, final String str2, final JSONObject jSONObject, final int i, final Map<String, String> map) {
        if (C21667519kE.LIZIZ()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C21667519kE.LIZJ("do_request_begin", new C0H2H() { // from class: X.0IEI
            @Override // X.C0H2H
            public final Object fetch() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                Map map2 = map;
                if (map2 != null) {
                    try {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject3.put((String) entry.getKey(), entry.getValue());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.ser4.Api$2", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LJI.LIZIZ.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                    }
                }
                try {
                    jSONObject2.put("appId", this.LJI.LIZIZ.LJIIIIZZ);
                    jSONObject2.put("nid", str2);
                    jSONObject2.put("url", str);
                    jSONObject2.put("data", jSONObject);
                    jSONObject2.put("header", jSONObject3);
                    jSONObject2.put("method", i);
                    jSONObject2.put("time", jCurrentTimeMillis);
                    return jSONObject2;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.app1.ser4.Api$2", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                    this.LJI.LIZIZ.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                    return jSONObject2;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0218 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0225 A[Catch: all -> 0x0228, TRY_ENTER, TryCatch #2 {all -> 0x0228, blocks: (B:84:0x01f5, B:88:0x0225, B:89:0x0227), top: B:97:0x01f5 }] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C21672319l0 LJ(int r14, java.lang.String r15, java.util.HashMap<java.lang.String, java.lang.String> r16, byte[] r17, int r18) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21665119jq.LJ(int, java.lang.String, java.util.HashMap, byte[], int):X.19l0");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:251|8|11|(11:255|13|(4:15|249|16|(1:18)(1:19))(3:20|21|272)|22|40|108|109|(4:111|(1:115)|116|(2:224|(1:276))(2:120|(1:275)))(1:227)|228|277|229)(2:257|26)|27|253|28|(6:241|30|237|31|32|(3:247|34|(6:245|36|269|37|273|130)(7:41|267|42|265|43|44|(7:73|80|94|239|95|278|229)(15:50|231|51|230|52|53|(2:55|(1:57)(1:58))|59|(1:61)(1:62)|63|68|259|69|274|70)))(9:78|233|79|80|94|239|95|278|229))(8:92|243|93|94|239|95|278|229)) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01cd, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b6  */
    /* JADX WARN: Type inference failed for: r0v113, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v115 */
    /* JADX WARN: Type inference failed for: r0v116 */
    /* JADX WARN: Type inference failed for: r0v117, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJFF(java.lang.String[] r38, byte[] r39, X.C21664819jn r40, java.lang.String[] r41, int r42, java.lang.String r43, java.util.Map<java.lang.String, java.lang.String> r44, boolean r45) {
        /*
            Method dump skipped, instructions count: 1325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21665119jq.LJFF(java.lang.String[], byte[], X.19jn, java.lang.String[], int, java.lang.String, java.util.Map, boolean):int");
    }
}
