package X;

import com.bytedance.bdp.app.miniapp.se.business.host.HostRelatedServiceImpl;
import com.bytedance.bdp.app.miniapp.se.customer.service.CustomerServiceManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488790IzS implements InterfaceC487050Iwe, InterfaceC476850IgC {
    public final /* synthetic */ HostRelatedServiceImpl LIZ;

    @Override // X.InterfaceC476850IgC
    public final void LIZ() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.LIZ.getOpenCustomerServiceTAG(), "OpenCustomerServiceSuccess");
        }
        this.LIZ.getOpenCustomerServiceListener().onSuccess();
    }

    @Override // X.InterfaceC487050Iwe
    public final void LIZJ() {
        HostRelatedServiceImpl hostRelatedServiceImpl = this.LIZ;
        hostRelatedServiceImpl.mTriggeredHostClientLogin = true;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(hostRelatedServiceImpl.getOpenCustomerServiceTAG(), "onTriggerHostClientLogin");
        }
    }

    @Override // X.InterfaceC487050Iwe
    public final void onLoginUnSupport() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.LIZ.getOpenCustomerServiceTAG(), "onLoginUnSupport");
        }
        this.LIZ.getOpenCustomerServiceListener().onLoginUnSupport();
    }

    @Override // X.InterfaceC487050Iwe
    public final void onLoginWhenBackground() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.LIZ.getOpenCustomerServiceTAG(), "onLoginWhenBackground");
        }
        this.LIZ.getOpenCustomerServiceListener().onLoginWhenBackground();
    }

    public C488790IzS(HostRelatedServiceImpl hostRelatedServiceImpl) {
        this.LIZ = hostRelatedServiceImpl;
    }

    @Override // X.InterfaceC487050Iwe
    public final void onLoginFail(String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.LIZ.getOpenCustomerServiceTAG(), "onLoginFail");
        }
        this.LIZ.getOpenCustomerServiceListener().onLoginFail();
    }

    @Override // X.InterfaceC487050Iwe
    public final void onLoginSuccess(BdpUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        ((CustomerServiceManager) this.LIZ.getAppContext().getService(CustomerServiceManager.class)).openCustomerService(this);
    }

    @Override // X.InterfaceC476850IgC
    public final void LIZIZ(int i, String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.LIZ.getOpenCustomerServiceTAG(), "OpenCustomerServiceFail");
        }
        InterfaceC488820IzV openCustomerServiceListener = this.LIZ.getOpenCustomerServiceListener();
        if (str == null) {
            str = "";
        }
        openCustomerServiceListener.onFailure(i, str);
    }
}
