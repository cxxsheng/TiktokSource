package X;

import Y.AContinuationS662S0100000_10;
import android.net.Uri;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.INetworkExecutor;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.net.CommonApi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465640I7r implements INetworkExecutor {
    public static final C465640I7r LIZ = new C465640I7r();

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r5) {
        /*
            X.0nU4 r4 = new X.0nU4
            r4.<init>(r5)
            java.util.List<X.1HuM> r1 = r4.LIZ
            java.lang.String r3 = "request_tag_from"
            if (r1 == 0) goto L39
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.isEmpty()
            r2 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L39
            java.util.Iterator r1 = r1.iterator()
        L1b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r0 = r1.next()
            X.1HuM r0 = (X.C2376871HuM) r0
            java.lang.String r0 = r0.a
            boolean r0 = kotlin.text.StringsKt.equals(r3, r0, r2)
            if (r0 == 0) goto L1b
        L2f:
            java.lang.String r1 = r4.LJ()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L39:
            java.lang.String r0 = "h5"
            r4.LIZLLL(r3, r0)
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C465640I7r.LIZ(java.lang.String):java.lang.String");
    }

    public static CommonApi LIZIZ(boolean z) {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).needCommonParams(z).build().create(CommonApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CommonApi) objCreate;
    }

    public static void LIZJ(int i, String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("code", 0);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errCode", i);
                jSONObject2.put("prompts", str2);
                if (str != null) {
                    jSONObject2.put("message", str);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pre3.pre45", "seres1incompar2", "org/json/JSONException", ProfileManager.VERSION);
            }
            jSONObject.put("response", jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cro1.pre3.pre45", "res1ertfroendwra1", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.bullet.prefetchv2.INetworkExecutor
    public final void get(final String url, final Map<String, String> headers, final boolean z, Map<String, String> map, INetworkExecutor.Callback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Task.callInBackground(new Callable() { // from class: X.0I7p
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                String strLIZ = C465640I7r.LIZ(url);
                C1552090qNo c1552090qNo = new C1552090qNo(FetchV3Method.METHOD_GET, C465640I7r.LIZ(url), null);
                try {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = headers.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
                    }
                    SsResponse<String> ssResponseExecute = C465640I7r.LIZIZ(z).doGet(strLIZ, (Map<String, String>) null, arrayList).execute();
                    List<Header> listHeaders = ssResponseExecute.headers();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (listHeaders != null && !listHeaders.isEmpty()) {
                        for (Header header : listHeaders) {
                            linkedHashMap.put(header.getName(), header.getValue());
                        }
                    }
                    String strBody = ssResponseExecute.body();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    jSONObject.put("headers", new JSONObject(linkedHashMap));
                    jSONObject.put("_raw", ssResponseExecute);
                    jSONObject.put("response", new JSONObject(strBody));
                    return new C465310I6k(c1552090qNo, new C1552080qNn(null, jSONObject));
                } catch (HttpResponseException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pre3.PrefetchNetworkExecutor$get$1", "cal", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
                    JSONObject jSONObject2 = new JSONObject();
                    C465640I7r.LIZJ(e.getStatusCode(), e.getMessage(), "", jSONObject2);
                    return new C465310I6k(c1552090qNo, new C1552080qNn(e, jSONObject2));
                } catch (ApiServerException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cro1.pre3.PrefetchNetworkExecutor$get$1", "cal", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("_raw", e2.getResponse());
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cro1.pre3.PrefetchNetworkExecutor$get$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    int errorCode = e2.getErrorCode();
                    String errorMsg = e2.getErrorMsg();
                    String prompt = e2.getPrompt();
                    Intrinsics.checkNotNullExpressionValue(prompt, "getPrompt(...)");
                    C465640I7r.LIZJ(errorCode, errorMsg, prompt, jSONObject3);
                    return new C465310I6k(c1552090qNo, new C1552080qNn(e2, jSONObject3));
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.cro1.pre3.PrefetchNetworkExecutor$get$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    JSONObject jSONObject4 = new JSONObject();
                    C465640I7r.LIZJ(-408, e4.getMessage(), "", jSONObject4);
                    return new C465310I6k(c1552090qNo, new C1552080qNn(e4, jSONObject4));
                }
            }
        }).continueWith(new AContinuationS662S0100000_10(callback, 9), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.ies.bullet.prefetchv2.INetworkExecutor
    public final void post(final String url, final Map<String, String> headers, final String mimeType, final JSONObject postData, final boolean z, Map<String, String> map, INetworkExecutor.Callback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(postData, "postData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Task.callInBackground(new Callable() { // from class: X.0I7W
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                SsResponse<String> ssResponseLIZ;
                LinkedHashMap linkedHashMap;
                String str;
                String path;
                String strLIZ = C465640I7r.LIZ(url);
                String strLIZ2 = C465640I7r.LIZ(url);
                JSONObject jSONObject = postData;
                C1552090qNo c1552090qNo = new C1552090qNo("post", strLIZ2, jSONObject);
                String str2 = "";
                try {
                    try {
                        String str3 = mimeType;
                        try {
                            try {
                                if (str3 != null) {
                                    try {
                                        Map<String, String> map2 = headers;
                                        ArrayList arrayList = new ArrayList(map2.size());
                                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                                            arrayList.add(new Header(entry.getKey(), entry.getValue()));
                                        }
                                        ssResponseLIZ = C465690I7w.LIZ(strLIZ, str3, jSONObject, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
                                        Intrinsics.checkNotNull(ssResponseLIZ);
                                    } catch (HttpResponseException e) {
                                        e = e;
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pre3.PrefetchNetworkExecutor$post$1", "cal", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
                                        JSONObject jSONObject2 = new JSONObject();
                                        try {
                                            jSONObject2.put("code", 0);
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put("errCode", e.getStatusCode());
                                            jSONObject3.put("message", e.getMessage());
                                            jSONObject2.put("error", jSONObject3);
                                        } catch (JSONException e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cro1.pre3.PrefetchNetworkExecutor$post$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                        }
                                        return new C465310I6k(c1552090qNo, new C1552080qNn(e, jSONObject2));
                                    }
                                } else {
                                    HashMap map3 = new HashMap();
                                    JSONObject jSONObject4 = postData;
                                    if (jSONObject4 != null) {
                                        Iterator<String> itKeys = jSONObject4.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            map3.put(next, postData.optString(next, ""));
                                        }
                                    }
                                    Uri uri = Uri.parse(strLIZ);
                                    String host = uri.getHost();
                                    if (host != null && (path = uri.getPath()) != null) {
                                        map3 = map3;
                                        NetworkCommonParams.loadTo$default(map3, path, host, true, null, null, 48, null);
                                    }
                                    ssResponseLIZ = C465640I7r.LIZIZ(z).doPost(url, map3).execute();
                                }
                                List<Header> listHeaders = ssResponseLIZ.headers();
                                linkedHashMap = new LinkedHashMap();
                                if (listHeaders != null && !listHeaders.isEmpty()) {
                                    for (Header header : listHeaders) {
                                        linkedHashMap.put(header.getName(), header.getValue());
                                    }
                                }
                                String strBody = ssResponseLIZ.body();
                                Intrinsics.checkNotNull(strBody);
                                str = strBody;
                            } catch (Exception e3) {
                                e = e3;
                            }
                            try {
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("code", 1);
                                jSONObject5.put("headers", new JSONObject(linkedHashMap));
                                jSONObject5.put("response", new JSONObject(str));
                                jSONObject5.put("_raw", ssResponseLIZ);
                                return new C465310I6k(c1552090qNo, new C1552080qNn(null, jSONObject5));
                            } catch (Exception e4) {
                                e = e4;
                                str2 = str;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pre3.PrefetchNetworkExecutor$post$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                JSONObject jSONObject6 = new JSONObject();
                                try {
                                    jSONObject6.put("code", 0);
                                    jSONObject6.put("response", new JSONObject(str2));
                                    jSONObject6.put("_raw", str2);
                                } catch (JSONException e5) {
                                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.cro1.pre3.PrefetchNetworkExecutor$post$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
                                }
                                return new C465310I6k(c1552090qNo, new C1552080qNn(e, jSONObject6));
                            }
                        } catch (HttpResponseException e6) {
                            e = e6;
                        }
                    } catch (HttpResponseException e7) {
                        e = e7;
                    }
                } catch (Exception e8) {
                    e = e8;
                }
            }
        }).continueWith(new AContinuationS662S0100000_10(callback, 10), Task.UI_THREAD_EXECUTOR);
    }
}
