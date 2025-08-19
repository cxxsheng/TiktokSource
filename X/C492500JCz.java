package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492500JCz implements HostService.HostAppLoginListener {
    public final /* synthetic */ C492480JCx LIZ;
    public final /* synthetic */ boolean LIZIZ;

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public final void onLoginUnSupport() {
        this.LIZ.callbackFeatureNotSupport();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public final void onLoginWhenBackground() {
        this.LIZ.callbackAppInBackground();
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public final void onLoginSuccess(BdpUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.LIZ.requestLoginMiniAppPlatform(this.LIZIZ, userInfo);
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
    public final void onLoginFail(String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        C492480JCx c492480JCx = this.LIZ;
        c492480JCx.callbackData(ApiCallbackData.Builder.createFail(c492480JCx.getApiName(), "host login fail", 21100, 1, "U").build());
    }

    public C492500JCz(C492480JCx c492480JCx, boolean z) {
        this.LIZ = c492480JCx;
        this.LIZIZ = z;
    }
}
