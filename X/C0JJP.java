package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.im.ImService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JJP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JJP extends C0JJQ implements HostService.HostAppLoginListener {
    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public final void onLoginUnSupport() {
        callbackLoginFailed();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public final void onLoginWhenBackground() {
        callbackLoginFailed();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public final void onLoginFail(String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        callbackLoginFailed();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public final void onLoginSuccess(BdpUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        if (!((ImService) this.LIZ.getService(ImService.class)).joinChatGroup(new C0JJR(this))) {
            callbackFeatureNotSupport();
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        HostService hostService = (HostService) this.LIZ.getService(HostService.class);
        if (!((HostInfoService) this.LIZ.getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
            ((ExitReasonService) this.LIZ.getService(ExitReasonService.class)).setExitReason(ExitReason.API, getApiName());
            hostService.loginHostApp(this);
        } else {
            if (((ImService) this.LIZ.getService(ImService.class)).joinChatGroup(new C0JJR(this))) {
                return;
            }
            callbackFeatureNotSupport();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JJP(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
