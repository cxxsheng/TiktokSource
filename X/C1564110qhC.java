package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.android.loki.ability.method.net.RequestMethodType;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0qhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564110qhC {
    public final String LIZ = C1564110qhC.class.getSimpleName();

    public final void LIZ(JSONObject params, C1565520qjT iReturn) {
        ExecutorService normalThreadExecutor;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("url");
        String strOptString2 = params.optString("method");
        if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString) && strOptString2 != null && strOptString2.length() != 0) {
            boolean zOptBoolean = params.optBoolean("addCommonParams", true);
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("body");
            if (strOptString2 != null) {
                String lowerCase = strOptString2.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                if (Intrinsics.areEqual(lowerCase, "post") && jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = params.optJSONObject("data");
                }
                JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("params");
                JSONObject jSONObjectOptJSONObject3 = params.optJSONObject("header");
                C1564180qhJ c1564180qhJ = new C1564180qhJ(strOptString, strOptString2);
                c1564180qhJ.LIZ = zOptBoolean;
                c1564180qhJ.LIZIZ = jSONObjectOptJSONObject;
                c1564180qhJ.LIZJ = jSONObjectOptJSONObject2;
                c1564180qhJ.LIZLLL = jSONObjectOptJSONObject3;
                C1564120qhD c1564120qhD = RequestMethodType.Companion;
                String str = c1564180qhJ.LJFF;
                c1564120qhD.getClass();
                RequestMethodType requestMethodTypeLIZ = C1564120qhD.LIZ(str);
                if (requestMethodTypeLIZ == RequestMethodType.UNSUPPORTED) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unsupported method: ");
                    sb.append(c1564180qhJ.LJFF);
                    iReturn.onFailed(0, StringBuilderCache.release(sb));
                    return;
                }
                IThreadPoolExecutorDepend iThreadPoolExecutorDepend = C1544500qBZ.LJFF;
                if (iThreadPoolExecutorDepend != null && (normalThreadExecutor = iThreadPoolExecutorDepend.getNormalThreadExecutor()) != null) {
                    normalThreadExecutor.execute(new RunnableC1564100qhB(this, c1564180qhJ, requestMethodTypeLIZ, iReturn));
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        iReturn.onFailed(0, "lack of params: method or url");
    }

    public final void LIZIZ(AbstractC1518490pVc abstractC1518490pVc, final C1564140qhF c1564140qhF) {
        if (abstractC1518490pVc == null) {
            LIZJ(c1564140qhF, -408, "connection failed", null);
            return;
        }
        final String strLJ = abstractC1518490pVc.LJ();
        if (strLJ == null || strLJ.length() <= 0) {
            strLJ = null;
        }
        if (strLJ == null) {
            Lazy lazy = LokiLogger.LIZ;
            String TAG = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            LokiLogger.LIZ(TAG, "response body is null");
            if (!LIZJ(c1564140qhF, abstractC1518490pVc.LIZJ(), abstractC1518490pVc.LIZ(), abstractC1518490pVc.LIZIZ())) {
                final LinkedHashMap<String, String> linkedHashMapLIZLLL = abstractC1518490pVc.LIZLLL();
                final Integer numLIZJ = abstractC1518490pVc.LIZJ();
                ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object objCreateFailure;
                        boolean z;
                        String str;
                        try {
                            try {
                                objCreateFailure = new JSONObject(strLJ);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.a.lok.abi.met.ne.NetRequestUtil$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                                z = false;
                            } else {
                                objCreateFailure = new JSONObject();
                                z = true;
                            }
                            JSONObject jSONObject = (JSONObject) objCreateFailure;
                            C1564110qhC c1564110qhC = this.a;
                            LinkedHashMap linkedHashMap = linkedHashMapLIZLLL;
                            c1564110qhC.getClass();
                            String str2 = "";
                            if (linkedHashMap.containsKey("x-tt-logid") && (str = (String) linkedHashMap.get("x-tt-logid")) != null) {
                                str2 = str;
                            }
                            JSONObject response = jSONObject.put("_Header_RequestID", str2);
                            C08DU c08du = c1564140qhF;
                            Intrinsics.checkNotNullExpressionValue(response, "response");
                            c08du.LIZ(response, strLJ, linkedHashMapLIZLLL, numLIZJ, z);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ie.a.lok.abi.met.ne.NetRequestUtil$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                });
                return;
            }
            return;
        }
        if (!LIZJ(c1564140qhF, abstractC1518490pVc.LIZJ(), abstractC1518490pVc.LIZ(), abstractC1518490pVc.LIZIZ())) {
            Lazy lazy2 = LokiLogger.LIZ;
            String TAG2 = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            LokiLogger.LIZ(TAG2, "handle response body");
            final LinkedHashMap<String, String> linkedHashMapLIZLLL2 = abstractC1518490pVc.LIZLLL();
            final Integer numLIZJ2 = abstractC1518490pVc.LIZJ();
            ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    boolean z;
                    String str;
                    try {
                        try {
                            objCreateFailure = new JSONObject(strLJ);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.a.lok.abi.met.ne.NetRequestUtil$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                            z = false;
                        } else {
                            objCreateFailure = new JSONObject();
                            z = true;
                        }
                        JSONObject jSONObject = (JSONObject) objCreateFailure;
                        C1564110qhC c1564110qhC = this.a;
                        LinkedHashMap linkedHashMap = linkedHashMapLIZLLL2;
                        c1564110qhC.getClass();
                        String str2 = "";
                        if (linkedHashMap.containsKey("x-tt-logid") && (str = (String) linkedHashMap.get("x-tt-logid")) != null) {
                            str2 = str;
                        }
                        JSONObject response = jSONObject.put("_Header_RequestID", str2);
                        C08DU c08du = c1564140qhF;
                        Intrinsics.checkNotNullExpressionValue(response, "response");
                        c08du.LIZ(response, strLJ, linkedHashMapLIZLLL2, numLIZJ2, z);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.a.lok.abi.met.ne.NetRequestUtil$handleSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            });
        }
    }

    public final boolean LIZJ(final C1564140qhF c1564140qhF, final Integer num, final String str, final Throwable th) {
        if (th == null && TextUtils.isEmpty(str)) {
            return false;
        }
        if ((str == null || str.length() <= 0) && (th == null || (str = th.getMessage()) == null)) {
            str = "";
        }
        ThreadUtils.LIZ().post(new Runnable() { // from class: X.08DV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C08DU c08du = c1564140qhF;
                    Integer num2 = num;
                    Throwable th2 = th;
                    if (th2 == null) {
                        th2 = new Throwable(str);
                    }
                    c08du.LIZIZ(num2, th2);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.ie.a.lok.abi.met.ne.NetRequestUtil$handleError$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                }
            }
        });
        Lazy lazy = LokiLogger.LIZ;
        String TAG = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        LokiLogger.LIZ(TAG, "handle error finish");
        return true;
    }
}
