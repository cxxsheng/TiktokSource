package X;

import X.C389670F9m;
import X.C389800F9z;
import android.os.SystemClock;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389800F9z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(final String api, final BaseResponse baseResponse, long j) {
        Intrinsics.checkNotNullParameter(api, "api");
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        C0FA0 c0fa0 = C0FA0.LIZ;
        final Function2<C389670F9m, Long, Unit> function2 = new Function2<C389670F9m, Long, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeMonitor$onRequestSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(C389670F9m c389670F9m, Long l) {
                String str;
                BaseResponse.ServerTimeExtra serverTimeExtra;
                C389670F9m result = c389670F9m;
                Long l2 = l;
                Intrinsics.checkNotNullParameter(result, "result");
                String str2 = api;
                int i = result.LIZ;
                int i2 = result.LIZIZ;
                String str3 = result.LIZJ;
                BaseResponse baseResponse2 = baseResponse;
                if (baseResponse2 != null && (serverTimeExtra = baseResponse2.extra) != null) {
                    str = serverTimeExtra.logid;
                } else {
                    str = null;
                }
                C389800F9z.LIZ(str2, i, i2, str3, str, jElapsedRealtime, l2);
                return Unit.INSTANCE;
            }
        };
        c0fa0.getClass();
        if (baseResponse == null) {
            function2.invoke(C0FA0.LIZLLL(-1, "response is null"), null);
            return;
        }
        int i = baseResponse.status_code;
        if (i != 0) {
            String str = baseResponse.status_msg;
            if (str == null) {
                str = "";
            }
            function2.invoke(C0FA0.LIZLLL(i, str), null);
            return;
        }
        final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.0F9a
            public CallbackRunnable _d_p;

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:102:0x01ad, code lost:
            
                if (r4.intValue() == 2) goto L138;
             */
            /* JADX WARN: Code restructure failed: missing block: B:130:0x0233, code lost:
            
                if (r4.intValue() == 1) goto L138;
             */
            /* JADX WARN: Code restructure failed: missing block: B:80:0x0152, code lost:
            
                if (r5 != null) goto L76;
             */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:138:0x0260  */
            /* JADX WARN: Removed duplicated region for block: B:4:0x0018  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 740
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC389550F9a.run():void");
            }
        });
    }

    public static void LIZJ(long j, String api, Throwable th) {
        C389670F9m c389670F9m;
        Object rawResponse;
        BaseResponse baseResponse;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        ApiServerException apiServerException;
        Intrinsics.checkNotNullParameter(api, "api");
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        C0FA0.LIZ.getClass();
        String str = null;
        if (th == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRequestError unknown error ");
            sb.append((String) null);
            sb.append(' ');
            sb.append(th);
            c389670F9m = new C389670F9m(99, -1, StringBuilderCache.release(sb));
        } else if (th instanceof IllegalArgumentException) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request arg error ");
            sb2.append(th.getMessage());
            sb2.append(' ');
            sb2.append(th);
            sb2.append(' ');
            sb2.append(th.getClass());
            c389670F9m = new C389670F9m(1, -1, StringBuilderCache.release(sb2));
        } else if (C0FA0.LIZJ(th) != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("network error, ");
            sb3.append(th.getMessage());
            sb3.append(", ");
            sb3.append(th.getClass());
            sb3.append(' ');
            sb3.append(th);
            c389670F9m = new C389670F9m(2, C0FA0.LIZJ(th), StringBuilderCache.release(sb3));
        } else if (th instanceof ApiServerException) {
            ApiServerException apiServerException2 = (ApiServerException) th;
            int errorCode = apiServerException2.getErrorCode();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("server business error: ");
            sb4.append(apiServerException2.getErrorMsg());
            sb4.append(", ");
            sb4.append(th.getClass());
            sb4.append(' ');
            sb4.append(th);
            c389670F9m = C0FA0.LIZLLL(errorCode, StringBuilderCache.release(sb4));
        } else if (th instanceof NetworkNotAvailabeException) {
            NetworkNotAvailabeException networkNotAvailabeException = (NetworkNotAvailabeException) th;
            int cronetInternalErrorCode = networkNotAvailabeException.getCronetInternalErrorCode();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("network not available ");
            sb5.append(cronetInternalErrorCode);
            sb5.append(' ');
            sb5.append(networkNotAvailabeException.getMessage());
            sb5.append(' ');
            sb5.append(th.getClass());
            sb5.append(' ');
            sb5.append(th);
            c389670F9m = new C389670F9m(2, networkNotAvailabeException.getCronetInternalErrorCode(), StringBuilderCache.release(sb5));
        } else if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            if (cronetIOException.getStatusCode() == 0) {
                int cronetInternalErrorCode2 = cronetIOException.getCronetInternalErrorCode();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("network error code=");
                sb6.append(cronetInternalErrorCode2);
                sb6.append(' ');
                sb6.append(cronetIOException.getMessage());
                sb6.append(' ');
                sb6.append(th.getClass());
                sb6.append(' ');
                sb6.append(th);
                c389670F9m = new C389670F9m(2, cronetInternalErrorCode2, StringBuilderCache.release(sb6));
            } else {
                int statusCode = cronetIOException.getStatusCode();
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("server error code=");
                sb7.append(statusCode);
                sb7.append(", cronetCode=");
                sb7.append(cronetIOException.getCronetInternalErrorCode());
                sb7.append(' ');
                sb7.append(cronetIOException.getMessage());
                sb7.append(' ');
                sb7.append(th);
                sb7.append(' ');
                sb7.append(th.getClass());
                c389670F9m = new C389670F9m(3, statusCode, StringBuilderCache.release(sb7));
            }
        } else {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("onRequestError unknown error ");
            sb8.append(th.getMessage());
            sb8.append(' ');
            sb8.append(th);
            c389670F9m = new C389670F9m(99, -1, StringBuilderCache.release(sb8));
        }
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            rawResponse = apiServerException.getRawResponse();
        } else {
            rawResponse = null;
        }
        if (rawResponse instanceof BaseResponse) {
            baseResponse = (BaseResponse) rawResponse;
        } else {
            baseResponse = null;
        }
        int i = c389670F9m.LIZ;
        int i2 = c389670F9m.LIZIZ;
        String str2 = c389670F9m.LIZJ;
        if (baseResponse != null && (serverTimeExtra = baseResponse.extra) != null) {
            str = serverTimeExtra.logid;
        }
        LIZ(api, i, i2, str2, str, jElapsedRealtime, null);
    }

    public static void LIZIZ(int i, long j, int i2, String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("error_code", i2);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("error_desc", str);
        }
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("pop_id", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("common_subscribe_panel_trigger", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeMonitor", "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeMonitor", "monitorPanelTrigger", "(IILjava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(String str, int i, int i2, String str2, String str3, long j, Long l) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("api", str);
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("error_code", i2);
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("error_desc", str2);
        }
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("log_id", str3);
        }
        eventMapBuilderNewBuilder.appendParam("request_duration", j);
        if (l != null) {
            eventMapBuilderNewBuilder.appendParam("response_validation_duration", l.longValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("common_subscribe_network_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeMonitor", "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeMonitor", "monitorNetworkFinish", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;JLjava/lang/Long;)V", "0");
    }
}
