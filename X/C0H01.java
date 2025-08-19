package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0H01, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0H01 {
    public final Set<WeakReference<C0H00>> LIZ = Collections.synchronizedSet(new HashSet());
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final Context LIZJ;

    public final void LIZ() {
        if (this.LIZIZ.compareAndSet(false, true)) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZJ, new BroadcastReceiver() { // from class: X.0Gzz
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
                        if (intent == null || intent.getBooleanExtra("noConnectivity", false) || !NetworkUtils.isNetworkAvailable(this.LIZIZ.LIZJ)) {
                            return;
                        }
                        C0H01 c0h01 = this.LIZIZ;
                        c0h01.getClass();
                        Iterator it = new ArrayList(c0h01.LIZ).iterator();
                        while (it.hasNext()) {
                            C0H00 c0h00 = (C0H00) ((Reference) it.next()).get();
                            if (c0h00 != null) {
                                c0h00.LIZ();
                            }
                        }
                    }
                }, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.RegisterServiceController$NetworkObserver", "tryListenNetChange", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public C0H01(Context context) {
        this.LIZJ = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r1.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZIZ(X.C0I8Y r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.util.Set<java.lang.ref.WeakReference<X.0H00>> r0 = r2.LIZ     // Catch: java.lang.Throwable -> L26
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
            X.0H00 r0 = (X.C0H00) r0     // Catch: java.lang.Throwable -> L26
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
        throw new UnsupportedOperationException("Method not decompiled: X.C0H01.LIZIZ(X.0I8Y):void");
    }
}
