package Y;

import X.C19922212qP;
import X.C1BKR;
import X.C20291914Li;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ACallableS33S0201000_40 implements Callable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS33S0201000_40 r10) {
        /*
            java.lang.Object r4 = r10.l0
            X.12qP r4 = (X.C19922212qP) r4
            java.lang.Object r3 = r10.l1
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r6 = r10.i2
            r2 = 2
            r1 = 1
            if (r3 == 0) goto L30
            r4.getClass()
            int r0 = r3.length
            if (r0 < r2) goto L30
            r0 = r3[r1]
            java.lang.String r5 = r0.toString()
        L1a:
            java.lang.Boolean r0 = r4.g
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2e
            r10 = 2
        L23:
            r7 = 30
            int r8 = r4.e
            int r9 = r4.f
            com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse r0 = com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi.getLandingPageSearchMiniAppList(r5, r6, r7, r8, r9, r10)
            return r0
        L2e:
            r10 = 1
            goto L23
        L30:
            java.lang.String r5 = ""
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS33S0201000_40.call$2(Y.ACallableS33S0201000_40):java.lang.Object");
    }

    public static final Object call$1(ACallableS33S0201000_40 aCallableS33S0201000_40) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        HangoutFeedRequestParam hangoutFeedRequestParam = (HangoutFeedRequestParam) aCallableS33S0201000_40.l1;
        jSONObject.put("request_type", 5);
        jSONObject.put("is_cold_refresh", 0);
        jSONObject.put("request_count", hangoutFeedRequestParam.getRequestCnt());
        jSONObject.put("enter_from", C1BKR.LIZIZ.getEventType());
        JSONObject jSONObject2 = new JSONObject();
        HangoutFeedRequestParam hangoutFeedRequestParam2 = (HangoutFeedRequestParam) aCallableS33S0201000_40.l1;
        jSONObject2.put("duration", hangoutFeedRequestParam2.getRequestDuration());
        jSONObject2.put("response_count", hangoutFeedRequestParam2.getResponseCnt());
        JSONObject jSONObject3 = new JSONObject();
        if (aCallableS33S0201000_40.i2 == 1) {
            C20291914Li.LIZ((Throwable) aCallableS33S0201000_40.l0, jSONObject, jSONObject3);
        }
        ApmAgent.monitorStatusAndEvent("hangout_response_result", aCallableS33S0201000_40.i2, jSONObject, jSONObject2, jSONObject3);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS33S0201000_40 aCallableS33S0201000_40) throws JSONException {
        int i;
        int i2 = aCallableS33S0201000_40.i2;
        HangoutFeedRequestParam hangoutFeedRequestParam = (HangoutFeedRequestParam) aCallableS33S0201000_40.l0;
        Throwable th = (Throwable) aCallableS33S0201000_40.l1;
        if (th == null) {
            i = 0;
        } else {
            i = 1;
        }
        boolean zAreEqual = Intrinsics.areEqual(hangoutFeedRequestParam.isInitialReq(), Boolean.TRUE);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_type", i2);
        jSONObject.put("is_cold_refresh", zAreEqual ? 1 : 0);
        jSONObject.put("request_count", hangoutFeedRequestParam.getRequestCnt());
        C1BKR c1bkr = C1BKR.LIZIZ;
        jSONObject.put("enter_from", c1bkr.getEventType());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", hangoutFeedRequestParam.getRequestDuration());
        jSONObject2.put("response_count", hangoutFeedRequestParam.getResponseCnt());
        JSONObject jSONObject3 = new JSONObject();
        C20291914Li.LIZ(th, jSONObject, jSONObject3);
        ApmAgent.monitorStatusAndEvent("hangout_response_result", i, jSONObject, jSONObject2, jSONObject3);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("request_type", i2);
        eventMapBuilderNewBuilder.appendParam("is_cold_refresh", zAreEqual ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("request_count", hangoutFeedRequestParam.getRequestCnt());
        eventMapBuilderNewBuilder.appendParam("enter_from", c1bkr.getEventType());
        eventMapBuilderNewBuilder.appendParam("duration", hangoutFeedRequestParam.getRequestDuration());
        eventMapBuilderNewBuilder.appendParam("response_count", hangoutFeedRequestParam.getResponseCnt());
        eventMapBuilderNewBuilder.appendParam("error_code", jSONObject3.optInt("error_code", i));
        eventMapBuilderNewBuilder.appendParam("error_msg", jSONObject3.optString("error_msg"));
        eventMapBuilderNewBuilder.appendParam("errorType", jSONObject.optString("errorType"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_response_result", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMonitor", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMonitor", "monitorOutRequestResult", "(ILcom/bytedance/ies/ugc/aweme/hangout/feed/api/HangoutFeedRequestParam;ILjava/lang/Throwable;)V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS33S0201000_40(C19922212qP c19922212qP, Object[] objArr, int i, int i2) {
        this.$t = i2;
        this.l0 = c19922212qP;
        this.l1 = objArr;
        this.i2 = i;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS33S0201000_40(int r2, com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam r3, java.lang.Throwable r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            if (r5 == 0) goto Lf
            r0 = r1
            r0.i2 = r2
            r0.l0 = r4
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.i2 = r2
            r0.l0 = r3
            r0.l1 = r4
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS33S0201000_40.<init>(int, com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam, java.lang.Throwable, int):void");
    }
}
