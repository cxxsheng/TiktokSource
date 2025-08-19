package X;

import Y.ARunnableS385S0100000_49;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.dist.handoff.sdk.HandoffSession;
import com.xiaomi.dist.handoff.sdk.callback.HandoffCallback;
import ho.d;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/* renamed from: X.1Djx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268501Djx {
    public final TransmitHandler LIZ;
    public final C1C7Y LIZIZ;
    public final HandoffSession LJFF;
    public volatile InterfaceC2268431Djq LJIIIZ;
    public CountDownLatch LJIIJJI;
    public HandoffCallback LJIIL;
    public View LJIILIIL;
    public BinderC2221091Bpg LIZJ = new BinderC2221091Bpg(null);
    public final C2268471Dju LIZLLL = new C2268471Dju(this);
    public final ViewOnLayoutChangeListenerC2268541Dk1 LJ = new ViewOnLayoutChangeListenerC2268541Dk1(this);
    public final ServiceConnectionC2268511Djy LJI = new ServiceConnectionC2268511Djy(this);
    public int LJII = 0;
    public boolean LJIIIIZZ = true;
    public boolean LJIIJ = false;

    public final void LIZLLL(final Consumer consumer, final C2268571Dk4 c2268571Dk4) {
        this.LIZ.post(new Runnable() { // from class: X.1Djz
            @Override // java.lang.Runnable
            public final void run() {
                C2268501Djx c2268501Djx = this.a;
                Consumer consumer2 = c2268571Dk4;
                Consumer consumer3 = consumer;
                c2268501Djx.getClass();
                try {
                    InterfaceC2268431Djq interfaceC2268431Djq = c2268501Djx.LJIIIZ;
                    if (interfaceC2268431Djq == null || !interfaceC2268431Djq.asBinder().isBinderAlive()) {
                        C2215191BgA.LIZIZ("HH", "unbind Handoff Service", null);
                        try {
                            c2268501Djx.LJFF.a.unbindService(c2268501Djx.LJI);
                        } catch (Throwable unused) {
                        }
                        c2268501Djx.LJ();
                    }
                    InterfaceC2268431Djq interfaceC2268431Djq2 = c2268501Djx.LJIIIZ;
                    if (interfaceC2268431Djq2 == null) {
                        C2215191BgA.LIZ("HH");
                        if (consumer2 != null) {
                            consumer2.accept(null);
                            return;
                        }
                        return;
                    }
                    if (consumer3 != null) {
                        consumer3.accept(interfaceC2268431Djq2);
                    }
                } catch (Throwable unused2) {
                }
            }
        });
    }

    public final void LJFF() {
        C2215191BgA.LIZJ("HH", "cancel", null);
        View view = this.LJIILIIL;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.LJ);
            this.LJIILIIL = null;
        }
        this.LJFF.a.unregisterActivityLifecycleCallbacks(this.LIZLLL);
        QmiHandler.removeCallbacksAndMessages2(this.LIZ, null);
        this.LJIIJ = false;
        try {
            ThreadMethodProxy.getLooperThread(this.LIZ.getLooper()).interrupt();
        } catch (Throwable unused) {
        }
        this.LIZ.post(new Runnable() { // from class: X.1Dk0
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [X.1Dk4] */
            @Override // java.lang.Runnable
            public final void run() {
                C2268501Djx c2268501Djx = this.a;
                c2268501Djx.getClass();
                if (Thread.interrupted()) {
                    C2215191BgA.LIZIZ("HH", "clear interrupted state", null);
                }
                if (c2268501Djx.LJII > 0) {
                    c2268501Djx.LIZLLL(null, new Consumer() { // from class: X.1Dk4
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                        }
                    });
                }
                c2268501Djx.LIZ.post(new ARunnableS385S0100000_49(c2268501Djx, 13));
            }
        });
    }

    public final void LJ() {
        TimeUnit timeUnit;
        InterfaceC2268431Djq interfaceC2268431Djq;
        C2215191BgA.LIZIZ("HH", "bind Handoff Service", null);
        boolean z = !TextUtils.isEmpty(C1C7Z.LIZ(this.LJFF.a));
        C2215191BgA.LIZJ("HU", "isSupported=%s", Boolean.valueOf(z));
        if (!z) {
            return;
        }
        String strLIZ = C1C7Z.LIZ(this.LJFF.a);
        if (TextUtils.isEmpty(strLIZ)) {
            strLIZ = null;
        } else {
            C2215191BgA.LIZJ("HU", "get ho service pkg name= %s", strLIZ);
        }
        if (TextUtils.isEmpty(strLIZ)) {
            return;
        }
        this.LJIIJJI = new CountDownLatch(1);
        int i = 3;
        while (!Thread.interrupted()) {
            try {
                C2215191BgA.LIZJ("HH", "start bind ho service", null);
                timeUnit = TimeUnit.SECONDS;
                Thread.sleep(timeUnit.toMillis((3 - i) * 2));
                interfaceC2268431Djq = this.LJIIIZ;
            } catch (InterruptedException unused) {
                return;
            } catch (Throwable unused2) {
            }
            if (interfaceC2268431Djq != null && interfaceC2268431Djq.asBinder().isBinderAlive()) {
                C2215191BgA.LIZJ("HH", "bind ho service, already bind", null);
                return;
            }
            Activity activity = this.LJFF.a;
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.dist.intent.action.APP_HANDOFF");
            intent.setPackage(strLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(activity, intent, this.LJI, 1);
            if (this.LJIIJJI.await(2L, timeUnit)) {
                continue;
            } else {
                i--;
                if (i < 0) {
                    return;
                }
            }
        }
    }

    public final void LIZIZ(InterfaceC2268431Djq interfaceC2268431Djq) {
        try {
            int i = this.LJII;
            C2215191BgA.LIZJ("HH", "call cancelHandoffSession, sessionId %s", Integer.valueOf(i));
            if (i > 0 && interfaceC2268431Djq != null) {
                interfaceC2268431Djq.a(i);
                C2215191BgA.LIZJ("HH", "call cancelHandoffSession done", null);
            }
        } catch (Throwable unused) {
        }
        this.LJII = 0;
    }

    public C2268501Djx(HandoffSession handoffSession) {
        this.LJFF = handoffSession;
        this.LIZIZ = new C1C7Y(handoffSession);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ho_dispatcher");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "c_<init>_a");
        this.LIZ = transmitHandler;
        LIZLLL(null, null);
    }

    public static void LIZ(C2268501Djx c2268501Djx, InterfaceC2268431Djq interfaceC2268431Djq, boolean z) {
        c2268501Djx.LIZJ(interfaceC2268431Djq, z, c2268501Djx.LJFF.a.getIntent().getIntExtra("com.xiaomi.dist.intent.extra.REF_TAG", 0));
    }

    public final void LIZJ(InterfaceC2268431Djq interfaceC2268431Djq, boolean z, int i) {
        try {
            C2215191BgA.LIZJ("HH", "handleUpdateSessionActive, active=%s, refTag=%s", Boolean.valueOf(z), Integer.valueOf(i));
            if (this.LJII <= 0) {
                C2215191BgA.LIZJ("HH", "publish handoff session", null);
                Activity activity = this.LJFF.a;
                d dVar = new d(activity.getClass().getName().hashCode(), activity.getTaskId(), activity.getClass().getName(), activity.getPackageName());
                C2215191BgA.LIZIZ("HH", "getSessionInfo, info=%s", dVar);
                this.LJII = interfaceC2268431Djq.LJJIL(dVar, this.LIZIZ, this.LIZJ, i);
            }
            interfaceC2268431Djq.a(this.LJII, !z ? 1 : 0, i);
        } catch (Throwable unused) {
        }
    }
}
