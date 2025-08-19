package X;

import android.app.Service;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.platform.horae.java_impl.async.AsyncMessageHandleUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.02Zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C653102Zy implements Handler.Callback {
    public static final C653102Zy b = new C653102Zy();
    public static Map<IBinder, Service> c;
    public final List<C654302aA> a = new ArrayList();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final boolean LIZ(Message message) {
        if (AsyncMessageHandleUtils.isServiceOrReceiverMessage(message)) {
            if (message.arg2 != 9529) {
                try {
                    ((ArrayList) this.a).add(C654302aA.LIZ(message));
                    if (((ArrayList) this.a).size() > 100) {
                        ((ArrayList) this.a).subList(0, 50).clear();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pla.horae.java_impl.sy.SyncServiceTrackMonitor", "com_bytedance_platform_horae_java_impl_sync_SyncServiceTrackMonitor_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                }
                message.arg2 = 9529;
            } else {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String LIZIZ(android.os.IBinder r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.Map<android.os.IBinder, android.app.Service> r0 = X.C653102Zy.c     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L28
            java.lang.Object r2 = X.C02TB.LIZLLL()     // Catch: java.lang.Throwable -> L1c
            java.lang.Class r1 = r2.getClass()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = "mServices"
            java.lang.reflect.Field r0 = X.C02T7.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L1c
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> L1c
            X.C653102Zy.c = r0     // Catch: java.lang.Throwable -> L1c
            goto L28
        L1c:
            r4 = move-exception
            java.lang.String r3 = "c.b.pla.horae.java_impl.sy.SyncServiceTrackMonitor"
            java.lang.String r2 = "getServiceComponentName"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L46
        L28:
            java.util.Map<android.os.IBinder, android.app.Service> r0 = X.C653102Zy.c     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L43
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L43
            java.util.Map<android.os.IBinder, android.app.Service> r0 = X.C653102Zy.c     // Catch: java.lang.Throwable -> L46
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
        throw new UnsupportedOperationException("Method not decompiled: X.C653102Zy.LIZIZ(android.os.IBinder):java.lang.String");
    }
}
