package X;

import android.net.Uri;
import com.bytedance.android.ad.rewarded.runtime.INetworkListenerCompat;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.IPromise;
import com.ss.android.excitingvideo.INetworkListener;
import com.ss.android.excitingvideo.INetworkListenerV2;
import com.ss.android.excitingvideo.exception.RequestException;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.json.JSONObject;

/* renamed from: X.18ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21435318ns {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(String str) {
        if (str == null) {
            return false;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(lowerCase, "https://", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static Map LIZLLL(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, jSONObject.optString(next));
        }
        return linkedHashMap;
    }

    public static Object LIZIZ(JSONObject jSONObject, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LIZ(jSONObject, new IPromise() { // from class: X.13HN
            @Override // com.ss.android.ad.lynx.api.IPromise
            public final void resolve(JSONObject value) {
                Intrinsics.checkNotNullParameter(value, "value");
                CancellableContinuation<JSONObject> cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(value);
                cancellableContinuation.resumeWith(value);
            }

            @Override // com.ss.android.ad.lynx.api.IPromise
            public final void reject(String str, String str2) {
                CancellableContinuation<JSONObject> cancellableContinuation = cancellableContinuationImpl;
                Object objCreateFailure = ResultKt.createFailure(new RequestException.FetchException(str, str2));
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static void LIZ(final JSONObject jSONObject, final IPromise iPromise) {
        Map<String, String> mapLIZLLL;
        String str;
        if (iPromise == null) {
            return;
        }
        if (jSONObject != null && jSONObject.length() != 0) {
            Map<String, String> mapLIZLLL2 = null;
            INetworkListenerV2 iNetworkListenerV2 = (INetworkListenerV2) BDAServiceManager.getService(INetworkListenerCompat.class, null);
            if (iNetworkListenerV2 == null) {
                iPromise.reject("0", "network client is not ready");
                ExcitingSdkMonitorUtils.monitorSDKCallbackError("fetch data error, INetworkListener is not INetworkListenerV2");
                return;
            }
            String strOptString = jSONObject.optString("url");
            String path = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            if ((strOptString == null || strOptString.length() == 0) && (path == null || path.length() == 0)) {
                iPromise.reject("0", "url and path are empty");
                return;
            }
            if (!LIZJ(strOptString)) {
                Intrinsics.checkNotNullExpressionValue(path, "path");
                if (!StringsKt__StringsJVMKt.startsWith$default(path, "/", false, 2, null)) {
                    iPromise.reject("0", "path is not start with /");
                    return;
                }
                String fetchApiUrlPrefix = iNetworkListenerV2.getFetchApiUrlPrefix();
                if (!LIZJ(fetchApiUrlPrefix)) {
                    iPromise.reject("0", "not support only path now");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(fetchApiUrlPrefix);
                sb.append(path);
                strOptString = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get INetworkListenerV2.fetchApiUrlPrefix() error, apiUrlPrefix=");
                sb2.append(fetchApiUrlPrefix);
                ExcitingSdkMonitorUtils.monitorSDKCallbackError(StringBuilderCache.release(sb2));
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
            if (jSONObjectOptJSONObject != null) {
                mapLIZLLL = LIZLLL(jSONObjectOptJSONObject);
            } else {
                mapLIZLLL = null;
            }
            INetworkListener.NetworkCallback networkCallback = new INetworkListener.NetworkCallback() { // from class: X.18np
                @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
                public final void onSuccess(String str2) {
                    Response.Builder builder = new Response.Builder();
                    builder.httpCode(CameraPositionSearchWaitTime.DEFAULT);
                    builder.httpBody(str2);
                    onResponse(builder.build());
                }

                @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
                public final void onResponse(Response response) {
                    String httpBody;
                    RewardLogUtils.LogInfo logInfo = new RewardLogUtils.LogInfo("JSB fetch result : ", null);
                    logInfo.appendParam("JSB params", jSONObject);
                    if (response == null || (httpBody = response.getHttpBody()) == null) {
                        httpBody = "";
                    }
                    logInfo.appendParam("response", httpBody);
                    RewardLogUtils.aLogInfo(logInfo.toString());
                    if (response == null) {
                        iPromise.reject("0", "response is empty");
                        return;
                    }
                    if (response.isSuccessful()) {
                        try {
                            iPromise.resolve(new JSONObject(response.getHttpBody()));
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.FetchUtils$doRequest$networkCallback$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            iPromise.reject("0", "response body is not json");
                            return;
                        }
                    }
                    iPromise.reject("0", "network error");
                }

                @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
                public final void onFail(int i, String str2) {
                    Response.Builder builder = new Response.Builder();
                    builder.errorCode(i);
                    builder.errorMessage(str2);
                    onResponse(builder.build());
                }
            };
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("params");
            String strOptString2 = jSONObject.optString("method");
            if (Intrinsics.areEqual(strOptString2, "GET")) {
                Uri.Builder builderBuildUpon = Uri.parse(strOptString).buildUpon();
                if (jSONObjectOptJSONObject2 != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        builderBuildUpon.appendQueryParameter(next, jSONObjectOptJSONObject2.optString(next));
                    }
                }
                iNetworkListenerV2.requestGet(builderBuildUpon.build().toString(), mapLIZLLL, networkCallback);
                return;
            }
            if (Intrinsics.areEqual(strOptString2, "POST")) {
                if (mapLIZLLL != null) {
                    str = mapLIZLLL.get("Content-Type");
                    if (str == null) {
                        str = mapLIZLLL.get("content-type");
                    }
                } else {
                    str = null;
                }
                if (StringsKt__StringsJVMKt.equals("application/json", str, true)) {
                    iNetworkListenerV2.requestPostJson(strOptString, jSONObjectOptJSONObject2, mapLIZLLL, networkCallback);
                    return;
                }
                if (jSONObjectOptJSONObject2 != null) {
                    mapLIZLLL2 = LIZLLL(jSONObjectOptJSONObject2);
                }
                iNetworkListenerV2.requestPostForm(strOptString, mapLIZLLL2, mapLIZLLL, networkCallback);
                return;
            }
            iPromise.reject("0", "unknown method");
            return;
        }
        iPromise.reject("0", "params is empty");
    }
}
