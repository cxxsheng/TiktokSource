package X;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodResponseListener;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Bx2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2225651Bx2 extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        final String strOptString;
        final C2225671Bx4 c2225671Bx4 = new C2225671Bx4(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2225671Bx4.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C2225661Bx3 c2225661Bx3 = (C2225661Bx3) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final int andIncrement = C2225661Bx3.LIZIZ.getAndIncrement();
        String str = c2225671Bx4.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.method");
        JSONObject jSONObject = c2225671Bx4.LIZJ;
        if (jSONObject == null || (strOptString = jSONObject.optString("eventName", "")) == null) {
            strOptString = "";
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id: ");
        sb.append(andIncrement);
        sb.append(", method: ");
        sb.append(str);
        sb.append(", params: ");
        Object obj = c2225671Bx4.LIZJ;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("CallHostMethodApiHandler", objArr);
        HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) c2225661Bx3.LIZ.getService(HostMethodCtxService.class);
        if (!hostMethodCtxService.canInvokeHostMethod(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("id: ");
            sb2.append(andIncrement);
            sb2.append(", platform auth deny");
            BdpLogger.i("CallHostMethodApiHandler", StringBuilderCache.release(sb2));
            c2225661Bx3.callbackPlatformAuthDeny();
            String str2 = c2225671Bx4.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.method");
            c2225661Bx3.reportLiveOpenApiInvoke(str2, strOptString, 10101, "platform auth deny");
            return;
        }
        Activity currentActivity = hostMethodCtxService.getCurrentActivity();
        if (currentActivity == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("id: ");
            sb3.append(andIncrement);
            sb3.append(", activity is null");
            BdpLogger.i("CallHostMethodApiHandler", StringBuilderCache.release(sb3));
            c2225661Bx3.callbackInternalError("activity is null");
            String str3 = c2225671Bx4.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str3, "paramParser.method");
            c2225661Bx3.reportLiveOpenApiInvoke(str3, strOptString, 10401, "activity is null");
            return;
        }
        JSONObject jSONObject2 = c2225671Bx4.LIZJ;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        jSONObject2.put("__event_id", andIncrement);
        String str4 = c2225671Bx4.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.method");
        hostMethodCtxService.callHostMethodAsync(currentActivity, str4, jSONObject2, new HostMethodResponseListener() { // from class: X.1Bx1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:27:0x016b  */
            @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodResponseListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResponse(com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult r16) {
                /*
                    Method dump skipped, instructions count: 580
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2225641Bx1.onResponse(com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult):void");
            }
        });
    }

    public AbstractC2225651Bx2(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
