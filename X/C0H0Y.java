package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0H0Y, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H0Y extends BroadcastReceiver {
    public final IntentFilter LIZ;
    public final /* synthetic */ C0HJV LIZIZ;
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C0H0Y(C0HJV c0hjv) {
        this.LIZIZ = c0hjv;
        IntentFilter intentFilter = new IntentFilter();
        this.LIZ = intentFilter;
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
    }

    public final void LIZ(Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        if (context != null && intent != null && !this.LIZIZ.a.isDestroyed()) {
            boolean z = this.LIZIZ.c;
            String action = intent.getAction();
            boolean z2 = false;
            if (action != null) {
                int iHashCode = action.hashCode();
                boolean z3 = true;
                if (iHashCode != -1676458352) {
                    if (iHashCode != -549244379) {
                        if (iHashCode == 545516589 && action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                            if (intExtra != 0) {
                                if (intExtra == 2) {
                                    this.LIZIZ.c = true;
                                }
                            } else {
                                this.LIZIZ.c = false;
                            }
                        }
                    } else if (action.equals("android.media.AUDIO_BECOMING_NOISY")) {
                        this.LIZIZ.c = false;
                        z2 = true;
                    }
                } else if (action.equals("android.intent.action.HEADSET_PLUG")) {
                    C0HJV c0hjv = this.LIZIZ;
                    if (intent.getIntExtra("state", 0) != 1) {
                        z3 = false;
                    }
                    c0hjv.c = z3;
                }
            }
            C0HJV c0hjv2 = this.LIZIZ;
            boolean z4 = c0hjv2.c;
            if (z != z4 || z2) {
                c0hjv2.b.invoke(Boolean.valueOf(z4));
            }
        }
    }
}
