package com.alipay.sdk.m.r0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.q0.a;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class b {
    public static String e = "OpenDeviceId library";
    public static boolean f;
    public com.alipay.sdk.m.q0.a b;
    public ServiceConnection c;
    public Context a = null;
    public InterfaceC0031b d = null;

    /* renamed from: com.alipay.sdk.m.r0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0031b<T> {
        void a(T t2, b bVar);
    }

    private void a(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
    }

    public boolean e() {
        boolean zC = false;
        try {
            if (this.b == null) {
                return false;
            }
            b("Device support opendeviceid");
            zC = this.b.c();
            return zC;
        } catch (RemoteException unused) {
            a("isSupport error, RemoteException!");
            return zC;
        }
    }

    public void f() {
        try {
            this.a.unbindService(this.c);
            b("unBind Service successful");
        } catch (IllegalArgumentException unused) {
            a("unBind Service exception");
        }
        this.b = null;
    }

    public String b() {
        if (this.a != null) {
            try {
                com.alipay.sdk.m.q0.a aVar = this.b;
                if (aVar != null) {
                    return aVar.a();
                }
                return null;
            } catch (RemoteException e2) {
                a("getOAID error, RemoteException!");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            }
        }
        a("Context is null.");
        throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
    }

    public String c() {
        if (this.a != null) {
            try {
                com.alipay.sdk.m.q0.a aVar = this.b;
                if (aVar != null) {
                    return aVar.b();
                }
                return null;
            } catch (RemoteException e2) {
                a("getUDID error, RemoteException!");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            } catch (Exception e3) {
                a("getUDID error, Exception!");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return null;
            }
        }
        a("Context is null.");
        throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
    }

    public String d() {
        Context context = this.a;
        if (context != null) {
            String packageName = context.getPackageName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("liufeng, getVAID package：");
            sb.append(packageName);
            b(StringBuilderCache.release(sb));
            if (packageName != null && !packageName.equals("")) {
                try {
                    com.alipay.sdk.m.q0.a aVar = this.b;
                    if (aVar != null) {
                        return aVar.b(packageName);
                    }
                    return null;
                } catch (RemoteException e2) {
                    a("getVAID error, RemoteException!");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return null;
                }
            }
            b("input package is null!");
            return null;
        }
        b("Context is null.");
        throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
    }

    public String a() {
        Context context = this.a;
        if (context != null) {
            String packageName = context.getPackageName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("liufeng, getAAID package：");
            sb.append(packageName);
            b(StringBuilderCache.release(sb));
            String strA = null;
            if (packageName != null && !packageName.equals("")) {
                try {
                    com.alipay.sdk.m.q0.a aVar = this.b;
                    if (aVar != null && (((strA = aVar.a(packageName)) == null || "".equals(strA)) && this.b.c(packageName))) {
                        strA = this.b.a(packageName);
                        return strA;
                    }
                } catch (RemoteException unused) {
                    a("getAAID error, RemoteException!");
                }
                return strA;
            }
            b("input package is null!");
            return null;
        }
        b("Context is null.");
        throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
    }

    public void a(boolean z) {
        f = z;
    }

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_alipay_sdk_m_r0_b$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            b.this.b = null;
            b.this.b("Service onServiceDisconnected");
        }

        public synchronized void com_alipay_sdk_m_r0_b$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            b.this.b = a.AbstractBinderC0029a.a(iBinder);
            if (b.this.d != null) {
                b.this.d.a("Deviceid Service Connected", b.this);
            }
            b.this.b("Service onServiceConnected");
        }
    }

    public int a(Context context, InterfaceC0031b<String> interfaceC0031b) {
        if (context != null) {
            this.a = context;
            this.d = interfaceC0031b;
            this.c = new a();
            Intent intent = new Intent();
            intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a, intent, this.c, 1)) {
                b("bindService Successful!");
                return 1;
            }
            b("bindService Failed!");
            return -1;
        }
        throw new NullPointerException("Context can not be null.");
    }
}
