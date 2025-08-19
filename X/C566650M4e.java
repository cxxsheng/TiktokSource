package X;

import O.O;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0M4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566650M4e {
    public static String LJ(int i) {
        if (i == 0) {
            return "aweme/v1/aweme/post";
        }
        if (i == 2) {
            return "aweme/v1/aweme/favorite";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("urlTagByType/");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(final int i, final String str) {
        Task.call(new Callable() { // from class: X.0M4c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = i;
                String str2 = str;
                try {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("request_type", i2);
                    eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_profile_list_request_data", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.AwemeEmptyMonitorUtils", "com.ss.android.ugc.aweme.profile.util.AwemeEmptyMonitorUtils", "lambda$mobRequest$4", "(ILjava/lang/String;)Ljava/lang/Object;", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(4, O.C("request:", C566650M4e.LJ(i2)), eventMapBuilderNewBuilder.builder().toString());
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.awe22", "lam18req7", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        }, MobClickHelper.getExecutorService());
    }

    public static void LIZIZ(final int i, final Exception exc, final boolean z) {
        Task.call(new Callable() { // from class: X.0M4d
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                String string;
                String string2;
                int i2 = i;
                boolean z2 = z;
                Exception exc2 = exc;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("pageType", i2);
                    jSONObject.put("loadMore", z2);
                    if (exc2 instanceof ApiServerException) {
                        string2 = ((ApiServerException) exc2).getResponse();
                    } else {
                        string2 = exc2.toString();
                    }
                    jSONObject.put("errorMsg", string2);
                    jSONObject2.put("success", 0);
                    jSONObject2.put("errorResponse", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.awe22", "lam5fai3", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                TerminalMonitor.monitorCommonLog("aweme_profile_list_failure_log", jSONObject2);
                String strC = O.C("response:fail:", C566650M4e.LJ(i2));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("loadMore", Boolean.valueOf(z2));
                if (exc2 instanceof ApiServerException) {
                    string = ((ApiServerException) exc2).getResponse();
                } else {
                    string = exc2.toString();
                }
                eventMapBuilderNewBuilder.appendParam("errorMsg", string);
                CrashlyticsWrapper.log(4, strC, eventMapBuilderNewBuilder.builder().toString());
                return null;
            }
        }, MobClickHelper.getExecutorService());
    }

    public static void LIZJ(final int i, final int i2, final boolean z) {
        Task.call(new Callable() { // from class: X.0M4g
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                int i3 = i;
                boolean z2 = z;
                int i4 = i2;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("request", "request");
                    jSONObject.put("pageType", i3);
                    jSONObject.put("loadMore", z2);
                    jSONObject.put("curCount", i4);
                    jSONObject2.put("success", 1);
                    jSONObject2.put("errorResponse", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.awe22", "lam5req8", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                TerminalMonitor.monitorCommonLog("aweme_favorite_list_data_log", jSONObject2);
                return null;
            }
        }, MobClickHelper.getExecutorService());
    }

    public static void LIZLLL(final int i, final int i2, final int i3, final long j, final long j2, final boolean z) {
        Task.call(new Callable() { // from class: X.0M4f
            public final /* synthetic */ int a = 0;

            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                int i4 = this.a;
                int i5 = i;
                boolean z2 = z;
                int i6 = i2;
                long j3 = j;
                long j4 = j2;
                int i7 = i3;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("status_code", i4);
                    jSONObject.put("pageType", i5);
                    jSONObject.put("loadMore", z2);
                    jSONObject.put("hasMore", String.valueOf(i6));
                    jSONObject.put("maxCursor", String.valueOf(j3));
                    jSONObject.put("minCursor", String.valueOf(j4));
                    jSONObject.put("listCount", String.valueOf(i7));
                    jSONObject2.put("success", 1);
                    jSONObject2.put("errorResponse", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.awe22", "lam5suc4", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                TerminalMonitor.monitorCommonLog("aweme_favorite_list_data_log", jSONObject2);
                return null;
            }
        }, MobClickHelper.getExecutorService());
    }
}
