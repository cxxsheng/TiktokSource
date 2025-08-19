package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0NHr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595640NHr implements InterfaceC589320MxD {
    public final Context a;
    public final long b;

    @Override // X.InterfaceC589320MxD
    public final int E() {
        return 4;
    }

    @Override // X.InterfaceC589320MxD
    public final int LLLLILI() {
        return 1;
    }

    @Override // X.InterfaceC589320MxD
    public final boolean isAsync() {
        return false;
    }

    @Override // X.InterfaceC589320MxD
    public final void run() {
        BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(IWebKitService.class);
        if (this.a != null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AnnieXWebPreloadTaskV2_run");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0NHt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IWebPreCreateService iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(IWebPreCreateService.class);
                    if (iWebPreCreateService != null) {
                        iWebPreCreateService.LJI(this.a.a);
                    }
                }
            }, this.b);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC589320MxD interfaceC589320MxD) {
        return C589330MxE.LIZ(this, interfaceC589320MxD);
    }

    public C595640NHr(Context context, long j) {
        this.a = context;
        this.b = j;
    }
}
