package X;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278780jGz implements InterfaceC1278790jH0, InterfaceC1278810jH2, InterfaceC1293150jeA, InterfaceC1278800jH1 {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, Integer> LIZIZ(InterceptContext<HttpURLConnection, Integer> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJFF(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJII(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, Integer> LJIIIIZZ(InterceptContext<HttpURLConnection, Integer> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1278790jH0
    public final InterceptContext<Request, SsResponse<?>> LJIIJ(InterceptContext<Request, SsResponse<?>> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1278810jH2
    public final InterceptContext<okhttp3.Request, Response> LJIIL(InterceptContext<okhttp3.Request, Response> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJIILIIL(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJIILL(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        return interceptContext;
    }

    static {
        Intrinsics.checkNotNullExpressionValue(C1278780jGz.class.getSimpleName(), "getSimpleName(...)");
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "HeaderParamMonitor_<clinit>_handler");
    }

    @Override // X.InterfaceC1278800jH1
    public final InterceptContext<String, WebResourceResponse> onShouldInterceptRequestUrl(InterceptContext<String, WebResourceResponse> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        String request = interceptContext.getRequest();
        if (request != null && StringsKt__StringsJVMKt.startsWith$default(request, "http://", false, 2, null)) {
            C804690Vai c804690Vai = new C804690Vai("5", request);
            LJ(c804690Vai);
            C804680Vah.LIZJ(c804690Vai);
        }
        return interceptContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(C804690Vai c804690Vai) {
        Set<String> setLIZIZ;
        Uri uri;
        Set<String> queryParameterNames;
        C804660Vaf c804660VafLIZ = C804680Vah.LIZ();
        if (c804660VafLIZ != null) {
            setLIZIZ = c804660VafLIZ.LIZIZ();
        } else {
            setLIZIZ = null;
        }
        if (!TextUtils.isEmpty(c804690Vai.LIZJ) && (queryParameterNames = (uri = Uri.parse(c804690Vai.LIZJ)).getQueryParameterNames()) != null && !queryParameterNames.isEmpty()) {
            c804690Vai.LJIIIIZZ.addAll(queryParameterNames);
            if (setLIZIZ != null && !setLIZIZ.isEmpty() && !C804680Vah.LIZIZ(c804660VafLIZ, c804690Vai.LIZJ)) {
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                ArrayList arrayList = new ArrayList();
                for (Object obj : queryParameterNames) {
                    String str = (String) obj;
                    Intrinsics.checkNotNull(str);
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    Intrinsics.checkNotNullExpressionValue(str.toLowerCase(ROOT), "toLowerCase(...)");
                    if (!setLIZIZ.contains(r0)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : queryParameterNames) {
                    String str3 = (String) obj2;
                    Intrinsics.checkNotNull(str3);
                    Locale ROOT2 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                    String lowerCase = str3.toLowerCase(ROOT2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (setLIZIZ.contains(lowerCase)) {
                        arrayList2.add(obj2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Set<String> set = c804690Vai.LJIIIZ;
                        Intrinsics.checkNotNull(next);
                        set.add(next);
                    }
                    c804690Vai.LIZ = true;
                }
                c804690Vai.LIZLLL = builderClearQuery.build().toString();
            }
        }
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LIZ(InterceptContext<HttpURLConnection, InputStream> interceptContext) throws JSONException {
        URL url;
        String string;
        String strOptString;
        Set<String> setLIZIZ;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        HttpURLConnection request = interceptContext.getRequest();
        if (request != null && (url = request.getURL()) != null && (string = url.toString()) != null && StringsKt__StringsJVMKt.startsWith$default(string, "http://", false, 2, null)) {
            JSONObject jSONObject = interceptContext.LIZ;
            String str = "";
            if (jSONObject == null) {
                strOptString = "";
            } else {
                String strOptString2 = jSONObject.optString("key", "");
                strOptString = jSONObject.optString("value", "");
                str = strOptString2;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strOptString)) {
                C804690Vai c804690Vai = new C804690Vai("3", string);
                Set<String> set = c804690Vai.LJ;
                Intrinsics.checkNotNull(str);
                set.add(str);
                C804660Vaf c804660VafLIZ = C804680Vah.LIZ();
                if (!C804680Vah.LIZIZ(c804660VafLIZ, c804690Vai.LIZJ) && c804660VafLIZ != null && (setLIZIZ = c804660VafLIZ.LIZIZ()) != null) {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (setLIZIZ.contains(lowerCase)) {
                        interceptContext.LIZ(InterceptActionEnum.DROP);
                        c804690Vai.LJFF.add(str);
                        c804690Vai.LIZ = true;
                    }
                }
                if (!c804690Vai.LIZ && (Intrinsics.areEqual(str, "Cookie") || Intrinsics.areEqual(str, "X-SS-Cookie"))) {
                    String strLIZJ = LIZJ(strOptString, c804690Vai);
                    if (jSONObject != null) {
                        jSONObject.put(str, strLIZJ);
                    }
                }
                C804680Vah.LIZJ(c804690Vai);
            }
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJI(InterceptContext<HttpURLConnection, InputStream> interceptContext) throws JSONException {
        URL url;
        String string;
        String strOptString;
        Set<String> setLIZIZ;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        HttpURLConnection request = interceptContext.getRequest();
        if (request != null && (url = request.getURL()) != null && (string = url.toString()) != null && StringsKt__StringsJVMKt.startsWith$default(string, "http://", false, 2, null)) {
            JSONObject jSONObject = interceptContext.LIZ;
            String str = "";
            if (jSONObject == null) {
                strOptString = "";
            } else {
                String strOptString2 = jSONObject.optString("key", "");
                strOptString = jSONObject.optString("value", "");
                str = strOptString2;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strOptString)) {
                C804690Vai c804690Vai = new C804690Vai("3", string);
                Set<String> set = c804690Vai.LJ;
                Intrinsics.checkNotNull(str);
                set.add(str);
                C804660Vaf c804660VafLIZ = C804680Vah.LIZ();
                if (!C804680Vah.LIZIZ(c804660VafLIZ, c804690Vai.LIZJ) && c804660VafLIZ != null && (setLIZIZ = c804660VafLIZ.LIZIZ()) != null) {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (setLIZIZ.contains(lowerCase)) {
                        interceptContext.LIZ(InterceptActionEnum.DROP);
                        c804690Vai.LJFF.add(str);
                        c804690Vai.LIZ = true;
                    }
                }
                if (!c804690Vai.LIZ && (Intrinsics.areEqual(str, "Cookie") || Intrinsics.areEqual(str, "X-SS-Cookie"))) {
                    String strLIZJ = LIZJ(strOptString, c804690Vai);
                    if (jSONObject != null) {
                        jSONObject.put(str, strLIZJ);
                    }
                }
                C804680Vah.LIZJ(c804690Vai);
            }
        }
        return interceptContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
    @Override // X.InterfaceC1293150jeA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.net.model.InterceptContext<java.net.URL, java.net.URLConnection> LJIIIZ(com.ss.android.ugc.aweme.net.model.InterceptContext<java.net.URL, java.net.URLConnection> r13) throws java.io.IOException {
        /*
            r12 = this;
            java.lang.String r0 = "interceptContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.Object r0 = r13.getRequest()
            java.net.URL r0 = (java.net.URL) r0
            r2 = 0
            if (r0 == 0) goto L81
            java.lang.String r4 = r0.toString()
            r3 = 0
            if (r4 == 0) goto L81
            java.lang.String r1 = "http://"
            r0 = 2
            boolean r1 = kotlin.text.StringsKt.startsWith$default(r4, r1, r3, r0, r2)
            r0 = 1
            if (r1 != r0) goto L81
            java.lang.Object r0 = r13.getRequest()
            if (r0 == 0) goto L81
            X.0Vai r2 = new X.0Vai
            java.lang.String r0 = "3"
            r2.<init>(r0, r4)
            LJ(r2)
            boolean r0 = r2.LIZ
            if (r0 == 0) goto L7e
            java.net.URL r8 = new java.net.URL
            java.lang.String r0 = r2.LIZLLL
            r8.<init>(r0)
            r1 = 8400103(0x802ce7, float:1.1771051E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8)
            if (r0 != 0) goto L82
            java.lang.Object[] r9 = new java.lang.Object[r3]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8, r9)
            if (r0 != 0) goto L82
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/net/URLConnection;"
            r11.<init>(r3, r0)
            r0 = -1944722156(0xffffffff8c15e514, float:-1.1547478E-31)
            r11.setHashTokenValue(r0)
            r11.psm = r3
            r5 = 8400103(0x802ce7, float:1.1771051E-38)
            java.lang.String r6 = "java/net/URL"
            java.lang.String r7 = "openConnection"
            java.lang.String r10 = "java.net.URLConnection"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L82
            java.lang.Object r0 = r1.getReturnValue()
        L76:
            r13.LIZJ(r0)
            com.ss.android.ugc.aweme.net.model.InterceptActionEnum r0 = com.ss.android.ugc.aweme.net.model.InterceptActionEnum.INTERCEPT
            r13.LIZ(r0)
        L7e:
            X.C804680Vah.LIZJ(r2)
        L81:
            return r13
        L82:
            java.net.URLConnection r0 = r8.openConnection()
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1278780jGz.LJIIIZ(com.ss.android.ugc.aweme.net.model.InterceptContext):com.ss.android.ugc.aweme.net.model.InterceptContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1278800jH1
    public final InterceptContext<WebResourceRequest, WebResourceResponse> onShouldInterceptRequest(InterceptContext<WebResourceRequest, WebResourceResponse> interceptContext) {
        Uri url;
        String string;
        Set<String> setLIZIZ;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        WebResourceRequest request = interceptContext.getRequest();
        if (request != null && (url = request.getUrl()) != null && (string = url.toString()) != null && StringsKt__StringsJVMKt.startsWith$default(string, "http://", false, 2, null)) {
            Map<String, String> requestHeaders = request.getRequestHeaders();
            C804690Vai c804690Vai = new C804690Vai("5", string);
            LJ(c804690Vai);
            if (requestHeaders != null) {
                c804690Vai.LJ.addAll(requestHeaders.keySet());
                C804660Vaf c804660VafLIZ = C804680Vah.LIZ();
                if (c804660VafLIZ != null && (setLIZIZ = c804660VafLIZ.LIZIZ()) != null && !setLIZIZ.isEmpty() && !C804680Vah.LIZIZ(c804660VafLIZ, c804690Vai.LIZJ)) {
                    Set<String> setKeySet = requestHeaders.keySet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : setKeySet) {
                        String str = (String) obj;
                        Intrinsics.checkNotNull(str);
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = str.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (setLIZIZ.contains(lowerCase)) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Set<String> set = c804690Vai.LJ;
                        Intrinsics.checkNotNull(next);
                        set.add(next);
                        c804690Vai.LIZ = true;
                    }
                }
                String str2 = requestHeaders.get("Cookie");
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    LIZJ(str2, c804690Vai);
                }
                String str3 = requestHeaders.get("X-SS-Cookie");
                if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                    LIZJ(str3, c804690Vai);
                }
            }
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1278810jH2
    public final InterceptContext<okhttp3.Request, Response> LJIIJJI(InterceptContext<okhttp3.Request, Response> interceptContext) {
        HttpUrl httpUrlUrl;
        String string;
        Set<String> setLIZIZ;
        Set<String> setNames;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        okhttp3.Request request = interceptContext.getRequest();
        Headers.Builder builderNewBuilder = null;
        if (request != null && (httpUrlUrl = request.url()) != null && (string = httpUrlUrl.toString()) != null && StringsKt__StringsJVMKt.startsWith$default(string, "http://", false, 2, null)) {
            C804660Vaf c804660VafLIZ = C804680Vah.LIZ();
            if (c804660VafLIZ != null) {
                setLIZIZ = c804660VafLIZ.LIZIZ();
            } else {
                setLIZIZ = null;
            }
            C804690Vai c804690Vai = new C804690Vai("4", string);
            LJ(c804690Vai);
            Headers headers = request.headers();
            if (headers != null) {
                Set<String> set = c804690Vai.LJ;
                Set<String> setNames2 = headers.names();
                Intrinsics.checkNotNullExpressionValue(setNames2, "names(...)");
                set.addAll(setNames2);
                builderNewBuilder = headers.newBuilder();
                if (!C804680Vah.LIZIZ(c804660VafLIZ, c804690Vai.LIZJ) && setLIZIZ != null && !setLIZIZ.isEmpty() && (setNames = headers.names()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : setNames) {
                        String str = (String) obj;
                        Intrinsics.checkNotNull(str);
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = str.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (setLIZIZ.contains(lowerCase)) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            Set<String> set2 = c804690Vai.LJFF;
                            Intrinsics.checkNotNull(str2);
                            set2.add(str2);
                            if (builderNewBuilder != null) {
                                builderNewBuilder.removeAll(str2);
                            }
                        }
                        c804690Vai.LIZ = true;
                    }
                }
                String str3 = builderNewBuilder.get("Cookie");
                if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                    builderNewBuilder.set("Cookie", LIZJ(str3, c804690Vai));
                }
                String str4 = builderNewBuilder.get("X-SS-Cookie");
                if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                    builderNewBuilder.set("X-SS-Cookie", LIZJ(str4, c804690Vai));
                }
            }
            if (c804690Vai.LIZ) {
                Request.Builder builderNewBuilder2 = request.newBuilder();
                String str5 = c804690Vai.LIZLLL;
                if (str5 != null) {
                    string = str5;
                }
                builderNewBuilder2.url(string);
                if (builderNewBuilder != null) {
                    builderNewBuilder2.headers(builderNewBuilder.build());
                }
                interceptContext.LIZIZ(builderNewBuilder2.build());
            }
            C804680Vah.LIZJ(c804690Vai);
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1278790jH0
    public final InterceptContext<com.bytedance.retrofit2.client.Request, SsResponse<?>> LJIILJJIL(InterceptContext<com.bytedance.retrofit2.client.Request, SsResponse<?>> interceptContext) {
        String url;
        Set<String> setLIZIZ;
        String value;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        com.bytedance.retrofit2.client.Request request = interceptContext.getRequest();
        String value2 = null;
        if (request != null && (url = request.getUrl()) != null && StringsKt__StringsJVMKt.startsWith$default(url, "http://", false, 2, null)) {
            C804660Vaf c804660VafLIZ = C804680Vah.LIZ();
            if (c804660VafLIZ != null) {
                setLIZIZ = c804660VafLIZ.LIZIZ();
            } else {
                setLIZIZ = null;
            }
            C804690Vai c804690Vai = new C804690Vai("2", url);
            LJ(c804690Vai);
            List<Header> headers = request.getHeaders();
            if (headers != null && !headers.isEmpty()) {
                Set<String> set = c804690Vai.LJ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers, 10));
                Iterator<T> it = headers.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Header) it.next()).getName());
                }
                set.addAll(arrayList);
                headers = headers;
                if (!C804680Vah.LIZIZ(c804660VafLIZ, c804690Vai.LIZJ)) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : headers) {
                        Header header = (Header) obj;
                        if (setLIZIZ != null) {
                            String name = header.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            Locale ROOT = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                            String lowerCase = name.toLowerCase(ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (setLIZIZ.contains(lowerCase)) {
                            }
                        }
                        arrayList2.add(obj);
                    }
                    Set<Header> setSubtract = CollectionsKt___CollectionsKt.subtract(headers, arrayList2);
                    headers = arrayList2;
                    if (setSubtract != null) {
                        headers = arrayList2;
                        if (!setSubtract.isEmpty()) {
                            for (Header header2 : setSubtract) {
                                Set<String> set2 = c804690Vai.LJFF;
                                String name2 = header2.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                set2.add(name2);
                            }
                            c804690Vai.LIZ = true;
                            headers = arrayList2;
                        }
                    }
                }
                Iterator<Header> it2 = headers.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(it2.next().getName(), "Cookie")) {
                        if (i >= 0) {
                            Header header3 = headers.get(i);
                            if (header3 != null) {
                                value = header3.getValue();
                            } else {
                                value = null;
                            }
                            headers.set(i, new Header(headers.get(i).getName(), LIZJ(value, c804690Vai)));
                        }
                    } else {
                        i++;
                    }
                }
                Iterator<Header> it3 = headers.iterator();
                int i2 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(it3.next().getName(), "X-SS-Cookie")) {
                        if (i2 >= 0) {
                            Header header4 = headers.get(i2);
                            if (header4 != null) {
                                value2 = header4.getValue();
                            }
                            headers.set(i2, new Header(headers.get(i2).getName(), LIZJ(value2, c804690Vai)));
                        }
                    } else {
                        i2++;
                    }
                }
            }
            if (c804690Vai.LIZ) {
                Request.Builder builderNewBuilder = request.newBuilder();
                String str = c804690Vai.LIZLLL;
                if (str == null) {
                    str = c804690Vai.LIZJ;
                }
                builderNewBuilder.url(str);
                if (headers != null && !headers.isEmpty()) {
                    builderNewBuilder.headers(headers);
                }
                interceptContext.LIZIZ(builderNewBuilder.build());
            }
            C804680Vah.LIZJ(c804690Vai);
        }
        return interceptContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r14, X.C804690Vai r15) {
        /*
            X.0Vaf r8 = X.C804680Vah.LIZ()
            if (r8 == 0) goto Lc0
            java.util.Set r9 = r8.LIZIZ()
        La:
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 != 0) goto Lcf
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14)
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r6 = ";"
            r0.<init>(r6)
            r11 = 0
            java.util.List r1 = r0.split(r14, r11)
            java.lang.String[] r0 = new java.lang.String[r11]
            java.lang.Object[] r5 = r1.toArray(r0)
            java.lang.String[] r5 = (java.lang.String[]) r5
            int r4 = r5.length
            r3 = 0
        L2e:
            if (r3 >= r4) goto Lc3
            r10 = r5[r3]
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = "="
            r1.<init>(r0)
            java.util.List r1 = r1.split(r10, r11)
            java.lang.String[] r0 = new java.lang.String[r11]
            java.lang.Object[] r2 = r1.toArray(r0)
            java.lang.String[] r2 = (java.lang.String[]) r2
            int r1 = r2.length
            r0 = 1
            if (r1 <= r0) goto Lb5
            r2 = r2[r11]
            int r11 = r2.length()
            int r11 = r11 - r0
            r1 = 0
            r13 = 0
        L52:
            if (r1 > r11) goto L76
            if (r13 != 0) goto L74
            r0 = r1
        L57:
            char r12 = r2.charAt(r0)
            r0 = 32
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r12, r0)
            if (r0 > 0) goto L72
            r0 = 1
        L64:
            if (r13 != 0) goto L6d
            if (r0 != 0) goto L6a
            r13 = 1
            goto L52
        L6a:
            int r1 = r1 + 1
            goto L52
        L6d:
            if (r0 == 0) goto L76
            int r11 = r11 + (-1)
            goto L52
        L72:
            r0 = 0
            goto L64
        L74:
            r0 = r11
            goto L57
        L76:
            int r0 = r11 + 1
            java.lang.CharSequence r0 = r2.subSequence(r1, r0)
            java.lang.String r2 = r0.toString()
            java.util.Set<java.lang.String> r0 = r15.LJI
            r0.add(r2)
            if (r9 == 0) goto Lae
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r9.contains(r1)
            r1 = 1
            if (r0 != r1) goto Lae
            java.lang.String r0 = r15.LIZJ
            boolean r0 = X.C804680Vah.LIZIZ(r8, r0)
            if (r0 != 0) goto Lae
            java.util.Set<java.lang.String> r0 = r15.LJII
            r0.add(r2)
            r15.LIZ = r1
            goto Lbb
        Lae:
            r7.append(r10)
            r7.append(r6)
            goto Lbb
        Lb5:
            r7.append(r10)
            r7.append(r6)
        Lbb:
            int r3 = r3 + 1
            r11 = 0
            goto L2e
        Lc0:
            r9 = 0
            goto La
        Lc3:
            java.lang.String r0 = r15.LIZJ
            boolean r0 = X.C804680Vah.LIZIZ(r8, r0)
            if (r0 != 0) goto Lcf
            java.lang.String r14 = r7.toString()
        Lcf:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1278780jGz.LIZJ(java.lang.String, X.0Vai):java.lang.String");
    }
}
