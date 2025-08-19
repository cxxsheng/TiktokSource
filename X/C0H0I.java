package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0H0I, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H0I extends BroadcastReceiver {
    public final /* synthetic */ C0H0K LIZ;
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

    public C0H0I(C0H0K c0h0k) {
        this.LIZ = c0h0k;
    }

    public final void LIZ(Intent intent) {
        final boolean z;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
            if (intent.getIntExtra("plugged", -1) <= 0) {
                z = true;
            } else {
                z = false;
            }
            this.LIZ.LIZLLL.post(new Runnable() { // from class: X.0H0J
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0H0K c0h0k = this.b.LIZ;
                    c0h0k.LJFF = z;
                    if (c0h0k.LIZJ) {
                        QmiHandler.removeCallbacksAndMessages2(c0h0k.LIZLLL, null);
                        if (c0h0k.LJFF) {
                            c0h0k.LIZLLL.postDelayed(c0h0k.LJ, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                        }
                    }
                }
            });
        }
    }
}
