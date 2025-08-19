package X;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* renamed from: X.0HAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441000HAx extends BroadcastReceiver implements Application.ActivityLifecycleCallbacks {
    public AsyncContext _async_context;
    public final boolean a;
    public final Class[] b = null;
    public final InterfaceC441020HAz c;
    public final TransmitHandler d;
    public int e;
    public int f;
    public boolean g;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.e++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i = this.e - 1;
        this.e = i;
        if (i == 0) {
            ((C1458110nwE) this.c).LIZ();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f--;
        this.d.postDelayed(new Runnable() { // from class: X.0HAy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C441000HAx c441000HAx = this.a;
                if (c441000HAx.f == 0) {
                    c441000HAx.g = true;
                    ((C1458110nwE) c441000HAx.c).LIZ();
                }
            }
        }, 300L);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResumed(android.app.Activity r7) {
        /*
            r6 = this;
            int r0 = r6.f
            r5 = 1
            int r0 = r0 + 1
            r6.f = r0
            java.lang.Class[] r4 = r6.b
            r3 = 0
            if (r4 == 0) goto L2f
            int r2 = r4.length
            r1 = 0
        Le:
            if (r1 >= r2) goto L2b
            r0 = r4[r1]
            boolean r0 = r0.isInstance(r7)
            if (r0 == 0) goto L28
            boolean r5 = r6.a
        L1a:
            if (r5 != 0) goto L2f
            X.0HAz r0 = r6.c
            r0.getClass()
        L21:
            boolean r0 = r6.g
            if (r0 == 0) goto L27
            r6.g = r3
        L27:
            return
        L28:
            int r1 = r1 + 1
            goto Le
        L2b:
            boolean r0 = r6.a
            r5 = r5 ^ r0
            goto L1a
        L2f:
            X.0HAz r0 = r6.c
            r0.getClass()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C441000HAx.onActivityResumed(android.app.Activity):void");
    }

    public final void LIZ(Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        String action = intent.getAction();
        if (action != null && action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS") && "homekey".equals(intent.getStringExtra(MiPushCommandMessage.KEY_REASON))) {
            ((C1458110nwE) this.c).LIZ();
        }
    }

    public C441000HAx(Context context, boolean z, C1458110nwE c1458110nwE) {
        this.a = z;
        this.c = c1458110nwE;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FloatWindowLifecycle_<init>_mHandler");
        this.d = transmitHandler;
        ((Application) context).registerActivityLifecycleCallbacks(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
    }
}
