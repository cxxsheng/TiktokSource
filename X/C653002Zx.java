package X;

import android.app.Service;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.HashSet;
import java.util.Map;

/* renamed from: X.02Zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C653002Zx implements Handler.Callback {
    public static final C653002Zx b = new C653002Zx();
    public static C654402aB c = null;
    public static Map<IBinder, Service> d;
    public Handler.Callback a;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        boolean zHandleMessage;
        try {
            StackCarrier.replay(message);
            try {
                if (((HashSet) C355201Jj.LIZ).contains(Integer.valueOf(message.what))) {
                    c = C654402aB.LIZ(message);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mon.collector.se.ServiceTrackMonitor", "com_bytedance_monitor_collector_service_ServiceTrackMonitor_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Handler.Callback callback = this.a;
            if (callback != null) {
                zHandleMessage = callback.handleMessage(message);
            } else {
                zHandleMessage = false;
            }
            return zHandleMessage;
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String LIZ(android.os.IBinder r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.Map<android.os.IBinder, android.app.Service> r0 = X.C653002Zx.d     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L28
            java.lang.Object r2 = X.C02TC.LIZ()     // Catch: java.lang.Throwable -> L1c
            java.lang.Class r1 = r2.getClass()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = "mServices"
            java.lang.reflect.Field r0 = X.C625102Pe.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L1c
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> L1c
            X.C653002Zx.d = r0     // Catch: java.lang.Throwable -> L1c
            goto L28
        L1c:
            r4 = move-exception
            java.lang.String r3 = "c.b.mon.collector.se.ServiceTrackMonitor"
            java.lang.String r2 = "getServiceComponentName"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L46
        L28:
            java.util.Map<android.os.IBinder, android.app.Service> r0 = X.C653002Zx.d     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L43
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L43
            java.util.Map<android.os.IBinder, android.app.Service> r0 = X.C653002Zx.d     // Catch: java.lang.Throwable -> L46
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L46
            android.app.Service r0 = (android.app.Service) r0     // Catch: java.lang.Throwable -> L46
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L46
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L46
            goto L44
        L43:
            r0 = 0
        L44:
            monitor-exit(r5)
            return r0
        L46:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C653002Zx.LIZ(android.os.IBinder):java.lang.String");
    }
}
