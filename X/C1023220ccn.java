package X;

import Y.ACallableS410S0100000_23;
import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.consumption.MonitorError;
import com.ss.android.ugc.aweme.feed.experiment.FeedContinuousErrorCheckExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedErrorMonitorExp;
import com.ss.android.ugc.aweme.feed.presenter.FeedApiErrorData;
import com.ss.android.ugc.aweme.feed.presenter.FeedErrorList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ccn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023220ccn {
    public static final FeedErrorList LIZ = new FeedErrorList(((Number) FeedErrorMonitorExp.LIZ.getValue()).intValue(), ((Number) FeedErrorMonitorExp.LIZIZ.getValue()).longValue());

    public static void LIZ(final int i, String errorType, int i2, final String statusMsg, String str, String str2, HashMap map, int i3) {
        final HashMap map2 = map;
        final String provider = str;
        String imprId = "";
        if ((i3 & 16) != 0) {
            provider = "";
        }
        if ((i3 & 32) == 0) {
            imprId = str2;
        }
        if ((i3 & 64) != 0) {
            map2 = null;
        }
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(imprId, "imprId");
        FeedApiErrorData feedApiErrorData = new FeedApiErrorData();
        feedApiErrorData.setImprId(imprId);
        feedApiErrorData.addErrorCode(i);
        feedApiErrorData.addErrorMsg(statusMsg);
        feedApiErrorData.setProvider(provider);
        feedApiErrorData.setCreateTime(System.currentTimeMillis());
        C1023210ccm c1023210ccm = new C1023210ccm(i, errorType, statusMsg, i2, provider, imprId, map2);
        if (((Boolean) FeedContinuousErrorCheckExp.LIZ.getValue()).booleanValue() && i != MonitorError.SUCCESS.getCode()) {
            Task.callInBackground(new ACallableS410S0100000_23(c1023210ccm, 14));
            LinkedList<Integer> linkedList = C1020870cZ0.LIZ;
            if (linkedList.size() == 0) {
                linkedList.add(Integer.valueOf(i));
            } else {
                if (C0G0D.LJI(linkedList.pollFirst()) == i) {
                    C1020870cZ0.LIZIZ++;
                } else {
                    C1020870cZ0.LIZIZ = 0;
                }
                linkedList.add(Integer.valueOf(i));
            }
            if (C1020870cZ0.LIZIZ > 3) {
                Task.callInBackground(new Callable() { // from class: X.01wz
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        int i4 = i;
                        String str3 = statusMsg;
                        String str4 = provider;
                        HashMap<String, String> map3 = map2;
                        jSONObject.put("error_code", i4);
                        jSONObject.put("status_msg", str3);
                        jSONObject.put("provider", str4);
                        jSONObject.put("extra_params", map3);
                        ApmAgent.monitorEvent("feed_continuous_error", jSONObject, null, null);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("error_code", i);
                        eventMapBuilderNewBuilder.appendParam("status_msg", statusMsg);
                        eventMapBuilderNewBuilder.appendParam("provider", provider);
                        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_continuous_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.ContinuousErrorCheck", "com.ss.android.ugc.aweme.feed.presenter.ContinuousErrorCheck$reportContinuousErrorEvent$1", "call", "()V", "0");
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        LIZ.add(feedApiErrorData);
        Task.callInBackground(new ACallableS410S0100000_23(c1023210ccm, 15));
        if (i != MonitorError.SUCCESS.getCode()) {
            C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch fail, statusCode=");
            sb.append(i);
            sb.append(",errorType=");
            sb.append(errorType);
            sb.append(",respStatusCode=");
            sb.append(i2);
            sb.append(",logId=");
            sb.append(imprId);
            sb.append(",provider=");
            sb.append(provider);
            c1240930iHw.e("FeedErrorMonitor", StringBuilderCache.release(sb), null);
            return;
        }
        String str3 = null;
        C1240930iHw c1240930iHw2 = C1240930iHw.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fetch success ,statusCode=");
        sb2.append(i);
        sb2.append(",respSize ");
        if (map2 != null) {
            str3 = (String) map2.get("resp_size");
        }
        sb2.append(str3);
        sb2.append(",logId=");
        sb2.append(imprId);
        sb2.append(",respStatusCode=");
        sb2.append(i2);
        sb2.append(",provider=");
        sb2.append(provider);
        c1240930iHw2.i("FeedErrorMonitor", StringBuilderCache.release(sb2));
    }
}
