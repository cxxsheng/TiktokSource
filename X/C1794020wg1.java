package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794020wg1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BdpAppContext appContext, String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IApiRuntime apiRuntime = ((CpApiService) appContext.getService(CpApiService.class)).getApiRuntime();
        JsRuntimeService jsRuntimeService = (JsRuntimeService) appContext.getService(JsRuntimeService.class);
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        C1794030wg2 c1794030wg2 = new C1794030wg2();
        c1794030wg2.LIZ.put("eventName", eventName);
        c1794030wg2.LIZ.put("data", jSONObject);
        jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onBulletContainerEvent", new BdpCpApiInvokeParam(c1794030wg2.LIZ)).build());
    }
}
