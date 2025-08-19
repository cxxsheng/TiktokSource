package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.C1295704vQ;
import X.C1429500nC5;
import X.C1429770nCW;
import X.C1429780nCX;
import X.C1429820nCb;
import X.C1430760nE7;
import X.C1482800oa3;
import X.C1621630sBy;
import X.C468020IGv;
import X.InterfaceC1429480nC3;
import X.InterfaceC1430280nDL;
import X.InterfaceC1458630nx4;
import X.InterfaceC1482300oZF;
import X.InterfaceC1482660oZp;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.ApiHookImpl;
import com.bytedance.android.live.core.ILiveCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S2400000_30;
import kotlin.jvm.internal.ALambdaS12S2300000_30;
import kotlin.jvm.internal.ALambdaS6S2500000_30;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class FetchV3Method extends BaseStatefulMethod<JSONObject, JSONObject> {
    public static final C1429780nCX Companion = new Object() { // from class: X.0nCX
    };
    public static final int HTTP_CODE_UNKNOWN = -1;
    public static final String METHOD_GET = "get";
    public static final String METHOD_POST = "post";
    public Disposable disposable;
    public boolean isAddCommonParams = true;
    public boolean isPiaScene;
    public FetchTimingSession timingSession;

    public final boolean isPiaScene() {
        return this.isPiaScene;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onTerminate() {
        FetchTimingSession fetchTimingSession = this.timingSession;
        if (fetchTimingSession != null) {
            fetchTimingSession.clear();
        }
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onDestroy() {
        if (!Intrinsics.areEqual(InterfaceC1429480nC3.LIZLLL.getValue(), Boolean.TRUE) || !this.isPiaScene) {
            super.onDestroy();
        }
    }

    public final void setPiaScene(boolean z) {
        this.isPiaScene = z;
    }

    private final JSONObject appendJsbFlag(JSONObject jSONObject) throws JSONException {
        jSONObject.put("live_request_from_jsb", 1);
        return jSONObject;
    }

    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method$modifyHeadersAndGetResponseDecoder$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<HttpResponse, JSONObject> {
        public final /* synthetic */ String $pageUrl;
        public final /* synthetic */ boolean $reportMetric;
        public final /* synthetic */ FetchV3Method this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, boolean z, FetchV3Method fetchV3Method) {
            super(1, Intrinsics.Kotlin.class, "fromJsonResponse", "modifyHeadersAndGetResponseDecoder$fromJsonResponse(Ljava/lang/String;ZLcom/bytedance/android/live/browser/jsbridge/newmethods/FetchV3Method;Lcom/bytedance/android/livesdkapi/model/HttpResponse;)Lorg/json/JSONObject;", 0);
            this.$pageUrl = str;
            this.$reportMetric = z;
            this.this$0 = fetchV3Method;
        }

        @Override // kotlin.jvm.functions.Function1
        public final JSONObject invoke(HttpResponse p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FetchV3Method.modifyHeadersAndGetResponseDecoder$fromJsonResponse(this.$pageUrl, this.$reportMetric, this.this$0, p0);
        }
    }

    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method$modifyHeadersAndGetResponseDecoder$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<HttpResponse, JSONObject> {
        public final /* synthetic */ String $pageUrl;
        public final /* synthetic */ boolean $reportMetric;
        public final /* synthetic */ FetchV3Method this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, boolean z, FetchV3Method fetchV3Method) {
            super(1, Intrinsics.Kotlin.class, "fromJsonResponse", "modifyHeadersAndGetResponseDecoder$fromJsonResponse(Ljava/lang/String;ZLcom/bytedance/android/live/browser/jsbridge/newmethods/FetchV3Method;Lcom/bytedance/android/livesdkapi/model/HttpResponse;)Lorg/json/JSONObject;", 0);
            this.$pageUrl = str;
            this.$reportMetric = z;
            this.this$0 = fetchV3Method;
        }

        @Override // kotlin.jvm.functions.Function1
        public final JSONObject invoke(HttpResponse p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FetchV3Method.modifyHeadersAndGetResponseDecoder$fromJsonResponse(this.$pageUrl, this.$reportMetric, this.this$0, p0);
        }
    }

    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method$modifyHeadersAndGetResponseDecoder$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<HttpResponse, JSONObject> {
        public final /* synthetic */ String $pageUrl;
        public final /* synthetic */ boolean $reportMetric;
        public final /* synthetic */ FetchV3Method this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, boolean z, FetchV3Method fetchV3Method) {
            super(1, Intrinsics.Kotlin.class, "fromJsonResponse", "modifyHeadersAndGetResponseDecoder$fromJsonResponse(Ljava/lang/String;ZLcom/bytedance/android/live/browser/jsbridge/newmethods/FetchV3Method;Lcom/bytedance/android/livesdkapi/model/HttpResponse;)Lorg/json/JSONObject;", 0);
            this.$pageUrl = str;
            this.$reportMetric = z;
            this.this$0 = fetchV3Method;
        }

        @Override // kotlin.jvm.functions.Function1
        public final JSONObject invoke(HttpResponse p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FetchV3Method.modifyHeadersAndGetResponseDecoder$fromJsonResponse(this.$pageUrl, this.$reportMetric, this.this$0, p0);
        }
    }

    private final JSONObject appendWebcastSDK(JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString("webcast_sdk_version");
        if (strOptString == null || strOptString.length() == 0) {
            jSONObject.put("webcast_sdk_version", C468020IGv.LIZ);
        }
        return jSONObject;
    }

    private final List<NameValuePair> toNameValuePairs(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString == null) {
                strOptString = "";
            }
            arrayList.add(new NameValuePair(next, strOptString));
        }
        return arrayList;
    }

    private final JSONObject appendFeExtraFlag(JSONObject jSONObject) throws JSONException {
        Map<String, String> fEParamExtra;
        Set<Map.Entry<String, String>> setEntrySet;
        String str;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && (fEParamExtra = iMiddleWareHostContext.getFEParamExtra()) != null && (setEntrySet = fEParamExtra.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                if (str2 != null && str2.length() > 0 && (str = (String) entry.getValue()) != null && str.length() > 0) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Number tryGetErrorCodeFromMessage(String str) {
        Integer num = 0;
        if (str == null) {
            return num;
        }
        try {
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "InternalErrorCode=", 0, false, 6, (Object) null);
            String strSubstring = str.substring(iLastIndexOf$default + 18, StringsKt__StringsKt.indexOf$default((CharSequence) str, ',', iLastIndexOf$default, false, 4, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Integer.valueOf(Integer.parseInt(strSubstring));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.fet3", "trgercodfme", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                num = objCreateFailure;
            }
            return num;
        }
    }

    private final String addParameters(String str, JSONObject jSONObject) {
        String string;
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt == null || (string = objOpt.toString()) == null) {
                string = "";
            }
            builderBuildUpon.appendQueryParameter(next, string);
        }
        String string2 = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public final JSONObject getResultJson(JSONObject jSONObject, HttpResponse httpResponse) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("raw", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        String strLIZ = httpResponse.LIZ("x-tt-logid");
        if (strLIZ == null) {
            strLIZ = "";
        }
        jSONObject3.put("x-tt-logid", strLIZ);
        jSONObject2.put("header", jSONObject3);
        return jSONObject2;
    }

    private final String handleCustomAlert(JSONObject jSONObject, JSONObject jSONObject2) {
        Object objCreateFailure;
        Object objCreateFailure2;
        JSONObject jSONObjectOptJSONObject;
        try {
            objCreateFailure = jSONObject.optString("request_source");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.fet3", "hcusale", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        if (!TextUtils.equals("coin_pay", (String) objCreateFailure)) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("raw");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) != null) {
                objCreateFailure2 = jSONObjectOptJSONObject.optString("prompts");
            } else {
                objCreateFailure2 = null;
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.bro1.j.new.fet3", "hcusale", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, org.json.JSONObject] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void invoke(JSONObject params, CallContext context) throws JSONException {
        String lowerCase;
        String strOptString;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        FetchTimingSession.Companion.getClass();
        this.timingSession = C1429500nC5.LIZ(params.optBoolean("enable_timing", false));
        String strOptString2 = params.optString("url", "");
        String strOptString3 = params.optString("method", "");
        if (strOptString3 != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = strOptString3.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = METHOD_GET;
        }
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("headers");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("params");
        T jSONObject = jSONObjectOptJSONObject2;
        if (jSONObjectOptJSONObject2 == null) {
            jSONObject = new JSONObject();
        }
        objectRef.element = jSONObject;
        JSONObject jSONObjectOptJSONObject3 = params.optJSONObject("data");
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = new JSONObject();
        }
        this.isAddCommonParams = params.optBoolean("add_common_params", true);
        ?? r0 = (JSONObject) objectRef.element;
        appendJsbFlag(r0);
        objectRef.element = r0;
        appendWebcastSDK(r0);
        objectRef.element = r0;
        Intrinsics.checkNotNull(strOptString2);
        if (StringsKt__StringsKt.contains$default((CharSequence) strOptString2, (CharSequence) "aweme/v1/user/", false, 2, (Object) null) && (strOptString = ((JSONObject) objectRef.element).optString("sec_user_id")) != null && strOptString.length() != 0) {
            ((JSONObject) objectRef.element).remove("anchor_id");
        }
        if (context.getHybridView() instanceof WebView) {
            jSONObjectOptJSONObject.put("hybrid-app-engine", "webview");
        }
        View hybridView = context.getHybridView();
        if (hybridView != null) {
            ILatchService iLatchService = (ILatchService) AnnieEnv.LIZIZ(ILatchService.class);
            if (iLatchService.LJI(hybridView) || iLatchService.LL(hybridView)) {
                jSONObjectOptJSONObject.put("hybrid-app-engine", "lynx");
            }
        }
        this.disposable = Observable.just(lowerCase).subscribeOn(Schedulers.io()).map(new AFunctionS463S0100000_30((Function1) new ALambdaS6S2500000_30(this, (FetchV3Method) strOptString2, (String) jSONObjectOptJSONObject, (JSONObject) objectRef, (Ref.ObjectRef<JSONObject>) jSONObjectOptJSONObject3, (JSONObject) context.getUrl(), (String) params.optJSONObject("pb_extras"), (JSONObject) 0), 19)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS10S2400000_30(this, (FetchV3Method) context, (CallContext) objectRef, (Ref.ObjectRef<JSONObject>) params, (JSONObject) strOptString2, lowerCase, (String) 1), 326), new AConsumerS117S0100000_30((Function1) new ALambdaS12S2300000_30(this, (FetchV3Method) strOptString2, lowerCase, (String) objectRef, (Ref.ObjectRef<JSONObject>) context, (CallContext) 1), 326));
    }

    public final void logPbDecodeDuration(int i, String str, long j) throws JSONException {
        String str2;
        C1429820nCb c1429820nCb;
        InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) AnnieEnv.LIZIZ(InterfaceC1482660oZp.class)).LJZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", i);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", j);
        JSONObject jSONObject3 = new JSONObject();
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get("webcast");
        if (annieBizConfig != null && (c1429820nCb = annieBizConfig.LIZIZ) != null) {
            str2 = c1429820nCb.LIZ;
        } else {
            str2 = null;
        }
        jSONObject3.put("virtual_aid", str2);
        interfaceC1458630nx4LJZ.LIZIZ(null, "latch_pb_result_duration", str, jSONObject, jSONObject2, null, jSONObject3, 1, null);
    }

    public final void handleStatusCodeInterception(JSONObject jSONObject, Context context, JSONObject jSONObject2) throws Resources.NotFoundException {
        Object objCreateFailure;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("raw");
        if (jSONObjectOptJSONObject2 != null) {
            int iOptInt = jSONObjectOptJSONObject2.optInt("status_code");
            IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveCoreService.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
            ILiveCoreService iLiveCoreService = (ILiveCoreService) iServiceLJIIJ;
            if (!iLiveCoreService.liveRechargeIntercept(null, iOptInt, new C1430760nE7<>(), "", null)) {
                RequestError requestError = new RequestError();
                try {
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("raw");
                    if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("data")) != null) {
                        objCreateFailure = jSONObjectOptJSONObject.optString("prompts");
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.fet3", "hstacodint34", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str = (String) objCreateFailure;
                if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                    requestError.prompts = str;
                }
                iLiveCoreService.minorIntercept(null, iOptInt, "live_detail", requestError, null, jSONObject);
                String str2 = requestError.alert;
                if (str2 != null && str2.length() != 0) {
                    String strHandleCustomAlert = handleCustomAlert(jSONObject2, jSONObject);
                    Activity activityLIZ = C1295704vQ.LIZ(context);
                    if (activityLIZ != null) {
                        if (strHandleCustomAlert == null) {
                            strHandleCustomAlert = requestError.alert;
                        }
                        ExceptionUtils.displayAlert(activityLIZ, strHandleCustomAlert, C1621630sBy.LJJIII(R.string.__res_0x7f119459));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlin.jvm.functions.Function1<com.bytedance.android.livesdkapi.model.HttpResponse, org.json.JSONObject> modifyHeadersAndGetResponseDecoder(final java.lang.String r20, final org.json.JSONObject r21, java.util.List<com.bytedance.android.live.base.model.NameValuePair> r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method.modifyHeadersAndGetResponseDecoder(java.lang.String, org.json.JSONObject, java.util.List):kotlin.jvm.functions.Function1");
    }

    public static final JSONObject modifyHeadersAndGetResponseDecoder$fromJsonResponse(String str, boolean z, FetchV3Method fetchV3Method, HttpResponse httpResponse) throws RawNotJsonException {
        Object objCreateFailure;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        byte[] bArr = httpResponse.LJ;
        Intrinsics.checkNotNullExpressionValue(bArr, "getBody(...)");
        String str2 = new String(bArr, Charsets.UTF_8);
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (str != null && z) {
                fetchV3Method.logPbDecodeDuration(0, str, SystemClock.elapsedRealtime() - jElapsedRealtime);
            }
            objCreateFailure = fetchV3Method.getResultJson(jSONObject, httpResponse);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.fet3", "modifyHeadersAndGetResponseDecoder$fromJsonResponse", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return (JSONObject) objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            String strLIZ = httpResponse.LIZ("x-tt-logid");
            if (strLIZ == null) {
                strLIZ = "";
            }
            throw new RawNotJsonException(str2, strLIZ);
        }
        return new JSONObject();
    }

    public final void logPbDecodeResult(int i, String str, String str2, boolean z) throws JSONException {
        Object obj;
        C1429820nCb c1429820nCb;
        InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) AnnieEnv.LIZIZ(InterfaceC1482660oZp.class)).LJZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", i);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        jSONObject.put("dynamic", z ? 1 : 0);
        JSONObject jSONObject2 = new JSONObject();
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get("webcast");
        if (annieBizConfig != null && (c1429820nCb = annieBizConfig.LIZIZ) != null) {
            obj = c1429820nCb.LIZ;
        } else {
            obj = null;
        }
        jSONObject2.put("virtual_aid", obj);
        interfaceC1458630nx4LJZ.LIZIZ(null, "latch_pb_result_all", str2, jSONObject, null, null, jSONObject2, 1, null);
    }

    public final void reportJsbError(View view, String str, String str2, Throwable th) {
        int i;
        InterfaceC1482300oZF interfaceC1482300oZFWebViewMonitorHelper;
        NetworkErrorException networkErrorException;
        if ((th instanceof NetworkErrorException) && (networkErrorException = (NetworkErrorException) th) != null) {
            i = networkErrorException.statusCode;
        } else {
            i = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportJsbError reportJsbError: errorCode = ");
        sb.append(i);
        sb.append(", message: ");
        sb.append(th.getMessage());
        ALogger.i("fetch", StringBuilderCache.release(sb));
        if (view == null) {
            return;
        }
        if (view instanceof WebView) {
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
            if (iBaseBrowserService != null && (interfaceC1482300oZFWebViewMonitorHelper = iBaseBrowserService.webViewMonitorHelper()) != null) {
                interfaceC1482300oZFWebViewMonitorHelper.LIZ((WebView) view, str, str2, i, th.getMessage());
                return;
            }
            return;
        }
        IBrowserService iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBrowserService == null) {
            return;
        }
        iBrowserService.reportLynxFetchJsbError(view, str, str2, i, th.getMessage());
    }

    public final JSONObject handleGet(String str, JSONObject jSONObject, JSONObject jSONObject2, String str2, JSONObject jSONObject3) throws JSONException {
        InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDL;
        List<NameValuePair> nameValuePairs = toNameValuePairs(jSONObject);
        Function1<HttpResponse, JSONObject> function1ModifyHeadersAndGetResponseDecoder = modifyHeadersAndGetResponseDecoder(str2, jSONObject3, nameValuePairs);
        if (C1429770nCW.LIZ.getValue().booleanValue()) {
            interfaceC1430280nDL = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).get(ApiHookImpl.LIZ(addParameters(str, jSONObject2)), nameValuePairs);
        } else {
            interfaceC1430280nDL = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).get(ApiHookImpl.LIZ(addParameters(str, jSONObject2)), nameValuePairs);
        }
        return function1ModifyHeadersAndGetResponseDecoder.invoke(interfaceC1430280nDL.LIZ());
    }

    public final JSONObject handlePost(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str2, JSONObject jSONObject4) throws JSONException, IOException {
        byte[] byteArray;
        String str3;
        InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDLPost;
        if (Intrinsics.areEqual(jSONObject.optString("Content-Type"), "application/json")) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            byteArray = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(byteArray, "getBytes(...)");
            str3 = "application/json; charset=UTF-8";
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterator<String> itKeys = jSONObject3.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (byteArrayOutputStream.size() > 0) {
                    byteArrayOutputStream.write(38);
                }
                String strEncode = URLEncoder.encode(next, "UTF-8");
                String strOptString = jSONObject3.optString(next);
                if (strOptString == null) {
                    strOptString = "";
                }
                String strEncode2 = URLEncoder.encode(strOptString, "UTF-8");
                Intrinsics.checkNotNull(strEncode);
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                byte[] bytes = strEncode.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byteArrayOutputStream.write(bytes);
                byteArrayOutputStream.write(61);
                Intrinsics.checkNotNull(strEncode2);
                Charset charsetForName2 = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
                byte[] bytes2 = strEncode2.getBytes(charsetForName2);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                byteArrayOutputStream.write(bytes2);
            }
            byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            str3 = "application/x-www-form-urlencoded; charset=UTF-8";
        }
        List<NameValuePair> nameValuePairs = toNameValuePairs(jSONObject);
        Function1<HttpResponse, JSONObject> function1ModifyHeadersAndGetResponseDecoder = modifyHeadersAndGetResponseDecoder(str2, jSONObject4, nameValuePairs);
        if (C1429770nCW.LIZ.getValue().booleanValue()) {
            interfaceC1430280nDLPost = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).post(ApiHookImpl.LIZ(addParameters(str, jSONObject2)), nameValuePairs, str3, byteArray);
        } else {
            interfaceC1430280nDLPost = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).post(ApiHookImpl.LIZ(addParameters(str, jSONObject2)), nameValuePairs, str3, byteArray);
        }
        return function1ModifyHeadersAndGetResponseDecoder.invoke(interfaceC1430280nDLPost.LIZ());
    }
}
