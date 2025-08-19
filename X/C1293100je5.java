package X;

import android.net.Uri;
import android.os.Build;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.model.TypeEnum;
import com.ss.android.ugc.aweme.net.model.UnexpectedConfig;
import com.ss.android.ugc.aweme.net.monitor.FixSizeLinkedList;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0je5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293100je5 implements InterfaceC1278790jH0, InterfaceC1278810jH2, InterfaceC1293190jeE, InterfaceC1293150jeA, InterfaceC1278800jH1 {
    public static final FixSizeLinkedList<String> LIZJ;
    public static final SimpleDateFormat LIZLLL;
    public final List<UnexpectedConfig> LIZ;
    public final List<UnexpectedConfig> LIZIZ;

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LIZ(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, Integer> LIZIZ(InterceptContext<HttpURLConnection, Integer> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.InterfaceC1293190jeE
    public final InterceptContext<HttpRequest, HttpResponse> LJ(InterceptContext<HttpRequest, HttpResponse> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJFF(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJI(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, Integer> LJIIIIZZ(InterceptContext<HttpURLConnection, Integer> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<URL, URLConnection> LJIIIZ(InterceptContext<URL, URLConnection> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1278810jH2
    public final InterceptContext<Request, Response> LJIIJJI(InterceptContext<Request, Response> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJIILIIL(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1278790jH0
    public final InterceptContext<com.bytedance.retrofit2.client.Request, SsResponse<?>> LJIILJJIL(InterceptContext<com.bytedance.retrofit2.client.Request, SsResponse<?>> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJIILL(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1278800jH1
    public final InterceptContext<WebResourceRequest, WebResourceResponse> onShouldInterceptRequest(InterceptContext<WebResourceRequest, WebResourceResponse> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    static {
        Intrinsics.checkNotNullExpressionValue(C1293100je5.class.getSimpleName(), "getSimpleName(...)");
        LIZJ = new FixSizeLinkedList<>(5);
        LIZLLL = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
    }

    @Override // X.InterfaceC1278800jH1
    public final InterceptContext<String, WebResourceResponse> onShouldInterceptRequestUrl(InterceptContext<String, WebResourceResponse> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
            Uri uri = Uri.parse(URLDecoder.decode(interceptContext.getRequest(), "UTF-8"));
            Intrinsics.checkNotNull(uri);
            LJIIZILJ(uri, interceptContext.getWebView(), "5", null);
            return interceptContext;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.une", "oshointreur", "java/lang/Exception", ProfileManager.VERSION);
            Object obj = NetWorkMonitorManager.LIZ;
            C1293120je7.LIZJ(interceptContext.getRequest(), "UnexpectedNetworkMonitor.onShouldInterceptRequestUrl", e);
            return interceptContext;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    @Override // X.InterfaceC1293190jeE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.net.model.InterceptContext<org.apache.http.HttpRequest, org.apache.http.HttpResponse> LIZJ(com.ss.android.ugc.aweme.net.model.InterceptContext<org.apache.http.HttpRequest, org.apache.http.HttpResponse> r7) throws org.json.JSONException, org.apache.http.ParseException, java.io.IOException {
        /*
            r6 = this;
            java.lang.String r0 = "interceptContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r1 = r7.getRequest()
            java.lang.String r0 = "null cannot be cast to non-null type org.apache.http.client.methods.HttpUriRequest"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            org.apache.http.client.methods.HttpUriRequest r1 = (org.apache.http.client.methods.HttpUriRequest) r1
            java.net.URI r0 = r1.getURI()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.net.Uri r5 = android.net.Uri.parse(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r4 = "1"
            r3 = 0
            r6.LJIIZILJ(r5, r3, r4, r3)
            java.util.List<com.ss.android.ugc.aweme.net.model.UnexpectedConfig> r0 = r6.LIZIZ
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L67
            java.lang.Object r2 = r7.getResponse()
            org.apache.http.HttpResponse r2 = (org.apache.http.HttpResponse) r2
            if (r2 == 0) goto L6a
            org.apache.http.HttpEntity r0 = r2.getEntity()
            if (r0 == 0) goto L68
            org.apache.http.Header r0 = r0.getContentType()
            if (r0 == 0) goto L68
            java.lang.String r0 = r0.getValue()
        L4c:
            boolean r0 = X.C0HOS.LIZ(r0)
            if (r0 == 0) goto L6a
            org.apache.http.entity.BufferedHttpEntity r1 = new org.apache.http.entity.BufferedHttpEntity
            org.apache.http.HttpEntity r0 = r2.getEntity()
            r1.<init>(r0)
            r2.setEntity(r1)
            java.lang.String r0 = "UTF-8"
            java.lang.String r0 = org.apache.http.util.EntityUtils.toString(r1, r0)
        L64:
            r6.LJIILLIIL(r5, r4, r0, r3)
        L67:
            return r7
        L68:
            r0 = r3
            goto L4c
        L6a:
            r0 = r3
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1293100je5.LIZJ(com.ss.android.ugc.aweme.net.model.InterceptContext):com.ss.android.ugc.aweme.net.model.InterceptContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJII(InterceptContext<HttpURLConnection, InputStream> interceptContext) throws JSONException, IOException {
        String contentType;
        Pair pair;
        Object first;
        InputStream inputStream;
        String text;
        Reader inputStreamReader;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        Object request = interceptContext.getRequest();
        Intrinsics.checkNotNull(request);
        Uri uri = Uri.parse(((URLConnection) request).getURL().toString());
        Intrinsics.checkNotNull(uri);
        Throwable th = null;
        LJIIZILJ(uri, null, "3", null);
        URLConnection uRLConnection = (URLConnection) interceptContext.getRequest();
        if (uRLConnection != null) {
            contentType = uRLConnection.getContentType();
        } else {
            contentType = null;
        }
        if ((!this.LIZIZ.isEmpty()) && C0HOS.LIZ(contentType)) {
            InputStream inputStream2 = (InputStream) interceptContext.getResponse();
            if (inputStream2 == null) {
                pair = null;
                first = null;
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                for (int i = inputStream2.read(bArr); i > -1; i = inputStream2.read(bArr)) {
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                byteArrayOutputStream.flush();
                pair = new Pair(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                first = pair.getFirst();
            }
            interceptContext.LIZJ(first);
            if (pair != null) {
                inputStream = (InputStream) pair.getSecond();
            } else {
                inputStream = null;
            }
            if (C0HOS.LIZ(contentType)) {
                if (inputStream != null) {
                    inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                    if (!(inputStreamReader instanceof BufferedReader)) {
                        inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                    }
                    try {
                        text = TextStreamsKt.readText(inputStreamReader);
                    } finally {
                    }
                } else {
                    inputStreamReader = null;
                    text = null;
                }
                CloseableKt.closeFinally(inputStreamReader, null);
            } else {
                text = null;
            }
            LJIILLIIL(uri, "3", text, null);
        }
        return interceptContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    @Override // X.InterfaceC1278810jH2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.net.model.InterceptContext<okhttp3.Request, okhttp3.Response> LJIIL(com.ss.android.ugc.aweme.net.model.InterceptContext<okhttp3.Request, okhttp3.Response> r10) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.String r0 = "interceptContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Object r0 = r10.getResponse()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            okhttp3.Response r0 = (okhttp3.Response) r0
            okhttp3.Request r0 = r0.request()
            okhttp3.HttpUrl r0 = r0.url()
            java.net.URI r0 = r0.uri()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.net.Uri r5 = android.net.Uri.parse(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r4 = "4"
            r3 = 0
            r9.LJIIZILJ(r5, r3, r4, r3)
            java.util.List<com.ss.android.ugc.aweme.net.model.UnexpectedConfig> r0 = r9.LIZIZ
            boolean r0 = r0.isEmpty()
            r7 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto Ld4
            java.lang.Object r8 = r10.getResponse()
            okhttp3.Response r8 = (okhttp3.Response) r8
            if (r8 == 0) goto Lb9
            okhttp3.ResponseBody r0 = r8.body()
            if (r0 == 0) goto L9e
            okhttp3.MediaType r0 = r0.contentType()
            if (r0 == 0) goto L9e
            java.lang.String r0 = r0.toString()
        L53:
            boolean r1 = X.C0HOS.LIZ(r0)
            okhttp3.ResponseBody r0 = r8.body()
            if (r0 == 0) goto L9c
            okio.BufferedSource r0 = r0.source()
            if (r0 == 0) goto L9c
            okio.Buffer r6 = r0.buffer()
        L67:
            if (r1 == 0) goto Lb9
            if (r6 == 0) goto Lb9
            okhttp3.ResponseBody r0 = r8.body()
            if (r0 == 0) goto L7f
            okio.BufferedSource r2 = r0.source()
            if (r2 == 0) goto L7f
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2.request(r0)
        L7f:
            java.lang.String r0 = "Content-Encoding"
            java.lang.String r2 = ""
            java.lang.String r0 = r8.header(r0, r2)
            java.lang.String r1 = "gzip"
            boolean r0 = kotlin.text.StringsKt.equals(r1, r0, r7)
            if (r0 != 0) goto La0
            java.lang.String r0 = "content-encoding"
            java.lang.String r0 = r8.header(r0, r2)
            boolean r0 = kotlin.text.StringsKt.equals(r1, r0, r7)
            if (r0 == 0) goto Lbe
            goto La0
        L9c:
            r6 = r3
            goto L67
        L9e:
            r0 = r3
            goto L53
        La0:
            okio.GzipSource r1 = new okio.GzipSource     // Catch: java.lang.Throwable -> Lb7
            okio.Buffer r0 = r6.clone()     // Catch: java.lang.Throwable -> Lb7
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lb7
            okio.Buffer r6 = new okio.Buffer     // Catch: java.lang.Throwable -> Lb2
            r6.<init>()     // Catch: java.lang.Throwable -> Lb2
            r6.writeAll(r1)     // Catch: java.lang.Throwable -> Lb2
            goto Lbb
        Lb2:
            r0 = move-exception
            r1.close()
            throw r0
        Lb7:
            r0 = move-exception
            throw r0
        Lb9:
            r0 = r3
            goto Ld1
        Lbb:
            r1.close()
        Lbe:
            okio.Buffer r2 = r6.clone()
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r0)
            java.lang.String r0 = "forName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = r2.readString(r1)
        Ld1:
            r9.LJIILLIIL(r5, r4, r0, r3)
        Ld4:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1293100je5.LJIIL(com.ss.android.ugc.aweme.net.model.InterceptContext):com.ss.android.ugc.aweme.net.model.InterceptContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0105  */
    @Override // X.InterfaceC1278790jH0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.net.model.InterceptContext<com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.SsResponse<?>> LJIIJ(final com.ss.android.ugc.aweme.net.model.InterceptContext<com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.SsResponse<?>> r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1293100je5.LJIIJ(com.ss.android.ugc.aweme.net.model.InterceptContext):com.ss.android.ugc.aweme.net.model.InterceptContext");
    }

    public C1293100je5(List<UnexpectedConfig> urlConfigs, List<UnexpectedConfig> responseConfigs) {
        Intrinsics.checkNotNullParameter(urlConfigs, "urlConfigs");
        Intrinsics.checkNotNullParameter(responseConfigs, "responseConfigs");
        this.LIZ = urlConfigs;
        this.LIZIZ = responseConfigs;
        ArrayList arrayList = new ArrayList();
        for (Object obj : urlConfigs) {
            C1293180jeD c1293180jeD = TypeEnum.Companion;
            int type = ((UnexpectedConfig) obj).getType();
            c1293180jeD.getClass();
            if (C1293180jeD.LIZ(type)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            UnexpectedConfig unexpectedConfig = (UnexpectedConfig) it.next();
            unexpectedConfig.setRegex(new Regex(unexpectedConfig.getPattern()));
        }
        List<UnexpectedConfig> list = this.LIZIZ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            C1293180jeD c1293180jeD2 = TypeEnum.Companion;
            int type2 = ((UnexpectedConfig) obj2).getType();
            c1293180jeD2.getClass();
            if (C1293180jeD.LIZ(type2)) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            UnexpectedConfig unexpectedConfig2 = (UnexpectedConfig) it2.next();
            unexpectedConfig2.setRegex(new Regex(unexpectedConfig2.getPattern()));
        }
    }

    public final void LJIILLIIL(Uri uri, String str, String str2, String str3) throws JSONException {
        boolean zStartsWith$default;
        Regex regex;
        List<String> targets;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            String path = uri.getPath();
            if (path != null && StringsKt__StringsJVMKt.startsWith$default(path, "/tfe/api/request_combine/v", false, 2, null)) {
                return;
            }
            String path2 = uri.getPath();
            if (path2 != null && StringsKt__StringsJVMKt.startsWith$default(path2, "/aweme/v", false, 2, null)) {
                String path3 = uri.getPath();
                if (path3 != null && StringsKt__StringsJVMKt.endsWith$default(path3, "/settings/", false, 2, null)) {
                    return;
                }
                String path4 = uri.getPath();
                if (path4 != null && StringsKt__StringsJVMKt.endsWith$default(path4, "/abtest/param/", false, 2, null)) {
                    return;
                }
            }
            List<UnexpectedConfig> list = this.LIZIZ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                UnexpectedConfig unexpectedConfig = (UnexpectedConfig) obj;
                if (unexpectedConfig.getTargets() == null || ((targets = unexpectedConfig.getTargets()) != null && targets.contains(str))) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                UnexpectedConfig unexpectedConfig2 = (UnexpectedConfig) it.next();
                int type = unexpectedConfig2.getType();
                if (type == TypeEnum.START_WITH.getType()) {
                    zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(str2, unexpectedConfig2.getPattern(), false, 2, null);
                } else if (type == TypeEnum.CONTAINS.getType()) {
                    zStartsWith$default = StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) unexpectedConfig2.getPattern(), false, 2, (Object) null);
                } else if (type == TypeEnum.REGEX_MATCHES.getType()) {
                    Regex regex2 = unexpectedConfig2.getRegex();
                    if (regex2 != null) {
                        zStartsWith$default = regex2.matches(str2);
                    }
                } else if (type == TypeEnum.REGEX_CONTAINS_MATCH_IN.getType() && (regex = unexpectedConfig2.getRegex()) != null) {
                    zStartsWith$default = regex.containsMatchIn(str2);
                }
                if (zStartsWith$default) {
                    LJIJI(this, uri, unexpectedConfig2, str, str3, null, str2, 16);
                }
            }
        }
    }

    public final void LJIIZILJ(Uri uri, WebView webView, String str, String str2) throws JSONException {
        boolean zStartsWith$default;
        List<String> targets;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        List<UnexpectedConfig> list = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            UnexpectedConfig unexpectedConfig = (UnexpectedConfig) obj;
            if (unexpectedConfig.getTargets() == null || ((targets = unexpectedConfig.getTargets()) != null && targets.contains(str))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            UnexpectedConfig unexpectedConfig2 = (UnexpectedConfig) it.next();
            int type = unexpectedConfig2.getType();
            if (type == TypeEnum.START_WITH.getType()) {
                zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(string, unexpectedConfig2.getPattern(), false, 2, null);
            } else if (type == TypeEnum.CONTAINS.getType()) {
                zStartsWith$default = StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) unexpectedConfig2.getPattern(), false, 2, (Object) null);
            } else if (type == TypeEnum.REGEX_MATCHES.getType()) {
                Regex regex = unexpectedConfig2.getRegex();
                if (regex != null) {
                    zStartsWith$default = regex.matches(string);
                }
            } else if (type == TypeEnum.REGEX_CONTAINS_MATCH_IN.getType()) {
                Regex regex2 = unexpectedConfig2.getRegex();
                if (regex2 != null) {
                    zStartsWith$default = regex2.containsMatchIn(string);
                }
            } else if (type == TypeEnum.EQUAL.getType()) {
                zStartsWith$default = Intrinsics.areEqual(unexpectedConfig2.getPattern(), string);
            }
            if (zStartsWith$default) {
                LJIJI(this, uri, unexpectedConfig2, str, str2, webView, null, 32);
            }
        }
    }

    public static void LJIJI(C1293100je5 c1293100je5, Uri uri, UnexpectedConfig unexpectedConfig, String str, String str2, final WebView webView, String str3, int i) throws JSONException {
        String str4 = null;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            webView = null;
        }
        if ((i & 32) == 0) {
            str4 = str3;
        }
        c1293100je5.getClass();
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("host", uri.getHost());
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
        jSONObject.put("url", uri.toString());
        jSONObject.put("configId", unexpectedConfig.getId());
        jSONObject.put("config", unexpectedConfig.toString());
        jSONObject.put("net_type", str);
        jSONObject.put("page", C440620H9l.LIZ());
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            jSONObject.put("logid", str2);
        }
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            jSONObject.put("response", str4);
        }
        if (webView == null) {
            if (Intrinsics.areEqual(str, "2")) {
                jSONObject.put(MiPushMessage.KEY_CONTENT, CollectionsKt___CollectionsKt.joinToString$default(LIZJ, "\n", null, null, 0, null, null, 62, null));
            }
            MonitorUtils.monitorCommonLog("unexpected_network_log", jSONObject);
        } else if (Build.VERSION.SDK_INT == 23 && !webView.isAttachedToWindow()) {
            MonitorUtils.monitorCommonLog("unexpected_network_log", jSONObject);
        } else {
            TimonTransmit.android_view_View_post(webView, new Runnable() { // from class: X.0jeF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    int size;
                    String strJoinToString$default;
                    ArrayList arrayList = new ArrayList();
                    WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
                    Intrinsics.checkNotNullExpressionValue(webBackForwardListCopyBackForwardList, "copyBackForwardList(...)");
                    if (webBackForwardListCopyBackForwardList.getSize() > 10) {
                        size = webBackForwardListCopyBackForwardList.getSize() - 10;
                    } else {
                        size = 0;
                    }
                    int size2 = webBackForwardListCopyBackForwardList.getSize();
                    while (size < size2) {
                        String url = webBackForwardListCopyBackForwardList.getItemAtIndex(size).getUrl();
                        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                        arrayList.add(url);
                        size++;
                    }
                    if (!arrayList.isEmpty() && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null)) != null && !StringsKt__StringsKt.isBlank(strJoinToString$default)) {
                        jSONObject.put(MiPushMessage.KEY_CONTENT, strJoinToString$default);
                    }
                    MonitorUtils.monitorCommonLog("unexpected_network_log", jSONObject);
                }
            });
        }
    }
}
