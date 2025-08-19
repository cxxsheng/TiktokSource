package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0ICg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466830ICg<SERVICE, RESULT> {
    public final CountDownLatch LIZ = new CountDownLatch(1);
    public final Intent LIZIZ;
    public final InterfaceC466880ICl<SERVICE, RESULT> LIZJ;
    public final Context LIZLLL;

    public final RESULT LIZ() {
        C466830ICg<SERVICE, RESULT>.a aVar;
        try {
            aVar = new a(this.LIZ, this.LIZJ);
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.LIZLLL, this.LIZIZ, aVar, 1)) {
                this.LIZ.await();
                try {
                    return this.LIZJ.LIZIZ(aVar.c);
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.bdinstall.oaid.ServiceBlockBinder", "blockFetchResult", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return null;
                    } finally {
                        LIZIZ(aVar);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            aVar = null;
        }
        return null;
    }

    public final void LIZIZ(C466830ICg<SERVICE, RESULT>.a aVar) {
        if (aVar != null) {
            try {
                this.LIZLLL.unbindService(aVar);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdinstall.oaid.ServiceBlockBinder", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    /* renamed from: X.0ICg$a */
    public class a implements ServiceConnection {
        public AsyncContext _async_context;
        public final CountDownLatch a;
        public final InterfaceC466880ICl<SERVICE, RESULT> b;
        public SERVICE c;

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C0I9Q.LIZ("Oaid#ServiceBlockBinder#onServiceDisconnected" + componentName);
            try {
                this.a.countDown();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.oaid.ServiceBlockBinder$Conn", "onServiceDisconnected", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public a(CountDownLatch countDownLatch, InterfaceC466880ICl interfaceC466880ICl) {
            this.a = countDownLatch;
            this.b = interfaceC466880ICl;
        }

        public final void LIZ(ComponentName componentName, IBinder iBinder) {
            C0I9Q.LIZ("Oaid#ServiceBlockBinder#onServiceConnected " + componentName);
            try {
                try {
                    this.c = this.b.LIZ(iBinder);
                    this.a.countDown();
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.bdinstall.oaid.ServiceBlockBinder$Conn", "com_bytedance_bdinstall_oaid_ServiceBlockBinder$Conn_fork_by_transmit_onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        C0I9Q.LIZ("Oaid#ServiceBlockBinder#onServiceConnected #Throwable " + th);
                        this.a.countDown();
                    } catch (Throwable th2) {
                        try {
                            this.a.countDown();
                            throw th2;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bdinstall.oaid.ServiceBlockBinder$Conn", "com_bytedance_bdinstall_oaid_ServiceBlockBinder$Conn_fork_by_transmit_onServiceConnected", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            throw th2;
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bdinstall.oaid.ServiceBlockBinder$Conn", "com_bytedance_bdinstall_oaid_ServiceBlockBinder$Conn_fork_by_transmit_onServiceConnected", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    public C466830ICg(Context context, Intent intent, InterfaceC466880ICl<SERVICE, RESULT> interfaceC466880ICl) {
        this.LIZLLL = context;
        this.LIZIZ = intent;
        this.LIZJ = interfaceC466880ICl;
    }
}
