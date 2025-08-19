package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.c2feed.helper.C2MonitorError;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Lk9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555740Lk9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1BH6 requestParams, SsResponse ssResponse) {
        FeedItemList feedItemList;
        boolean z;
        String imprId;
        String imprId2;
        String imprId3;
        LogPbBean logPb;
        String imprId4;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        if (ssResponse != null) {
            feedItemList = (FeedItemList) ssResponse.body();
        } else {
            feedItemList = null;
        }
        int i = requestParams.u;
        if (Intrinsics.areEqual(requestParams.f4601t, Boolean.TRUE)) {
            i = 2;
        }
        if (feedItemList != null && feedItemList.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (!z) {
            C2MonitorError c2MonitorError = C2MonitorError.STATUS_ERROR;
            int code = c2MonitorError.getCode();
            String message = c2MonitorError.getMessage();
            if (feedItemList != null && (logPb = feedItemList.getLogPb()) != null && (imprId4 = logPb.getImprId()) != null) {
                str = imprId4;
            }
            ApmAgent.monitorEvent("fall_feed_success_monitor", LIZIZ(1, code, i, c2MonitorError.getErrorType(), message, str), null, null);
            return;
        }
        if (feedItemList.getHasMore() == 0) {
            C2MonitorError c2MonitorError2 = C2MonitorError.HASMORE_IS_ZERO;
            int code2 = c2MonitorError2.getCode();
            String message2 = c2MonitorError2.getMessage();
            LogPbBean logPb2 = feedItemList.getLogPb();
            if (logPb2 != null && (imprId3 = logPb2.getImprId()) != null) {
                str = imprId3;
            }
            ApmAgent.monitorEvent("fall_feed_success_monitor", LIZIZ(1, code2, i, c2MonitorError2.getErrorType(), message2, str), null, null);
            return;
        }
        List<Aweme> items = feedItemList.getItems();
        if (items != null && !items.isEmpty()) {
            C2MonitorError c2MonitorError3 = C2MonitorError.SUCCESS;
            int code3 = c2MonitorError3.getCode();
            String message3 = c2MonitorError3.getMessage();
            LogPbBean logPb3 = feedItemList.getLogPb();
            if (logPb3 != null && (imprId2 = logPb3.getImprId()) != null) {
                str = imprId2;
            }
            ApmAgent.monitorEvent("fall_feed_success_monitor", LIZIZ(0, code3, i, c2MonitorError3.getErrorType(), message3, str), null, null);
            return;
        }
        C2MonitorError c2MonitorError4 = C2MonitorError.RESPONSE_IS_EMPTY;
        int code4 = c2MonitorError4.getCode();
        String message4 = c2MonitorError4.getMessage();
        LogPbBean logPb4 = feedItemList.getLogPb();
        if (logPb4 != null && (imprId = logPb4.getImprId()) != null) {
            str = imprId;
        }
        ApmAgent.monitorEvent("fall_feed_success_monitor", LIZIZ(1, code4, i, c2MonitorError4.getErrorType(), message4, str), null, null);
    }

    public static JSONObject LIZIZ(int i, int i2, int i3, int i4, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        jSONObject.put("error_code", i2);
        jSONObject.put("error_desc", str);
        jSONObject.put("logid", str2);
        jSONObject.put("enter_from", i3);
        jSONObject.put(PushMessageHelper.ERROR_TYPE, i4);
        return jSONObject;
    }
}
