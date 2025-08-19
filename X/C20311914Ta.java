package X;

import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.14Ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20311914Ta implements OnDataUpdateListener, InterfaceC20312414Tf, ByteXGenericLifecycleObserver {
    public final Context a;
    public final C20336114ay c;
    public final Configuration d;
    public volatile InterfaceC20329814Zx e;
    public volatile InterfaceC20312114Tc f;
    public boolean g;
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final C14TY j = new Runnable() { // from class: X.14TY
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC20329814Zx interfaceC20329814ZxLIZIZ = C20328114Zg.LIZJ(this.a.a).LIZIZ();
            C20328114Zg c20328114ZgLIZJ = C20328114Zg.LIZJ(this.a.a);
            C20311914Ta c20311914Ta = this.a;
            synchronized (c20328114ZgLIZJ.d) {
                ((ArrayList) c20328114ZgLIZJ.d).add(c20311914Ta);
            }
            this.a.LIZ(interfaceC20329814ZxLIZIZ);
        }
    };
    public final C14T4 b = new C14T7<Handler>() { // from class: X.14T4
        @Override // X.C14T7
        public final Handler LIZ(Object[] objArr) {
            TransmitHandler transmitHandler = new TransmitHandler(((C14T0) C0HKM.LIZ(C14T0.class)).get());
            QmiHandler.setName2(transmitHandler, "CompensatorImplV4$1_create");
            return transmitHandler;
        }
    };

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onAppBackground();
        } else if (event == Lifecycle.Event.ON_START) {
            onAppForeground();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private void onAppBackground() {
        C20332614aP.LIZJ("[CompensatorV4] startCompensate ON_STOP");
        LIZIZ(new Object[0]).post(new Runnable() { // from class: X.14Td
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.g = false;
            }
        });
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onAppForeground() {
        C20332614aP.LIZJ("[CompensatorV4] startCompensate ON_START");
        LIZIZ(new Object[0]).post(new Runnable() { // from class: X.14Te
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.g = true;
            }
        });
    }

    @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
    public final void onDataUpdate(ISyncClient.Data data) {
        final InterfaceC20329814Zx interfaceC20329814ZxLIZIZ = C20328114Zg.LIZJ(this.a).LIZIZ();
        LIZIZ(new Object[0]).post(new Runnable() { // from class: X.14TZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LIZ(interfaceC20329814ZxLIZIZ);
            }
        });
    }

    public final void LIZ(InterfaceC20329814Zx interfaceC20329814Zx) {
        InterfaceC20312114Tc c20336514b2;
        InterfaceC20312114Tc c20336514b22;
        if (interfaceC20329814Zx == null) {
            return;
        }
        InterfaceC20329814Zx interfaceC20329814Zx2 = this.e;
        InterfaceC20312114Tc interfaceC20312114Tc = this.f;
        if (interfaceC20329814Zx2 != null && interfaceC20312114Tc != null) {
            if ((this.e.LIZJ() && !interfaceC20329814Zx.LIZJ()) || (!this.e.LIZJ() && interfaceC20329814Zx.LIZJ())) {
                interfaceC20312114Tc.destroy();
                if (interfaceC20329814Zx.LIZJ()) {
                    c20336514b22 = new C20312014Tb(this, this.c, this.d);
                } else {
                    c20336514b22 = new C20336514b2(this, this.b, this.c, false, true);
                }
                c20336514b22.LIZLLL(interfaceC20329814Zx, this.h.get());
                this.f = c20336514b22;
            } else {
                interfaceC20312114Tc.LJ(interfaceC20329814Zx, this.h.get());
            }
        } else {
            if (interfaceC20329814Zx.LIZJ()) {
                c20336514b2 = new C20312014Tb(this, this.c, this.d);
            } else {
                c20336514b2 = new C20336514b2(this, this.b, this.c, false, true);
            }
            c20336514b2.LIZLLL(interfaceC20329814Zx, this.h.get());
            this.f = c20336514b2;
        }
        this.e = interfaceC20329814Zx;
        this.i.set(true);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.14TY] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.14T4] */
    public C20311914Ta(Context context, Configuration configuration, InterfaceC20312514Tg interfaceC20312514Tg) {
        this.a = context;
        this.d = configuration;
        this.c = new C20336114ay(context, new C20327214Yx(this, new C14ZA(context, interfaceC20312514Tg, null)));
    }
}
