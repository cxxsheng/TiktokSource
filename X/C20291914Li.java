package X;

import Y.ACallableS33S0201000_40;
import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20291914Li {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(HangoutFeedRequestParam requestParam, Throwable th) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        RequestType realReqType = requestParam.getRealReqType();
        if (realReqType != null) {
            int i = C20291614Lf.LIZ[realReqType.ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
            } else {
                i2 = 0;
            }
            Task.callInBackground(new ACallableS33S0201000_40(i2, requestParam, th, 0));
        }
    }

    public static void LIZ(Throwable th, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        jSONObject.put("errorType", C1341360ktv.LIZJ(th));
        jSONObject2.put("error_msg", String.valueOf(th));
        Integer numLIZ = C1341360ktv.LIZ(th);
        if (numLIZ != null) {
            jSONObject2.put("error_code", numLIZ.intValue());
        }
    }

    public static void LIZIZ(HangoutFeedRequestParam.PullType pullType, int i, HangoutFeedRequestParam hangoutFeedRequestParam, Throwable th) throws JSONException {
        int i2;
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        if (pullType == HangoutFeedRequestParam.PullType.DETAIL_LOAD_MORE) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_type", i2);
        jSONObject.put("request_count", hangoutFeedRequestParam.getRequestCnt());
        jSONObject.put("enter_from", C1BKR.LIZIZ.getEventType());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", hangoutFeedRequestParam.getRequestDuration());
        jSONObject2.put("response_count", hangoutFeedRequestParam.getResponseCnt());
        JSONObject jSONObject3 = new JSONObject();
        if (i == 1) {
            LIZ(th, jSONObject, jSONObject3);
        }
        ApmAgent.monitorStatusAndEvent("hangout_response_result", i, jSONObject, jSONObject2, jSONObject3);
    }
}
