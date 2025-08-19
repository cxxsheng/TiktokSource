package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.tt.miniapp.event.Event;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC492490JCy extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C0JD0 c0jd0 = new C0JD0(apiInvokeInfo);
        C492480JCx c492480JCx = (C492480JCx) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        c492480JCx.LIZIZ = TimeMeter.currentMillis();
        Event.Builder builder = Event.builder("mp_login", c492480JCx.LIZ, null, null);
        builder.kv("force", c0jd0.LIZ);
        builder.flush();
        if (!NetUtil.isNetworkAvailable(c492480JCx.LIZ.getApplicationContext())) {
            c492480JCx.callbackData(c492480JCx.buildCommonError(BaseOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_NETWORK_DISABLED, null)));
            return;
        }
        Boolean bool = c0jd0.LIZ;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.force");
        if (c492480JCx.requestLoginMiniAppPlatform(bool.booleanValue(), null)) {
            return;
        }
        ((ExitReasonService) c492480JCx.LIZ.getService(ExitReasonService.class)).setExitReason(ExitReason.API, c492480JCx.getApiName());
        ((HostService) c492480JCx.LIZ.getService(HostService.class)).loginHostApp(new C492500JCz(c492480JCx, true));
    }

    public AbstractC492490JCy(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
