package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0Ha4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447570Ha4 extends AbstractC447600Ha7 implements Handler.Callback {
    public static volatile C447570Ha4 g;
    public Method e;
    public Object f;

    @Override // X.AbstractC447600Ha7
    public final String LIZJ() {
        return "ActivityThreadHooker";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZLLL(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // X.AbstractC447600Ha7
    public final boolean LIZIZ() {
        try {
            if (this.d) {
                return true;
            }
            Object objLJ = LJ();
            this.f = objLJ;
            if (objLJ != null) {
                try {
                    Field fieldLJI = C02ZK.LJI(objLJ.getClass(), "mH");
                    fieldLJI.setAccessible(true);
                    Handler handler = (Handler) fieldLJI.get(this.f);
                    Field fieldLJI2 = C02ZK.LJI(Handler.class, "mCallback");
                    fieldLJI2.setAccessible(true);
                    this.b = fieldLJI2.get(handler);
                    this.e = C02ZK.LJIIIIZZ(Handler.Callback.class, "handleMessage", Message.class);
                    fieldLJI2.set(handler, this);
                    C463080Hz5.LIZ(this.a, "success replace ActivityThread#H#mCallback");
                    return true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.us.eng1.pro15.ActivityThreadHooker", "doHook", "java/lang/Throwable", ProfileManager.VERSION);
                    C463080Hz5.LIZJ(this.a, "error when replace ActivityThread#H#mCallback ", th);
                    return false;
                }
            }
            C463080Hz5.LIZIZ(this.a, "sActivityThread is null!");
            return false;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.us.eng1.pro15.ActivityThreadHooker", "doHook", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ(this.a, "error when hook ActivityThread ", th2);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:22:0x0073, B:21:0x0065, B:5:0x0005, B:7:0x0023, B:9:0x002d, B:11:0x004e, B:19:0x0063, B:15:0x005f, B:14:0x0054, B:12:0x004f), top: B:33:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.Object LJ() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.Object r0 = r6.f     // Catch: java.lang.Throwable -> L77
            if (r0 != 0) goto L73
            java.lang.String r0 = "android.app.ActivityThread"
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r2 = "currentActivityThread"
            r1 = 0
            java.lang.Class[] r0 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L64
            java.lang.reflect.Method r2 = X.C02ZK.LJIIIIZZ(r3, r2, r0)     // Catch: java.lang.Throwable -> L64
            r0 = 1
            r2.setAccessible(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L64
            r0 = 0
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r0, r1)     // Catch: java.lang.Throwable -> L64
            r6.f = r0     // Catch: java.lang.Throwable -> L64
            if (r0 != 0) goto L73
            android.os.Looper r1 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L64
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Throwable -> L64
            if (r1 == r0) goto L73
            java.lang.Object r5 = new java.lang.Object     // Catch: java.lang.Throwable -> L64
            r5.<init>()     // Catch: java.lang.Throwable -> L64
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler     // Catch: java.lang.Throwable -> L64
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Throwable -> L64
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "ActivityThreadHooker_currentActivityThread"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)     // Catch: java.lang.Throwable -> L64
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = (com.ss.android.ugc.bytex.async.stack.TransmitHandler) r1     // Catch: java.lang.Throwable -> L64
            X.0H5L r0 = new X.0H5L     // Catch: java.lang.Throwable -> L64
            r0.<init>()     // Catch: java.lang.Throwable -> L64
            r1.post(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.Object r0 = r6.f     // Catch: java.lang.Throwable -> L64
            if (r0 != 0) goto L73
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L64
            r5.wait()     // Catch: java.lang.Throwable -> L53
            goto L5f
        L53:
            r4 = move-exception
            java.lang.String r3 = "c.b.us.eng1.pro15.ActivityThreadHooker"
            java.lang.String r2 = "cuacth"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L61
        L5f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            goto L73
        L61:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            throw r0     // Catch: java.lang.Throwable -> L64
        L64:
            r4 = move-exception
            java.lang.String r3 = "c.b.us.eng1.pro15.ActivityThreadHooker"
            java.lang.String r2 = "cuacth"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L77
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L77
        L73:
            java.lang.Object r0 = r6.f     // Catch: java.lang.Throwable -> L77
            monitor-exit(r6)
            return r0
        L77:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C447570Ha4.LJ():java.lang.Object");
    }

    public final boolean LIZLLL(Message message) {
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMessage:");
        sb.append(message.what);
        C463080Hz5.LIZ(str, StringBuilderCache.release(sb));
        try {
            Object objInvoke = invoke(this.b, this.e, new Object[]{message});
            if (objInvoke == null) {
                return false;
            }
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.pro15.ActivityThreadHooker", "com_bytedance_user_engagement_proxy_ActivityThreadHooker_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
            throw new RuntimeException(th);
        }
    }
}
