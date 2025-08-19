package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496190JRe extends AbstractC496180JRd {
    public final void reportLaunchAppEvent(String str) throws JSONException {
        EventReportService eventReportService = (EventReportService) this.LIZ.getService(EventReportService.class);
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getApiName());
            sb.append(":fail ");
            sb.append(str);
            jSONObject.put("error_msg", StringBuilderCache.release(sb));
        }
        eventReportService.reportEvent("micro_app_call_app_button_click", jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C496190JRe(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
