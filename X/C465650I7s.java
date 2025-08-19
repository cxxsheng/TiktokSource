package X;

import Y.AContinuationS662S0100000_10;
import android.net.Uri;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.net.CommonApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465650I7s implements INetworkExecutor {
    public static final C465650I7s LIZ = new C465650I7s();
    public static final CommonApi LIZIZ = (CommonApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(CommonApi.class);

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(java.lang.String r6) {
        /*
            r5 = this;
            X.0nU4 r4 = new X.0nU4
            r4.<init>(r6)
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
        throw new UnsupportedOperationException("Method not decompiled: X.C465650I7s.LIZ(java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void get(final String url, final Map<String, String> headers, INetworkExecutor.Callback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Task.callInBackground(new Callable() { // from class: X.0I7q
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                C465650I7s c465650I7s = C465650I7s.LIZ;
                String strLIZ = c465650I7s.LIZ(url);
                C1552090qNo c1552090qNo = new C1552090qNo(FetchV3Method.METHOD_GET, c465650I7s.LIZ(url), null);
                try {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = headers.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
                    }
                    String strBody = C465650I7s.LIZIZ.doGet(strLIZ, (Map<String, String>) null, arrayList).execute().body();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    jSONObject.put("_raw", strBody);
                    jSONObject.put("response", new JSONObject(strBody));
                    return new C465310I6k(c1552090qNo, new C1552080qNn(null, jSONObject));
                } catch (HttpResponseException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pre3.H5NetworkExecutor$get$1", "cal", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
                    JSONObject jSONObject2 = new JSONObject();
                    C465650I7s c465650I7s2 = C465650I7s.LIZ;
                    int statusCode = e.getStatusCode();
                    String message = e.getMessage();
                    c465650I7s2.getClass();
                    C465650I7s.LIZIZ(statusCode, message, "", jSONObject2);
                    return new C465310I6k(c1552090qNo, new C1552080qNn(e, jSONObject2));
                } catch (ApiServerException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cro1.pre3.H5NetworkExecutor$get$1", "cal", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("_raw", e2.getResponse());
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cro1.pre3.H5NetworkExecutor$get$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    C465650I7s c465650I7s3 = C465650I7s.LIZ;
                    int errorCode = e2.getErrorCode();
                    String errorMsg = e2.getErrorMsg();
                    String prompt = e2.getPrompt();
                    Intrinsics.checkNotNullExpressionValue(prompt, "getPrompt(...)");
                    c465650I7s3.getClass();
                    C465650I7s.LIZIZ(errorCode, errorMsg, prompt, jSONObject3);
                    return new C465310I6k(c1552090qNo, new C1552080qNn(e2, jSONObject3));
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.cro1.pre3.H5NetworkExecutor$get$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    JSONObject jSONObject4 = new JSONObject();
                    C465650I7s c465650I7s4 = C465650I7s.LIZ;
                    String message2 = e4.getMessage();
                    c465650I7s4.getClass();
                    C465650I7s.LIZIZ(-408, message2, "", jSONObject4);
                    return new C465310I6k(c1552090qNo, new C1552080qNn(e4, jSONObject4));
                }
            }
        }).continueWith(new AContinuationS662S0100000_10(callback, 7), Task.UI_THREAD_EXECUTOR);
    }

    public static void LIZIZ(int i, String str, String str2, JSONObject jSONObject) throws JSONException {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pre3.h5n", "seres1incompar2", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            jSONObject.put("response", jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cro1.pre3.h5n", "res1ertfroendwra1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void get(String str, Map<String, String> map, boolean z, Map<String, String> map2, INetworkExecutor.Callback callback) {
        INetworkExecutor.DefaultImpls.get(this, str, map, z, map2, callback);
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void post(final String url, final Map<String, String> headers, final String mimeType, final JSONObject postData, INetworkExecutor.Callback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(postData, "postData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Task.callInBackground(new Callable() { // from class: X.0I7V
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                String str;
                String str2;
                String path;
                C465650I7s c465650I7s = C465650I7s.LIZ;
                String url2 = c465650I7s.LIZ(url);
                String strLIZ = c465650I7s.LIZ(url);
                JSONObject jSONObject = postData;
                C1552090qNo c1552090qNo = new C1552090qNo("post", strLIZ, jSONObject);
                String str3 = "";
                try {
                    try {
                        str = mimeType;
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        if (str != null) {
                            try {
                                Map<String, String> map = headers;
                                ArrayList arrayList = new ArrayList(map.size());
                                for (Map.Entry<String, String> entry : map.entrySet()) {
                                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                                }
                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                                Intrinsics.checkNotNullParameter(url2, "url");
                                SsResponse ssResponseLIZ = C465690I7w.LIZ(url2, str, jSONObject, mutableList);
                                Intrinsics.checkNotNull(ssResponseLIZ);
                                Object objBody = ssResponseLIZ.body();
                                Intrinsics.checkNotNull(objBody);
                                str2 = (String) objBody;
                            } catch (HttpResponseException e2) {
                                e = e2;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pre3.H5NetworkExecutor$post$1", "cal", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("code", 0);
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("errCode", e.getStatusCode());
                                    jSONObject3.put("message", e.getMessage());
                                    jSONObject2.put("error", jSONObject3);
                                } catch (JSONException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cro1.pre3.H5NetworkExecutor$post$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                }
                                return new C465310I6k(c1552090qNo, new C1552080qNn(e, jSONObject2));
                            }
                        } else {
                            HashMap map2 = new HashMap();
                            JSONObject jSONObject4 = postData;
                            if (jSONObject4 != null) {
                                Iterator<String> itKeys = jSONObject4.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map2.put(next, postData.optString(next, ""));
                                }
                            }
                            Uri uri = Uri.parse(url2);
                            String host = uri.getHost();
                            if (host != null && (path = uri.getPath()) != null) {
                                NetworkCommonParams.loadTo$default(map2, path, host, true, null, null, 48, null);
                            }
                            String strBody = C465650I7s.LIZIZ.doPost(url, map2).execute().body();
                            Intrinsics.checkNotNullExpressionValue(strBody, "body(...)");
                            str2 = strBody;
                        }
                        str3 = str2;
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("code", 1);
                        jSONObject5.put("response", new JSONObject(str3));
                        jSONObject5.put("_raw", str3);
                        return new C465310I6k(c1552090qNo, new C1552080qNn(null, jSONObject5));
                    } catch (HttpResponseException e4) {
                        e = e4;
                    } catch (Exception e5) {
                        e = e5;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pre3.H5NetworkExecutor$post$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        JSONObject jSONObject6 = new JSONObject();
                        try {
                            jSONObject6.put("code", 0);
                            jSONObject6.put("response", new JSONObject(str3));
                            jSONObject6.put("_raw", str3);
                        } catch (JSONException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.cro1.pre3.H5NetworkExecutor$post$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                        }
                        return new C465310I6k(c1552090qNo, new C1552080qNn(e, jSONObject6));
                    }
                } catch (HttpResponseException e7) {
                    e = e7;
                }
            }
        }).continueWith(new AContinuationS662S0100000_10(callback, 8), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, boolean z, Map<String, String> map2, INetworkExecutor.Callback callback) {
        INetworkExecutor.DefaultImpls.post(this, str, map, str2, jSONObject, z, map2, callback);
    }
}
