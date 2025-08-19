package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0H0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C438210H0e {
    public final Set<WeakReference<InterfaceC438240H0h>> LIZ = Collections.synchronizedSet(new HashSet());
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final Context LIZJ;

    public final void LIZ() {
        if (this.LIZIZ.compareAndSet(false, true)) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZJ, new BroadcastReceiver() { // from class: X.0H0f
                    public boolean LIZ = true;
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ(Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        if (this.LIZ) {
                            this.LIZ = false;
                            return;
                        }
                        if (intent == null) {
                            C0I9Q.LIZ("intent is null when receive net change event");
                            return;
                        }
                        if (intent.getBooleanExtra("noConnectivity", false)) {
                            C0I9Q.LIZ("no connectivity");
                        } else {
                            if (!C435470Gve.LIZ(this.LIZIZ.LIZJ)) {
                                return;
                            }
                            final C438210H0e c438210H0e = this.LIZIZ;
                            synchronized (c438210H0e) {
                                C442550HGw.LJ(new Runnable() { // from class: X.0H0g
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Iterator it = new ArrayList(c438210H0e.LIZ).iterator();
                                        while (it.hasNext()) {
                                            InterfaceC438240H0h interfaceC438240H0h = (InterfaceC438240H0h) ((Reference) it.next()).get();
                                            if (interfaceC438240H0h != null) {
                                                interfaceC438240H0h.LIZ();
                                            }
                                        }
                                    }
                                }, C442550HGw.LIZ(C442550HGw.LIZLLL));
                            }
                        }
                    }
                }, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.InstallDispatcher$NetworkObserver", "tryListenNetChange", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public C438210H0e(Context context) {
        this.LIZJ = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r1.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZIZ(X.InterfaceC438240H0h r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.util.Set<java.lang.ref.WeakReference<X.0H0h>> r0 = r2.LIZ     // Catch: java.lang.Throwable -> L26
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L26
        L7:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L24
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L26
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> L26
            if (r0 != 0) goto L19
            r1.remove()     // Catch: java.lang.Throwable -> L26
            goto L7
        L19:
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L26
            X.0H0h r0 = (X.InterfaceC438240H0h) r0     // Catch: java.lang.Throwable -> L26
            if (r0 != r3) goto L7
            r1.remove()     // Catch: java.lang.Throwable -> L26
        L24:
            monitor-exit(r2)
            return
        L26:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C438210H0e.LIZIZ(X.0H0h):void");
    }
}
