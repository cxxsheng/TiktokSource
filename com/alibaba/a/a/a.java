package com.alibaba.a.a;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.alibaba.a.a.d;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public final class a {
    public static d a;
    public static com.alibaba.a.a.d b;
    public static Application c;
    public static HandlerThread d;
    public static volatile boolean e;
    public static String i;
    public static String j;
    public static boolean k;
    public static String l;
    public static Context n;
    public static String p;
    public static Object f = new Object();
    public static List<b> g = Collections.synchronizedList(new ArrayList());
    public static boolean h = false;

    /* renamed from: m, reason: collision with root package name */
    public static c f5125m = c.Local;
    public static ServiceConnection o = new ServiceConnection() { // from class: com.alibaba.a.a.a.5
        public AsyncContext _async_context;

        public void com_alibaba_a_a_a$5_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            d dVar;
            if (c.Service == a.f5125m) {
                a.b = d.a.a(iBinder);
                if (a.h && (dVar = a.a) != null) {
                    QmiHandler.postAtFrontOfQueue2(dVar, new Runnable() { // from class: com.alibaba.a.a.a.5.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            a.i();
                        }
                    });
                }
            }
            synchronized (a.f) {
                a.f.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_alibaba_a_a_a$5_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.alibaba.a.b.d.i.a("AppMonitor", "[onServiceDisconnected]");
            synchronized (a.f) {
                a.f.notifyAll();
            }
            boolean unused = a.h = true;
        }
    };
    public static Map<String, Object> q = Collections.synchronizedMap(new HashMap());

    /* renamed from: com.alibaba.a.a.a$a, reason: collision with other inner class name */
    public static class C0010a {
        public static void a(final int i) {
            if (a.b()) {
                a.a.a(new Runnable() { // from class: com.alibaba.a.a.a.a.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            a.b.j(i);
                        } catch (RemoteException e) {
                            a.b(e);
                        }
                    }
                });
            }
        }
    }

    public static class b {
        public String a;
        public String b;
        public com.alibaba.a.a.g.f c;
        public com.alibaba.a.a.g.c d;
        public boolean e;
    }

    public enum c {
        Local,
        Service
    }

    public static class d extends TransmitHandler {
        public boolean a;

        public d(Looper looper) {
            super(looper);
        }

        public void a(Runnable runnable) {
            if (runnable == null) {
                return;
            }
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = runnable;
                sendMessage(messageObtain);
            } catch (Throwable unused) {
            }
        }

        public void a(boolean z) {
            this.a = true;
        }

        public void com_alibaba_a_a_a$d_fork_by_async_handleMessage(Message message) {
            try {
                if (this.a) {
                    this.a = false;
                    synchronized (a.f) {
                        try {
                            a.f.wait(5000L);
                        } catch (InterruptedException unused) {
                            a.j();
                        }
                    }
                }
                Object obj = message.obj;
                if (obj != null && (obj instanceof Runnable)) {
                    ((Runnable) obj).run();
                }
            } catch (Throwable unused2) {
            }
            super.handleMessage(message);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_alibaba_a_a_a$d_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }
    }

    public static Runnable a(final String str, final String str2, final com.alibaba.a.a.g.f fVar, final com.alibaba.a.a.g.c cVar, final boolean z) {
        return new Runnable() { // from class: com.alibaba.a.a.a.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.alibaba.a.b.d.i.a("AppMonitor", "register stat event. module: ", str, " monitorPoint: ", str2);
                    a.b.a(str, str2, fVar, cVar, z);
                } catch (RemoteException e2) {
                    a.b(e2);
                }
            }
        };
    }

    public static void a() {
        if (b()) {
            a.a(new Runnable() { // from class: com.alibaba.a.a.a.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.b.c();
                    } catch (RemoteException e2) {
                        a.b(e2);
                    }
                }
            });
        }
    }

    public static void a(final int i2) {
        if (b()) {
            a.a(new Runnable() { // from class: com.alibaba.a.a.a.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.b.a(i2);
                    } catch (RemoteException e2) {
                        a.b(e2);
                    }
                }
            });
        }
    }

    public static synchronized void a(Application application) {
        com.alibaba.a.b.d.i.a("AppMonitor", "[init]");
        try {
            if (!e) {
                c = application;
                if (application != null) {
                    n = application.getApplicationContext();
                }
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AppMonitor_Client");
                d = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                d dVar = new d(d.getLooper());
                QmiHandler.setName2(dVar, "a_a_a");
                a = dVar;
                if (f5125m == c.Local) {
                    j();
                } else if (h()) {
                    a.a(true);
                }
                k().run();
                e = true;
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str) {
        if (b()) {
            a.a(b(str));
            i = str;
        }
    }

    public static void a(final Map<String, String> map) {
        if (b()) {
            a.a(new Runnable() { // from class: com.alibaba.a.a.a.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.b.a(map);
                    } catch (RemoteException e2) {
                        a.b(e2);
                    }
                }
            });
        }
    }

    public static void a(final boolean z) {
        if (b()) {
            a.a(new Runnable() { // from class: com.alibaba.a.a.a.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a.b.a(z);
                    } catch (RemoteException e2) {
                        a.b(e2);
                    }
                }
            });
        }
    }

    public static void a(boolean z, String str, String str2, String str3) {
        if (b()) {
            a.a(b(z, str, str2, str3));
            k = z;
            j = str;
            l = str2;
            p = str3;
        }
    }

    public static Runnable b(final String str) {
        return new Runnable() { // from class: com.alibaba.a.a.a.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.b.a(str);
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static Runnable b(final boolean z, final String str, final String str2, final String str3) {
        return new Runnable() { // from class: com.alibaba.a.a.a.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.b.a(z, str, str2, str3);
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static void b(Exception exc) {
        com.alibaba.a.b.d.i.a("AppMonitor", "", exc);
        if (exc instanceof DeadObjectException) {
            i();
        }
    }

    public static boolean b() {
        if (!e) {
            com.alibaba.a.b.d.i.a("AppMonitor", "Please call UTAnalytics.getInstance().setAppApplicationInstance()||.setAppApplicationInstance4sdk() before call other method");
        }
        return e;
    }

    public static boolean h() {
        Application application = c;
        if (application == null) {
            return false;
        }
        boolean zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(application.getApplicationContext(), new Intent(c.getApplicationContext(), (Class<?>) com.alibaba.a.a.c.class), o, 1);
        if (!zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService) {
            j();
        }
        com.alibaba.a.b.d.i.a("AppMonitor", "bindsuccess:", Boolean.valueOf(zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService));
        return zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService;
    }

    public static synchronized void i() {
        com.alibaba.a.b.d.i.a("AppMonitor", "[restart]");
        try {
            if (h) {
                h = false;
                j();
                k().run();
                b(k, j, l, p).run();
                b(i).run();
                synchronized (g) {
                    for (int i2 = 0; i2 < g.size(); i2++) {
                        b bVar = g.get(i2);
                        if (bVar != null) {
                            try {
                                a(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e).run();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public static void j() {
        b = new e(c);
        f5125m = c.Local;
        com.alibaba.a.b.d.i.a("AppMonitor", "Start AppMonitor Service failed,AppMonitor run in local Mode...");
    }

    public static Runnable k() {
        return new Runnable() { // from class: com.alibaba.a.a.a.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.b.a();
                } catch (RemoteException unused) {
                    a.j();
                    try {
                        a.b.a();
                    } catch (Throwable unused2) {
                    }
                }
            }
        };
    }
}
