package X;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import androidx.core.app.NotificationManagerCompat;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0wcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class ServiceConnectionC1791650wcC implements Handler.Callback, ServiceConnection {
    public AsyncContext _async_context;
    public final Context a;
    public final TransmitHandler b;
    public final Map<ComponentName, C1791660wcD> c = new HashMap();
    public Set<String> d = new HashSet();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.b.obtainMessage(2, componentName).sendToTarget();
    }

    public ServiceConnectionC1791650wcC(Context context) {
        this.a = context;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("NotificationManagerCompat");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
        QmiHandler.setName2(transmitHandler, "NotificationManagerCompat$SideChannelManager_<init>_mHandler");
        this.b = transmitHandler;
    }

    public final void LIZJ(C1791660wcD c1791660wcD) {
        if (QmiHandler.hasMessages2(this.b, 3, c1791660wcD.LIZ)) {
            return;
        }
        int i = c1791660wcD.LJ + 1;
        c1791660wcD.LJ = i;
        if (i > 6) {
            c1791660wcD.LIZLLL.clear();
            return;
        }
        this.b.sendMessageDelayed(this.b.obtainMessage(3, c1791660wcD.LIZ), (1 << (i - 1)) * 1000);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1791660wcD r4) {
        /*
            r3 = this;
            java.util.ArrayDeque<X.0wcI> r0 = r4.LIZLLL
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L9
            return
        L9:
            boolean r0 = r4.LIZIZ
            if (r0 != 0) goto L2d
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL"
            r1.<init>(r0)
            android.content.ComponentName r0 = r4.LIZ
            android.content.Intent r2 = r1.setComponent(r0)
            android.content.Context r1 = r3.a
            r0 = 33
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(r1, r2, r3, r0)
            r4.LIZIZ = r0
            if (r0 == 0) goto L35
            r0 = 0
            r4.LJ = r0
        L29:
            boolean r0 = r4.LIZIZ
            if (r0 == 0) goto L31
        L2d:
            X.0wcF r0 = r4.LIZJ
            if (r0 != 0) goto L3b
        L31:
            r3.LIZJ(r4)
            return
        L35:
            android.content.Context r0 = r3.a
            r0.unbindService(r3)
            goto L29
        L3b:
            java.util.ArrayDeque<X.0wcI> r0 = r4.LIZLLL
            java.lang.Object r1 = r0.peek()
            X.0wcI r1 = (X.InterfaceC1791710wcI) r1
            if (r1 == 0) goto L50
            X.0wcF r0 = r4.LIZJ     // Catch: java.lang.Throwable -> L50
            r1.LIZ(r0)     // Catch: java.lang.Throwable -> L50
            java.util.ArrayDeque<X.0wcI> r0 = r4.LIZLLL     // Catch: java.lang.Throwable -> L50
            r0.remove()     // Catch: java.lang.Throwable -> L50
            goto L3b
        L50:
            java.util.ArrayDeque<X.0wcI> r0 = r4.LIZLLL
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L5b
            r3.LIZJ(r4)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ServiceConnectionC1791650wcC.LIZIZ(X.0wcD):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(Message message) {
        int i = message.what;
        InterfaceC1791680wcF interfaceC1791680wcF = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return false;
                    }
                    C1791660wcD c1791660wcD = (C1791660wcD) ((HashMap) this.c).get(message.obj);
                    if (c1791660wcD != null) {
                        LIZIZ(c1791660wcD);
                    }
                    return true;
                }
                C1791660wcD c1791660wcD2 = (C1791660wcD) ((HashMap) this.c).get(message.obj);
                if (c1791660wcD2 != null) {
                    if (c1791660wcD2.LIZIZ) {
                        this.a.unbindService(this);
                        c1791660wcD2.LIZIZ = false;
                    }
                    c1791660wcD2.LIZJ = null;
                }
                return true;
            }
            C1791690wcG c1791690wcG = (C1791690wcG) message.obj;
            ComponentName componentName = c1791690wcG.LIZ;
            final IBinder iBinder = c1791690wcG.LIZIZ;
            C1791660wcD c1791660wcD3 = (C1791660wcD) ((HashMap) this.c).get(componentName);
            if (c1791660wcD3 != null) {
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC1791680wcF.m2);
                    if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1791680wcF)) {
                        interfaceC1791680wcF = (InterfaceC1791680wcF) iInterfaceQueryLocalInterface;
                    } else {
                        interfaceC1791680wcF = new InterfaceC1791680wcF(iBinder) { // from class: X.0wcE
                            public final IBinder a;

                            @Override // android.os.IInterface
                            public final IBinder asBinder() {
                                return this.a;
                            }

                            {
                                this.a = iBinder;
                            }

                            @Override // X.InterfaceC1791680wcF
                            public final void LLIZLLLIL(String str, int i2, String str2, Notification notification) {
                                Parcel parcelObtain = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken(InterfaceC1791680wcF.m2);
                                    parcelObtain.writeString(str);
                                    parcelObtain.writeInt(i2);
                                    parcelObtain.writeString(str2);
                                    if (notification == null) {
                                        parcelObtain.writeInt(0);
                                    } else {
                                        parcelObtain.writeInt(1);
                                        notification.writeToParcel(parcelObtain, 0);
                                    }
                                    this.a.transact(1, parcelObtain, null, 1);
                                } finally {
                                    parcelObtain.recycle();
                                }
                            }
                        };
                    }
                }
                c1791660wcD3.LIZJ = interfaceC1791680wcF;
                c1791660wcD3.LJ = 0;
                LIZIZ(c1791660wcD3);
            }
            return true;
        }
        Object obj = message.obj;
        Set<String> enabledListenerPackages = NotificationManagerCompat.getEnabledListenerPackages(this.a);
        if (!enabledListenerPackages.equals(this.d)) {
            this.d = enabledListenerPackages;
            List<ResolveInfo> listQueryIntentServices = this.a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (enabledListenerPackages.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission == null) {
                        hashSet.add(componentName2);
                    }
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ComponentName componentName3 = (ComponentName) it.next();
                if (!((HashMap) this.c).containsKey(componentName3)) {
                    ((HashMap) this.c).put(componentName3, new C1791660wcD(componentName3));
                }
            }
            Iterator it2 = ((HashMap) this.c).entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    C1791660wcD c1791660wcD4 = (C1791660wcD) entry.getValue();
                    if (c1791660wcD4.LIZIZ) {
                        this.a.unbindService(this);
                        c1791660wcD4.LIZIZ = false;
                    }
                    c1791660wcD4.LIZJ = null;
                    it2.remove();
                }
            }
        }
        for (C1791660wcD c1791660wcD5 : ((HashMap) this.c).values()) {
            c1791660wcD5.LIZLLL.add(obj);
            LIZIZ(c1791660wcD5);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            this.b.obtainMessage(1, new C1791690wcG(componentName, iBinder)).sendToTarget();
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
