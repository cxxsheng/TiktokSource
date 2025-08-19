package X;

import android.app.Application;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.FileObserver;
import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import leakcanary.KeyedWeakReference;
import leakcanary.internal.NotificationReceiver;
import leakcanary.internal.NotificationType;

/* renamed from: X.0j1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1269350j1m implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1269340j1l a;
    public final /* synthetic */ boolean b = true;

    public RunnableC1269350j1m(C1269340j1l c1269340j1l) {
        this.a = c1269340j1l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.0j1r] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0j1r] */
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException, IOException {
        C1269340j1l c1269340j1l = this.a;
        Handler handler = c1269340j1l.LJII;
        Function0<Unit> runnableC1269400j1r = c1269340j1l.LJ;
        if (runnableC1269400j1r != null) {
            runnableC1269400j1r = new RunnableC1269400j1r(runnableC1269400j1r);
        }
        QmiHandler.removeCallbacks2(handler, (Runnable) runnableC1269400j1r);
        c1269340j1l.LIZIZ().cancel(-1000111);
        this.a.getClass();
        Runtime.getRuntime().gc();
        try {
            Thread.sleep(100L);
            System.runFinalization();
            final int iLIZIZ = this.a.LJIIIIZZ.LIZIZ();
            if (iLIZIZ == 0 && !this.b) {
                InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
                if (interfaceC1269410j1s != null) {
                    interfaceC1269410j1s.d("No retained objects after GC");
                }
                Notification.Builder autoCancel = new Notification.Builder(this.a.LJI).setContentTitle("All retained objects were garbage collected").setContentText("Tap to dismiss").setAutoCancel(true);
                Application application = this.a.LJI;
                NotificationReceiver.Action action = NotificationReceiver.Action.CANCEL_NOTIFICATION;
                Intent intent = new Intent(application, (Class<?>) NotificationReceiver.class);
                intent.setAction(action.name());
                PendingIntent broadcast = PendingIntent.getBroadcast(application, 0, intent, 0);
                Intrinsics.checkExpressionValueIsNotNull(broadcast, "PendingIntent.getBroadca…t, 0, broadcastIntent, 0)");
                Notification.Builder builder = autoCancel.setContentIntent(broadcast);
                Application application2 = this.a.LJI;
                Intrinsics.checkExpressionValueIsNotNull(builder, "builder");
                this.a.LIZIZ().notify(-1000111, C0HPV.LIZ(application2, builder, NotificationType.LEAKCANARY_LOW));
                C1269340j1l c1269340j1l2 = this.a;
                Handler handler2 = c1269340j1l2.LJII;
                Function0<Unit> runnableC1269400j1r2 = c1269340j1l2.LJ;
                if (runnableC1269400j1r2 != null) {
                    runnableC1269400j1r2 = new RunnableC1269400j1r(runnableC1269400j1r2);
                }
                handler2.postDelayed((Runnable) runnableC1269400j1r2, 30000L);
                this.a.LIZIZ = 0;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            KeyedWeakReference.Companion.getClass();
            KeyedWeakReference.heapDumpUptimeMillis = jUptimeMillis;
            InterfaceC1269410j1s interfaceC1269410j1s2 = C1269180j1V.LIZ;
            if (interfaceC1269410j1s2 != null) {
                interfaceC1269410j1s2.d("Dumping the heap because user tapped notification");
            }
            final InterfaceC1269420j1t interfaceC1269420j1tDumpHeap = this.a.LJIIIZ.dumpHeap();
            if (interfaceC1269420j1tDumpHeap == null) {
                InterfaceC1269410j1s interfaceC1269410j1s3 = C1269180j1V.LIZ;
                if (interfaceC1269410j1s3 != null) {
                    interfaceC1269410j1s3.d("Failed to dump heap");
                }
                this.a.getClass();
                return;
            }
            final File fileLIZ = interfaceC1269420j1tDumpHeap.LIZ();
            C1269340j1l c1269340j1l3 = this.a;
            final String absolutePath = fileLIZ.getAbsolutePath();
            c1269340j1l3.LIZJ = new FileObserver(fileLIZ, iLIZIZ, interfaceC1269420j1tDumpHeap, absolutePath) { // from class: X.0j1n
                public final /* synthetic */ File LIZIZ;
                public final /* synthetic */ InterfaceC1269420j1t LIZJ;

                @Override // android.os.FileObserver
                public void onEvent(int i, String str) {
                    if (i == 8) {
                        File file = this.LIZIZ;
                        if (file == null) {
                            InterfaceC1269410j1s interfaceC1269410j1s4 = C1269180j1V.LIZ;
                            if (interfaceC1269410j1s4 != null) {
                                interfaceC1269410j1s4.d("Failed to dump heap");
                            }
                            this.LIZ.a.getClass();
                            return;
                        }
                        C1269390j1q.LIZ(file);
                        this.LIZ.a.LJII.postDelayed(new Runnable() { // from class: X.0j1e
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1269190j1W c1269190j1W = C1269200j1X.LIZ;
                                C1269200j1X.LIZ(C1269190j1W.LIZ(C1269200j1X.LIZ, true, 30));
                            }
                        }, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                        stopWatching();
                        this.LIZJ.LIZIZ();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(absolutePath, 4095);
                    this.LIZJ = interfaceC1269420j1tDumpHeap;
                }
            };
            try {
                fileLIZ.createNewFile();
                if (fileLIZ.exists()) {
                    InterfaceC1269410j1s interfaceC1269410j1s4 = C1269180j1V.LIZ;
                    if (interfaceC1269410j1s4 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("heapDumpFile exists:");
                        sb.append(fileLIZ.getAbsolutePath());
                        interfaceC1269410j1s4.d(StringBuilderCache.release(sb));
                    }
                    FileObserver fileObserver = this.a.LIZJ;
                    if (fileObserver == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fileObserver");
                    }
                    fileObserver.startWatching();
                } else {
                    InterfaceC1269410j1s interfaceC1269410j1s5 = C1269180j1V.LIZ;
                    if (interfaceC1269410j1s5 != null) {
                        interfaceC1269410j1s5.d("heapDumpFile not exists");
                    }
                }
                C1269340j1l c1269340j1l4 = this.a;
                c1269340j1l4.LIZIZ = 0;
                c1269340j1l4.LJIIIIZZ.LIZ(jUptimeMillis);
                C1269190j1W c1269190j1W = C1269200j1X.LIZ;
                C1269200j1X.LIZ(C1269190j1W.LIZ(C1269200j1X.LIZ, false, 30));
                Npth.dumpHprof(fileLIZ.getAbsolutePath());
            } catch (Exception e) {
                C1269190j1W c1269190j1W2 = C1269200j1X.LIZ;
                C1269200j1X.LIZ(C1269190j1W.LIZ(C1269200j1X.LIZ, true, 30));
                InterfaceC1269410j1s interfaceC1269410j1s6 = C1269180j1V.LIZ;
                if (interfaceC1269410j1s6 != null) {
                    interfaceC1269410j1s6.LIZ("Could not dump heap", e);
                }
                interfaceC1269420j1tDumpHeap.LIZIZ();
            }
        } catch (InterruptedException unused) {
            throw new AssertionError();
        }
    }
}
