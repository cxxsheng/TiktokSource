package X;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.apm6.traffic.TrafficTransportService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0jTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286760jTr implements InterfaceC1287070jUM {
    public InterfaceC1286950jUA a;
    public boolean b;
    public final ServiceConnectionC1286880jU3 c = new ServiceConnection() { // from class: X.0jU3
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.a.a = null;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InterfaceC1286950jUA c1286890jU4;
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                C1286760jTr c1286760jTr = this.a;
                if (iBinder == null) {
                    c1286890jU4 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.apm6.traffic.ITrafficTransportInterface");
                    if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1286950jUA)) {
                        c1286890jU4 = (InterfaceC1286950jUA) iInterfaceQueryLocalInterface;
                    } else {
                        c1286890jU4 = new C1286890jU4(iBinder);
                    }
                }
                c1286760jTr.a = c1286890jU4;
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };

    @Override // X.InterfaceC1287070jUM
    public final void LJII(String str) {
        InterfaceC1286950jUA interfaceC1286950jUA = this.a;
        if (interfaceC1286950jUA != null) {
            try {
                interfaceC1286950jUA.LJII(str);
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.collector.SubProcessCollector", "stopMetric", "android/os/RemoteException", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1287070jUM
    public final void LIZIZ(C1286900jU5 c1286900jU5) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SubCollector updateConfig: ");
            sb.append(c1286900jU5.LIZIZ);
            C1284320jPv.LIZLLL("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        if (c1286900jU5.LIZIZ) {
            C1287080jUN.LIZ.start();
        }
    }

    @Override // X.InterfaceC1287070jUM
    public final void LIZ(boolean z, boolean z2) {
        if (this.b) {
            return;
        }
        this.b = true;
        C1283360jON.LIZ(InterfaceC1283850jPA.class);
        Application application = C1284350jPy.LIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(application, new Intent(application, (Class<?>) TrafficTransportService.class), this.c, 1);
    }

    @Override // X.InterfaceC1287070jUM
    public final void LJIILL(String str, boolean z) {
        InterfaceC1286950jUA interfaceC1286950jUA = this.a;
        if (interfaceC1286950jUA != null) {
            try {
                interfaceC1286950jUA.LJIILL(str, z);
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.collector.SubProcessCollector", "startMetric", "android/os/RemoteException", ProfileManager.VERSION);
            }
        }
    }
}
