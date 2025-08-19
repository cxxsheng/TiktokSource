package X;

import Y.AObjectS321S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livesdk.HostAppWrapper;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.0ofK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486070ofK implements C04QB {
    public final InterfaceC1486080ofL LIZ;
    public UserCenter LIZIZ;
    public C1419060mvF LIZJ;
    public HostAppWrapper LIZLLL;

    public final IHostAction LIZ() {
        return this.LIZ.action();
    }

    public final IHostContext LIZIZ() {
        return this.LIZ.appContext();
    }

    public final InterfaceC940870aTy LIZLLL() {
        return this.LIZ.config();
    }

    public final InterfaceC1604770rkm LJ() {
        return this.LIZ.LJJII();
    }

    public final IHostLog LJI() {
        return this.LIZ.log();
    }

    public final IHostPerformanceHelper LJII() {
        return this.LIZ.LIZ();
    }

    public final IHostVerify LJIIIZ() {
        return this.LIZ.LJIIIIZZ();
    }

    public final IHostCommerceServiceLive LIZJ() {
        return (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
    }

    public final InterfaceC1485280oe3 LJIIIIZZ() {
        AwemePaasTargetUtilsKt.call(new AObjectS321S0100000_30(this, 4));
        return this.LIZIZ;
    }

    public final IHostApp LJFF() {
        if (this.LIZLLL == null) {
            this.LIZLLL = new HostAppWrapper(this.LIZ.LJ());
        }
        return this.LIZLLL;
    }

    public C1486070ofK(InterfaceC1486080ofL interfaceC1486080ofL) {
        this.LIZ = interfaceC1486080ofL;
        if (this.LIZLLL == null) {
            this.LIZLLL = new HostAppWrapper(interfaceC1486080ofL.LJ());
        }
        if (interfaceC1486080ofL.action() == null) {
            ALogger.i("ttlive_init", "HostServiceWrapperImpl: hostService.action is null");
        } else {
            ServiceManager.registerService(IHostAction.class, interfaceC1486080ofL.action());
        }
    }
}
