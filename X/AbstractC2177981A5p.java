package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.TTNetInitMetrics;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.frameworks.baselib.network.http.parser.MimeType;
import com.bytedance.frameworks.baselib.network.http.parser.MimeTypeParseException;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.IRequestInfo;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.1A5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC2177981A5p implements SsCall, IRequestInfo, InterfaceC2178011A5s {
    public static volatile boolean e = true;
    public static volatile boolean f = false;
    public final Request a;
    public BaseHttpRequestInfo b = BaseHttpRequestInfo.createHttpRequestInfo();
    public final boolean c;
    public volatile boolean d;

    public boolean LJIIIZ() {
        return false;
    }

    public void LJIIJ(Exception exc) {
    }

    public abstract void LJIILJJIL(RetrofitMetrics retrofitMetrics);

    public abstract Context LJIILLIIL();

    public int LJIJ(IOException iOException) {
        return -1;
    }

    public void LJIJJ() {
    }

    public void LJIL(Exception exc) {
    }

    public void LJJ(TypedInput typedInput) {
    }

    public abstract void LJJI(String str, Request request, BaseHttpRequestInfo baseHttpRequestInfo, Map<String, String> map);

    @Override // com.bytedance.retrofit2.client.SsCall
    public final Request getRequest() {
        return this.a;
    }

    @Override // com.bytedance.retrofit2.IRequestInfo
    public final Object getRequestInfo() {
        return this.b;
    }

    public final void LJIIJJI() throws NetworkNotAvailabeException {
        if (!LJIIIZ() && LJIILLIIL() != null && !NetworkUtils.isNetworkAvailable(LJIILLIIL())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network not available for ");
            sb.append(this.a.getPath());
            NetworkNotAvailabeException networkNotAvailabeException = new NetworkNotAvailabeException(StringBuilderCache.release(sb));
            networkNotAvailabeException.setInfo(false, false, this.a.getUrl(), "", this.b);
            throw networkNotAvailabeException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012d A[Catch: all -> 0x015a, TRY_ENTER, TryCatch #12 {all -> 0x015a, blocks: (B:64:0x012d, B:66:0x0134, B:68:0x013f, B:69:0x0140, B:71:0x0144, B:73:0x0150, B:74:0x0151, B:75:0x0158, B:76:0x0159), top: B:107:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159 A[Catch: all -> 0x015a, TRY_LEAVE, TryCatch #12 {all -> 0x015a, blocks: (B:64:0x012d, B:66:0x0134, B:68:0x013f, B:69:0x0140, B:71:0x0144, B:73:0x0150, B:74:0x0151, B:75:0x0158, B:76:0x0159), top: B:107:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0171  */
    @Override // com.bytedance.retrofit2.client.SsCall
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.retrofit2.client.Response execute() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2177981A5p.execute():com.bytedance.retrofit2.client.Response");
    }

    public IOException LJIIL(Exception exc) {
        return new IOException(exc.getMessage(), exc.getCause());
    }

    public AbstractC2177981A5p(Request request) {
        this.a = request;
        if (request.getMetrics() != null) {
            this.b.attachMetrics(request.getMetrics());
        }
        this.b.metrics.ResetNetworkLibMetrics();
        this.b.metrics.retrofit.eventTs.cronetInitStart = TTNetInitMetrics.LJ().LJIILIIL;
        this.b.metrics.retrofit.eventTs.cronetInitEnd = TTNetInitMetrics.LJ().LJJIJL;
        BaseHttpRequestInfo baseHttpRequestInfo = this.b;
        baseHttpRequestInfo.metrics.ttnetVersion = "4.2.243.8-douyin";
        baseHttpRequestInfo.downloadFile = request.isResponseStreaming();
        if (request.getExtraInfo() instanceof BaseRequestContext) {
            this.b.reqContext = (T) request.getExtraInfo();
            T t2 = this.b.reqContext;
            this.c = t2.bypass_network_status_check;
            List<C2178021A5t> list = t2.rotationHostRetryInfoList;
            if (list != null && list.size() > 0 && list.size() <= 3) {
                this.b.rotationHostPathRetryHandler = new C20318214Vl(list);
            }
        }
    }

    public static String LJIILL(Map<String, List<String>> map) {
        List<String> value;
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                        if (entry != null) {
                            String key = entry.getKey();
                            if (!StringUtils.isEmpty(key) && (value = entry.getValue()) != null && !value.isEmpty()) {
                                StringBuilder sb = new StringBuilder();
                                int i = 0;
                                for (String str : value) {
                                    if (!StringUtils.isEmpty(str)) {
                                        if (i == 0) {
                                            sb.append(str);
                                        } else {
                                            sb.append("; ");
                                            sb.append(str);
                                        }
                                        i++;
                                    }
                                }
                                jSONObject.put(key, sb.toString());
                            }
                        }
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.BaseSsCall", "galheafie1str", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return "";
    }

    public static void LJIIZILJ(String str, BaseHttpRequestInfo baseHttpRequestInfo) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        try {
            baseHttpRequestInfo.remoteIp = str;
            T t2 = baseHttpRequestInfo.reqContext;
            if (t2 != 0) {
                t2.remoteIp = str;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.BaseSsCall", "grem1ip", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJJIIJZLJL(Request request, BaseHttpRequestInfo baseHttpRequestInfo) {
        NetworkParams.tryApiProcessHookInit(baseHttpRequestInfo.metrics);
        if (!NetworkParams.interceptCookie(request.getExtraInfo())) {
            baseHttpRequestInfo.metrics.tryInitCookieManagerStart();
            NetworkParams.tryCookieManagerInit();
            baseHttpRequestInfo.metrics.tryInitCookieManagerEnd();
        }
    }

    public static boolean LJIJI(Request request, InterfaceC2178011A5s interfaceC2178011A5s) {
        if (request.isResponseStreaming()) {
            if (interfaceC2178011A5s.LIZIZ() >= 200 && interfaceC2178011A5s.LIZIZ() < 300) {
                return true;
            }
            return false;
        }
        if (interfaceC2178011A5s.LIZIZ() == 200) {
            return true;
        }
        return false;
    }

    public static List<Header> LJIILIIL(InterfaceC2178011A5s interfaceC2178011A5s, List<String> list) {
        Map<String, List<String>> mapLJFF = interfaceC2178011A5s.LJFF();
        if (mapLJFF == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : mapLJFF.entrySet()) {
            String key = entry.getKey();
            if (key != null && list != null && !list.isEmpty()) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (key.equalsIgnoreCase(it.next())) {
                        break;
                    }
                }
            }
            Iterator<String> it2 = entry.getValue().iterator();
            while (it2.hasNext()) {
                arrayList.add(new Header(key, it2.next()));
            }
        }
        return arrayList;
    }

    public void LJIJJLI(BaseHttpRequestInfo baseHttpRequestInfo, InterfaceC2178011A5s interfaceC2178011A5s) {
        String baseType;
        JSONObject jSONObjectLIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        baseHttpRequestInfo.responseBack = jCurrentTimeMillis;
        baseHttpRequestInfo.completeReadResponse = jCurrentTimeMillis;
        String strContentType = interfaceC2178011A5s.contentType();
        try {
        } catch (MimeTypeParseException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.BaseHttpClient", "gcon2basty", "com/bytedance/frameworks/baselib/network/http/parser/MimeTypeParseException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (StringUtils.isEmpty(strContentType)) {
            baseType = "";
        } else {
            baseType = new MimeType(strContentType).getBaseType();
        }
        baseHttpRequestInfo.contentType = baseType;
        LJIIZILJ(interfaceC2178011A5s.LJI("x-net-info.remoteaddr"), baseHttpRequestInfo);
        T t2 = baseHttpRequestInfo.reqContext;
        if (t2 != 0) {
            t2.status = interfaceC2178011A5s.LIZIZ();
        }
        String strLJI = interfaceC2178011A5s.LJI("X-TT-LOGID");
        baseHttpRequestInfo.traceCode = strLJI;
        if (strLJI == null) {
            baseHttpRequestInfo.traceCode = "";
        }
        baseHttpRequestInfo.metrics.traceCode = baseHttpRequestInfo.traceCode;
        baseHttpRequestInfo.fromCache = interfaceC2178011A5s.LIZ();
        try {
            long j = baseHttpRequestInfo.turingCallbackDuration;
            if (j >= 0) {
                baseHttpRequestInfo.extraInfo.put("turing_callback", j);
            }
            long j2 = baseHttpRequestInfo.retryForAccountCallbackDuration;
            if (j2 >= 0) {
                baseHttpRequestInfo.extraInfo.put("retry_for_account_cost", j2);
            }
            if (baseHttpRequestInfo.bdTuringRetry) {
                baseHttpRequestInfo.extraInfo.put("turing_retry", ProfileManager.VERSION);
            }
            if (baseHttpRequestInfo.accountRetry) {
                baseHttpRequestInfo.extraInfo.put("account_retry", ProfileManager.VERSION);
            }
            String str = baseHttpRequestInfo.retryByHeaderFilterKey;
            if (str != null) {
                baseHttpRequestInfo.extraInfo.put("retry_by_header", str);
            }
            C20318214Vl c20318214Vl = baseHttpRequestInfo.rotationHostPathRetryHandler;
            if (c20318214Vl != null && (jSONObjectLIZ = c20318214Vl.LIZ()) != null && jSONObjectLIZ.length() > 0) {
                baseHttpRequestInfo.extraInfo.put("rotation_host_retry", jSONObjectLIZ);
                baseHttpRequestInfo.metrics.setRotationHostRetryInfo(jSONObjectLIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.BaseSsCall", "onFinalResponseHeaderReceived", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIIZI(com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo r7, X.InterfaceC2178011A5s r8, java.lang.Exception r9) {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "c.b.fr.bas.n.ht.im.BaseSsCall"
            java.util.Map r0 = r8.LJFF()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r2 = LJIILL(r0)     // Catch: java.lang.Throwable -> L4c
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L4c
            if (r0 != 0) goto L1b
            org.json.JSONObject r1 = r7.extraInfo     // Catch: java.lang.Throwable -> L4c
            java.lang.String r0 = "response-headers"
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L4c
        L1b:
            java.lang.String r6 = r9.getMessage()     // Catch: java.lang.Throwable -> L4c
            java.lang.Throwable r2 = r9.getCause()     // Catch: java.lang.Throwable -> L4c
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L4c
            if (r0 != 0) goto L44
            if (r2 == 0) goto L44
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> L4c
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L4c
            if (r0 != 0) goto L44
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            r0.<init>()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r1 = ", cause = "
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r6 = O.O.C(r6, r1, r0)     // Catch: java.lang.Throwable -> L4c
        L44:
            org.json.JSONObject r1 = r7.extraInfo     // Catch: java.lang.Throwable -> L4c
            java.lang.String r0 = "ex"
            r1.put(r0, r6)     // Catch: java.lang.Throwable -> L4c
            goto L55
        L4c:
            r1 = move-exception
            java.lang.String r0 = "updateRequestInfoWithException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L55:
            java.lang.String r0 = r7.remoteIp
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r0)
            if (r0 == 0) goto L89
            java.lang.String r1 = r9.getMessage()     // Catch: java.lang.Throwable -> L7b
            if (r1 == 0) goto L84
            java.lang.String r0 = r9.getMessage()     // Catch: java.lang.Throwable -> L7b
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L7b
            if (r0 != 0) goto L84
            java.lang.String r0 = "\\|"
            java.lang.String[] r2 = r1.split(r0)     // Catch: java.lang.Throwable -> L7b
            int r1 = r2.length     // Catch: java.lang.Throwable -> L7b
            r0 = 2
            if (r1 < r0) goto L84
            r0 = 0
            r0 = r2[r0]     // Catch: java.lang.Throwable -> L7b
            goto L86
        L7b:
            r1 = move-exception
            java.lang.String r0 = "ghosadd"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L84:
            java.lang.String r0 = ""
        L86:
            LJIIZILJ(r0, r7)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2177981A5p.LJJIIZI(com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo, X.1A5s, java.lang.Exception):void");
    }

    public final void LJJIII(Request request, BaseHttpRequestInfo baseHttpRequestInfo, InterfaceC2178011A5s interfaceC2178011A5s, Map<String, String> map) throws InterruptedException, IOException {
        interfaceC2178011A5s.LJII();
        baseHttpRequestInfo.requestRetryStart = System.currentTimeMillis();
        LJJI(request.getUrl(), request, baseHttpRequestInfo, map);
        try {
            LJIILJJIL(baseHttpRequestInfo.metrics);
            LJJIIJ(request, baseHttpRequestInfo, this, false, false);
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.im.BaseSsCall", "retcureoneti", "java/io/IOException", ProfileManager.VERSION);
            LJJIIZ(request, LJIJ(e2), baseHttpRequestInfo, interfaceC2178011A5s, e2, false);
        }
    }

    public final List<String> LJJIIJ(Request request, BaseHttpRequestInfo baseHttpRequestInfo, InterfaceC2178011A5s interfaceC2178011A5s, boolean z, boolean z2) throws InterruptedException {
        Request requestBuild = request;
        C0VUQ c0vuqShouldRetryRequestOnceTime = NetworkParams.shouldRetryRequestOnceTime(requestBuild, interfaceC2178011A5s.LIZIZ(), baseHttpRequestInfo, requestBuild.getHeaders(), interfaceC2178011A5s.LJFF(), z, z2);
        ArrayList arrayList = null;
        if (c0vuqShouldRetryRequestOnceTime != null && c0vuqShouldRetryRequestOnceTime.LIZ) {
            if (baseHttpRequestInfo.rotationHostRetry) {
                Request.Builder builderNewBuilder = requestBuild.newBuilder();
                builderNewBuilder.url(null);
                requestBuild = builderNewBuilder.build();
            }
            LJJIII(requestBuild, baseHttpRequestInfo, interfaceC2178011A5s, c0vuqShouldRetryRequestOnceTime.LIZJ);
            return null;
        }
        if (!StringUtils.isEmpty(baseHttpRequestInfo.retryByHeaderFilterKey) && (c0vuqShouldRetryRequestOnceTime == null || c0vuqShouldRetryRequestOnceTime.LIZIZ)) {
            arrayList = new ArrayList();
            if (!StringUtils.isEmpty(baseHttpRequestInfo.retryByHeaderFilterKey)) {
                arrayList.add(baseHttpRequestInfo.retryByHeaderFilterKey);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJJIFFI(com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo r15, java.util.Map r16, int r17, java.io.InputStream r18, java.lang.String r19) throws java.io.IOException {
        /*
            r10 = r18
            java.lang.String r4 = "1"
            java.lang.String r3 = "prhterres1"
            java.lang.String r2 = "c.b.fr.bas.n.ht.im.BaseSsCall"
            r7 = 0
            if (r10 != 0) goto Lc
            return r7
        Lc:
            r1 = 1
            int[] r11 = new int[r1]     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L8e
            com.bytedance.retrofit2.RetrofitMetrics r0 = r15.metrics     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L8e
            r8 = 0
            r5 = r16
            java.io.InputStream r10 = com.bytedance.frameworks.baselib.network.http.parser.StreamParser.processInputStream(r10, r5, r8, r0)     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L8e
            com.bytedance.retrofit2.RetrofitMetrics r12 = r15.metrics     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L8e
            boolean r14 = r15.useCronetInputStreamWithTTBuffer     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L8e
            r9 = r17
            r13 = r8
            byte[] r5 = com.bytedance.frameworks.baselib.network.http.parser.StreamParser.readResponseInternal(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> L82 java.lang.Throwable -> L8e
            com.bytedance.frameworks.baselib.network.http.parser.StreamParser.safeClose(r10)
            if (r5 == 0) goto L81
            int r0 = r5.length
            if (r0 <= 0) goto L81
            r8 = r19
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r8)
            if (r0 != 0) goto L81
            boolean r0 = com.bytedance.common.utility.Logger.debug()
            if (r0 != 0) goto L46
            T extends com.bytedance.frameworks.baselib.network.http.BaseRequestContext r0 = r15.reqContext
            if (r0 == 0) goto L44
            boolean r0 = r0.read_error_response
            if (r0 == 0) goto L44
        L41:
            if (r1 == 0) goto L81
            goto L46
        L44:
            r1 = 0
            goto L41
        L46:
            com.bytedance.frameworks.baselib.network.http.parser.MimeType r6 = new com.bytedance.frameworks.baselib.network.http.parser.MimeType     // Catch: java.lang.Throwable -> L77
            r6.<init>(r8)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "text"
            java.lang.String r0 = r6.getPrimaryType()     // Catch: java.lang.Throwable -> L77
            boolean r0 = r1.equalsIgnoreCase(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 != 0) goto L63
            java.lang.String r1 = "application/json"
            java.lang.String r0 = r6.getBaseType()     // Catch: java.lang.Throwable -> L77
            boolean r0 = r1.equalsIgnoreCase(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L81
        L63:
            java.lang.String r0 = "charset"
            java.lang.String r1 = r6.getParameter(r0)     // Catch: java.lang.Throwable -> L77
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L71
            java.lang.String r1 = "utf-8"
        L71:
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Throwable -> L77
            r0.<init>(r5, r1)     // Catch: java.lang.Throwable -> L77
            return r0
        L77:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            return r7
        L81:
            return r7
        L82:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L8e
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L8e
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L8e
            throw r0     // Catch: java.lang.Throwable -> L8e
        L8e:
            r0 = move-exception
            com.bytedance.frameworks.baselib.network.http.parser.StreamParser.safeClose(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2177981A5p.LJJIFFI(com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo, java.util.Map, int, java.io.InputStream, java.lang.String):java.lang.String");
    }

    public static TypedInput LJJII(String str, final Request request, final BaseHttpRequestInfo baseHttpRequestInfo, final InterfaceC2178011A5s interfaceC2178011A5s, final SsCall ssCall) {
        boolean z;
        boolean z2;
        T t2;
        baseHttpRequestInfo.metrics.processResponseBodyStart();
        try {
            T t3 = baseHttpRequestInfo.reqContext;
            if (t3 != 0 && t3.force_handle_response) {
                z = true;
            } else {
                z = false;
            }
            TypedInput typedInput = new TypedInput() { // from class: X.1A5r
                public volatile C1292750jdW LIZ;

                @Override // com.bytedance.retrofit2.mime.TypedInput
                public final long length() {
                    return interfaceC2178011A5s.LJIIIIZZ();
                }

                @Override // com.bytedance.retrofit2.mime.TypedInput
                public final String mimeType() {
                    return interfaceC2178011A5s.contentType();
                }

                @Override // com.bytedance.retrofit2.mime.TypedInput
                public final InputStream in() {
                    if (this.LIZ == null) {
                        synchronized (this) {
                            if (this.LIZ == null) {
                                this.LIZ = LIZ();
                            }
                        }
                    }
                    return this.LIZ;
                }

                /* JADX WARN: Type inference failed for: r2v3, types: [X.0jdW] */
                public final C1292750jdW LIZ() throws HttpResponseException {
                    InputStream inputStreamLJ;
                    try {
                        try {
                            inputStreamLJ = interfaceC2178011A5s.inputStream();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.im.BaseSsCall$1", "getInputStreamWrap", "java/lang/Exception", ProfileManager.VERSION);
                            inputStreamLJ = interfaceC2178011A5s.LJ();
                        }
                        return new InputStream(StreamParser.processInputStream(inputStreamLJ, interfaceC2178011A5s.LJFF(), interfaceC2178011A5s.LIZLLL(), baseHttpRequestInfo.metrics), ssCall, baseHttpRequestInfo) { // from class: X.0jdW
                            public final InputStream a;
                            public final SsCall b;
                            public final BaseHttpRequestInfo c;

                            @Override // java.io.InputStream
                            public final int available() {
                                InputStream inputStream = this.a;
                                if (inputStream != null) {
                                    return inputStream.available();
                                }
                                return super.available();
                            }

                            @Override // java.io.InputStream
                            public final boolean markSupported() {
                                InputStream inputStream = this.a;
                                if (inputStream != null) {
                                    return inputStream.markSupported();
                                }
                                return super.markSupported();
                            }

                            @Override // java.io.InputStream
                            public final synchronized void reset() {
                                InputStream inputStream = this.a;
                                if (inputStream != null) {
                                    inputStream.reset();
                                } else {
                                    super.reset();
                                }
                            }

                            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                            public final void close() throws IOException {
                                try {
                                    InputStream inputStream = this.a;
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    SsCall ssCall2 = this.b;
                                    if (ssCall2 != null) {
                                        ssCall2.cancel();
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.InputStreamWrap", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                }
                                super.close();
                            }

                            @Override // java.io.InputStream
                            public final int read() throws IOException {
                                int i;
                                RetrofitMetrics retrofitMetrics = this.c.metrics;
                                if (retrofitMetrics != null) {
                                    retrofitMetrics.readResponseBodyStart();
                                }
                                try {
                                    try {
                                        InputStream inputStream = this.a;
                                        if (inputStream != null) {
                                            i = inputStream.read();
                                        } else {
                                            i = -1;
                                        }
                                        if (i == -1) {
                                            close();
                                        }
                                        return i;
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.InputStreamWrap", "rea", "java/lang/Exception", ProfileManager.VERSION);
                                        throw e3;
                                    }
                                } finally {
                                    RetrofitMetrics retrofitMetrics2 = this.c.metrics;
                                    if (retrofitMetrics2 != null) {
                                        retrofitMetrics2.readResponseBodyEnd();
                                    }
                                }
                            }

                            @Override // java.io.InputStream
                            public final long skip(long j) {
                                InputStream inputStream = this.a;
                                if (inputStream != null) {
                                    return inputStream.skip(j);
                                }
                                return super.skip(j);
                            }

                            @Override // java.io.InputStream
                            public final synchronized void mark(int i) {
                                InputStream inputStream = this.a;
                                if (inputStream != null) {
                                    inputStream.mark(i);
                                } else {
                                    super.mark(i);
                                }
                            }

                            @Override // java.io.InputStream
                            public final int read(byte[] bArr) throws IOException {
                                int i;
                                RetrofitMetrics retrofitMetrics = this.c.metrics;
                                if (retrofitMetrics != null) {
                                    retrofitMetrics.readResponseBodyStart();
                                }
                                try {
                                    try {
                                        InputStream inputStream = this.a;
                                        if (inputStream != null) {
                                            i = inputStream.read(bArr);
                                        } else {
                                            i = super.read(bArr);
                                        }
                                        if (i == -1) {
                                            close();
                                        }
                                        return i;
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.InputStreamWrap", "rea", "java/lang/Exception", ProfileManager.VERSION);
                                        throw e3;
                                    }
                                } finally {
                                    RetrofitMetrics retrofitMetrics2 = this.c.metrics;
                                    if (retrofitMetrics2 != null) {
                                        retrofitMetrics2.readResponseBodyEnd();
                                    }
                                }
                            }

                            {
                                this.a = inputStream;
                                this.b = ssCall;
                                this.c = baseHttpRequestInfo;
                            }

                            @Override // java.io.InputStream
                            public final int read(byte[] bArr, int i, int i2) throws IOException {
                                int i3;
                                RetrofitMetrics retrofitMetrics = this.c.metrics;
                                if (retrofitMetrics != null) {
                                    retrofitMetrics.readResponseBodyStart();
                                }
                                try {
                                    try {
                                        InputStream inputStream = this.a;
                                        if (inputStream != null) {
                                            i3 = inputStream.read(bArr, i, i2);
                                        } else {
                                            i3 = super.read(bArr, i, i2);
                                        }
                                        if (i3 == -1) {
                                            close();
                                        }
                                        return i3;
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.InputStreamWrap", "rea", "java/lang/Exception", ProfileManager.VERSION);
                                        throw e3;
                                    }
                                } finally {
                                    RetrofitMetrics retrofitMetrics2 = this.c.metrics;
                                    if (retrofitMetrics2 != null) {
                                        retrofitMetrics2.readResponseBodyEnd();
                                    }
                                }
                            }
                        };
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.im.BaseSsCall$1", "getInputStreamWrap", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reason = ");
                        sb.append(interfaceC2178011A5s.LIZJ());
                        sb.append(", exception = ");
                        sb.append(e3.getMessage());
                        throw new HttpResponseException(interfaceC2178011A5s.LIZIZ(), StringBuilderCache.release(sb), request.getPath(), null);
                    }
                }
            };
            if (request.isResponseStreaming() && (LJIJI(request, interfaceC2178011A5s) || z)) {
                return typedInput;
            }
            if (e && f) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = baseHttpRequestInfo.useCronetInputStreamWithTTBuffer;
            InputStream inputStream = null;
            str = null;
            str = null;
            str = null;
            str = null;
            str = null;
            str = null;
            String str2 = null;
            try {
                int[] iArr = new int[1];
                InputStream inputStreamIn = typedInput.in();
                try {
                    byte[] responseInternal = StreamParser.readResponseInternal(interfaceC2178011A5s.LIZLLL(), request.getMaxLength(), inputStreamIn, iArr, baseHttpRequestInfo.metrics, z2, z3);
                    StreamParser.safeClose(inputStreamIn);
                    if (!LJIJI(request, interfaceC2178011A5s) && !z) {
                        if (responseInternal != null && responseInternal.length > 0 && !StringUtils.isEmpty(interfaceC2178011A5s.contentType()) && (Logger.debug() || ((t2 = baseHttpRequestInfo.reqContext) != 0 && t2.read_error_response))) {
                            try {
                                MimeType mimeType = new MimeType(interfaceC2178011A5s.contentType());
                                if ("text".equalsIgnoreCase(mimeType.getPrimaryType()) || "application/json".equalsIgnoreCase(mimeType.getBaseType())) {
                                    String parameter = mimeType.getParameter("charset");
                                    if (StringUtils.isEmpty(parameter)) {
                                        parameter = "utf-8";
                                    }
                                    str2 = new String(responseInternal, parameter);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.BaseSsCall", "processResponseBody", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                        HttpResponseException httpResponseException = new HttpResponseException(interfaceC2178011A5s.LIZIZ(), "", request.getPath(), str2);
                        if (request.isResponseStreaming() || interfaceC2178011A5s.LIZIZ() == 304) {
                            httpResponseException.setInfo(true, false, str, baseHttpRequestInfo.traceCode, baseHttpRequestInfo);
                            throw httpResponseException;
                        }
                        throw httpResponseException;
                    }
                    if (StreamParser.testIsSSBinary(interfaceC2178011A5s.contentType()) && responseInternal != null) {
                        StreamParser.decodeSSBinary(responseInternal, responseInternal.length);
                    }
                    String strContentType = interfaceC2178011A5s.contentType();
                    if (responseInternal == null) {
                        responseInternal = new byte[0];
                    }
                    return new TypedByteArray(strContentType, responseInternal, new String[0]);
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamIn;
                    StreamParser.safeClose(inputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } finally {
            baseHttpRequestInfo.metrics.processResponseBodyEnd();
        }
    }

    public final void LJJIIZ(Request request, int i, BaseHttpRequestInfo baseHttpRequestInfo, InterfaceC2178011A5s interfaceC2178011A5s, IOException iOException, boolean z) throws InterruptedException, IOException {
        C0VUQ c0vuqShouldRetryRequestOnceTime = NetworkParams.shouldRetryRequestOnceTime(request, i, baseHttpRequestInfo, request.getHeaders(), null, z, false);
        if (c0vuqShouldRetryRequestOnceTime != null && c0vuqShouldRetryRequestOnceTime.LIZ && baseHttpRequestInfo.rotationHostRetry) {
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.url(null);
            LJJIII(builderNewBuilder.build(), baseHttpRequestInfo, interfaceC2178011A5s, c0vuqShouldRetryRequestOnceTime.LIZJ);
            return;
        }
        throw iOException;
    }
}
