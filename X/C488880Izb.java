package X;

import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.minigame.merge.miniapp.business.host.HostRelatedServiceImpl;
import com.minigame.merge.miniapp.customer.service.CustomerServiceManager;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Izb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488880Izb implements InterfaceC487020Iwb, InterfaceC476630Ifq {
    public final /* synthetic */ HostRelatedServiceImpl LIZ;

    @Override // X.InterfaceC476630Ifq
    public final void LIZ() {
        AppBrandLogger.d(this.LIZ.getOpenCustomerServiceTAG(), "OpenCustomerServiceSuccess");
        this.LIZ.getOpenCustomerServiceListener().onSuccess();
    }

    @Override // X.InterfaceC487020Iwb
    public final void onLoginUnSupport() {
        AppBrandLogger.d(this.LIZ.getOpenCustomerServiceTAG(), "onLoginUnSupport");
        this.LIZ.getOpenCustomerServiceListener().onLoginUnSupport();
    }

    @Override // X.InterfaceC487020Iwb
    public final void onLoginWhenBackground() {
        AppBrandLogger.d(this.LIZ.getOpenCustomerServiceTAG(), "onLoginWhenBackground");
        this.LIZ.getOpenCustomerServiceListener().onLoginWhenBackground();
    }

    public C488880Izb(HostRelatedServiceImpl hostRelatedServiceImpl) {
        this.LIZ = hostRelatedServiceImpl;
    }

    @Override // X.InterfaceC476630Ifq
    public final void LIZIZ(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        AppBrandLogger.d(this.LIZ.getOpenCustomerServiceTAG(), "OpenCustomerServiceFail");
        this.LIZ.getOpenCustomerServiceListener().onFailure(error);
    }

    @Override // X.InterfaceC487020Iwb
    public final void onLoginFail(String str) {
        AppBrandLogger.d(this.LIZ.getOpenCustomerServiceTAG(), "onLoginFail");
        this.LIZ.getOpenCustomerServiceListener().onLoginFail();
    }

    @Override // X.InterfaceC487020Iwb
    public final void onLoginSuccess(BdpUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        ((CustomerServiceManager) this.LIZ.getAppContext().getService(CustomerServiceManager.class)).openCustomerService(this);
    }

    @Override // X.InterfaceC487020Iwb
    public final void onTriggerHostClientLogin(String str) {
        HostRelatedServiceImpl hostRelatedServiceImpl = this.LIZ;
        hostRelatedServiceImpl.mTriggeredHostClientLogin = true;
        AppBrandLogger.d(hostRelatedServiceImpl.getOpenCustomerServiceTAG(), "onTriggerHostClientLogin");
    }
}
