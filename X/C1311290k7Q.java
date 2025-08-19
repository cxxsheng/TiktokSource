package X;

import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.google.gson.JsonParseException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k7Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311290k7Q {
    public static final /* synthetic */ int LIZ = 0;

    static {
        AppContextManager.INSTANCE.getApplicationContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C1309940k5F r6) {
        /*
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Long r0 = r6.LIZIZ
            if (r0 == 0) goto L60
            long r1 = r0.longValue()
            java.lang.Long r0 = r6.LIZJ
            if (r0 == 0) goto L60
            long r3 = r0.longValue()
            long r3 = r3 - r1
        L16:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            int r1 = r6.LIZLLL
            java.lang.String r0 = "status"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "duration"
            r2.appendParam(r0, r3)
            int r1 = r6.LIZLLL
            r0 = 2
            if (r1 != r0) goto L39
            int r1 = r6.LJI
            java.lang.String r0 = "cancel_type"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r6.LJII
            java.lang.String r0 = "cancel_msg"
            r2.appendParam(r0, r1)
        L39:
            int r1 = r6.LIZLLL
            r0 = 1
            if (r1 != r0) goto L4c
            int r1 = r6.LJ
            java.lang.String r0 = "error_type"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r6.LJFF
            java.lang.String r0 = "error_info"
            r2.appendParam(r0, r1)
        L4c:
            java.lang.String r0 = "dev_teen_search_video_autoplay"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.teen.quality.QualityReporter"
            java.lang.String r3 = "com.ss.android.ugc.aweme.teen.quality.QualityReporter"
            java.lang.String r4 = "reportAutoPlaySession"
            java.lang.String r5 = "(Lcom/ss/android/ugc/aweme/teen/quality/SearchAutoPlaySession;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        L60:
            r3 = -1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1311290k7Q.LIZIZ(X.0k5F):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C1311310k7S r6) {
        /*
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Long r0 = r6.LIZIZ
            if (r0 == 0) goto L62
            long r1 = r0.longValue()
            java.lang.Long r0 = r6.LIZJ
            if (r0 == 0) goto L62
            long r3 = r0.longValue()
            long r3 = r3 - r1
        L16:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            int r1 = r6.LJ
            java.lang.String r0 = "status"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "duration"
            r2.appendParam(r0, r3)
            int r1 = r6.LJ
            r0 = 1
            if (r1 != r0) goto L39
            int r1 = r6.LJII
            java.lang.String r0 = "error_type"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r6.LJIIIIZZ
            java.lang.String r0 = "error_info"
            r2.appendParam(r0, r1)
        L39:
            int r1 = r6.LIZLLL
            java.lang.String r0 = "action_type"
            r2.appendParam(r0, r1)
            int r1 = r6.LJFF
            java.lang.String r0 = "target_type"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r6.LJI
            java.lang.String r0 = "target_id"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "dev_teen_interaction"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.teen.quality.QualityReporter"
            java.lang.String r3 = "com.ss.android.ugc.aweme.teen.quality.QualityReporter"
            java.lang.String r4 = "reportInteractiveSession"
            java.lang.String r5 = "(Lcom/ss/android/ugc/aweme/teen/quality/InteractiveQualitySession;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        L62:
            r3 = -1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1311290k7Q.LIZJ(X.0k7S):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1311270k7O r12) {
        /*
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.Long r0 = r12.LIZLLL
            r10 = -1
            if (r0 == 0) goto L5a
            long r1 = r0.longValue()
            java.lang.Long r0 = r12.LJ
            if (r0 == 0) goto L5a
            long r3 = r0.longValue()
            long r3 = r3 - r1
        L18:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.HashMap<java.lang.String, X.0k7P> r0 = r12.LJIIJ
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r9 = r0.iterator()
        L27:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r8 = r9.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r1 = r8.getValue()
            X.0k7P r1 = (X.C1311280k7P) r1
            long r6 = r1.LIZ
            int r0 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r0 == 0) goto L27
            long r1 = r1.LIZIZ
            int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r0 == 0) goto L27
            long r1 = r1 - r6
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            if (r0 == 0) goto L27
            java.lang.String r1 = r0.toString()
            if (r1 == 0) goto L27
            java.lang.Object r0 = r8.getKey()
            r5.put(r0, r1)
            goto L27
        L5a:
            r3 = -1
            goto L18
        L5d:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = r12.LIZIZ
            java.lang.String r0 = "scene"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r12.LIZJ
            java.lang.String r0 = "sub_scene"
            r2.appendParam(r0, r1)
            int r1 = r12.LJFF
            java.lang.String r0 = "status"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "duration"
            r2.appendParam(r0, r3)
            int r1 = r12.LJIIJJI
            java.lang.String r0 = "trigger_type"
            r2.appendParam(r0, r1)
            r2.appendParam(r5)
            int r1 = r12.LJFF
            r0 = 2
            if (r1 != r0) goto L98
            int r1 = r12.LJIIIIZZ
            java.lang.String r0 = "cancel_type"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r12.LJIIIZ
            java.lang.String r0 = "cancel_msg"
            r2.appendParam(r0, r1)
        L98:
            int r1 = r12.LJFF
            r0 = 1
            if (r1 != r0) goto Lab
            int r1 = r12.LJI
            java.lang.String r0 = "error_type"
            r2.appendParam(r0, r1)
            java.lang.String r1 = r12.LJII
            java.lang.String r0 = "error_info"
            r2.appendParam(r0, r1)
        Lab:
            java.lang.String r0 = "dev_teen_user_perceptible"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.teen.quality.QualityReporter"
            java.lang.String r3 = "com.ss.android.ugc.aweme.teen.quality.QualityReporter"
            java.lang.String r4 = "report"
            java.lang.String r5 = "(Lcom/ss/android/ugc/aweme/teen/quality/QualitySession;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1311290k7Q.LIZ(X.0k7O):void");
    }

    public static void LIZLLL(long j, Request request, SsResponse ssResponse, Throwable th, HashMap extraMap) {
        int i;
        Object objBody;
        Integer numValueOf;
        Object objBody2;
        String str;
        String reason;
        Response responseRaw;
        BaseResponse baseResponse;
        BaseResponse baseResponse2;
        String message;
        int iValueOf;
        String reason2;
        Response responseRaw2;
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        if (th != null) {
            boolean z = th instanceof ApiServerException;
            if (z) {
                message = ((ApiServerException) th).getErrorMsg();
            } else {
                message = th.getMessage();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("status", 1);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            if (z) {
                iValueOf = Integer.valueOf(((ApiException) th).getErrorCode());
            } else if (th instanceof JsonParseException) {
                iValueOf = 10001;
            } else {
                iValueOf = Integer.valueOf(BuildConfig.VERSION_CODE);
            }
            eventMapBuilderNewBuilder.appendParam("error_code", iValueOf);
            eventMapBuilderNewBuilder.appendParam("error_msg", message);
            eventMapBuilderNewBuilder.appendParam("url_path", request.getPath());
            eventMapBuilderNewBuilder.appendParam("access", NetworkStateManager.getInstance().getNetworkType().toString());
            if (ssResponse != null && (responseRaw2 = ssResponse.raw()) != null) {
                reason2 = responseRaw2.getReason();
            } else {
                reason2 = null;
            }
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, reason2);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) extraMap);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_teen_net_quality", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.quality.QualityReporter", "com.ss.android.ugc.aweme.teen.quality.QualityReporter", "reportNetworkQuality", "(JLcom/bytedance/retrofit2/client/Request;Lcom/bytedance/retrofit2/SsResponse;Ljava/lang/Throwable;Ljava/util/HashMap;)V", "0");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (ssResponse != null && ssResponse.isSuccessful()) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder2.appendParam("status", 1 ^ i);
        eventMapBuilderNewBuilder2.appendParam("duration", j);
        if (ssResponse != null) {
            objBody = ssResponse.body();
        } else {
            objBody = null;
        }
        if ((objBody instanceof BaseResponse) && (baseResponse2 = (BaseResponse) objBody) != null) {
            numValueOf = Integer.valueOf(baseResponse2.status_code);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder2.appendParam("error_code", numValueOf);
        if (ssResponse != null) {
            objBody2 = ssResponse.body();
        } else {
            objBody2 = null;
        }
        if ((objBody2 instanceof BaseResponse) && (baseResponse = (BaseResponse) objBody2) != null) {
            str = baseResponse.status_msg;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder2.appendParam("error_msg", str);
        eventMapBuilderNewBuilder2.appendParam("url_path", request.getPath());
        eventMapBuilderNewBuilder2.appendParam("access", NetworkStateManager.getInstance().getNetworkType().toString());
        if (ssResponse != null && (responseRaw = ssResponse.raw()) != null) {
            reason = responseRaw.getReason();
        } else {
            reason = null;
        }
        eventMapBuilderNewBuilder2.appendParam(MiPushMessage.KEY_EXTRA, reason);
        eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) extraMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_teen_net_quality", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.teen.quality.QualityReporter", "com.ss.android.ugc.aweme.teen.quality.QualityReporter", "reportNetworkQuality", "(JLcom/bytedance/retrofit2/client/Request;Lcom/bytedance/retrofit2/SsResponse;Ljava/lang/Throwable;Ljava/util/HashMap;)V", "0");
    }
}
