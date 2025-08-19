package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C0V, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C0V extends C1C0U {
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1C0V(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.1C0U
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C1C0T c1c0t = new C1C0T(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c1c0t.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                C1C0V c1c0v = (C1C0V) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                EventReportService eventReportService = (EventReportService) c1c0v.LIZ.getService(EventReportService.class);
                Long l = c1c0t.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(l, "paramParser.value");
                long jLongValue = l.longValue();
                Long l2 = c1c0t.LJ;
                Intrinsics.checkNotNullExpressionValue(l2, "paramParser.ext_value");
                long jLongValue2 = l2.longValue();
                JSONObject jSONObject = c1c0t.LJFF;
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(c1c0v.LIZIZ, "tag", c1c0t.LIZIZ, "label", c1c0t.LIZJ, "value", Long.valueOf(jLongValue), "ext_value", Long.valueOf(jLongValue2), "ext_json", jSONObject);
                }
                String str = c1c0t.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str, "paramParser.tag");
                String str2 = c1c0t.LIZJ;
                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.label");
                eventReportService.sendLogV1("umeng", str, str2, jLongValue, jLongValue2, jSONObject);
                c1c0v.callbackOk();
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.LIZ = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "SendUmengEventV1ApiHandler";
    }
}
