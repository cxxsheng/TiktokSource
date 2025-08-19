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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Gzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438130Gzw extends BroadcastReceiver {
    public final IntentFilter LIZ;
    public final /* synthetic */ C438140Gzx LIZIZ;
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

    public C438130Gzw(C438140Gzx c438140Gzx) {
        this.LIZIZ = c438140Gzx;
        IntentFilter intentFilter = new IntentFilter();
        this.LIZ = intentFilter;
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
    }

    public final void LIZ(Context context, Intent intent) {
        Function1<? super Boolean, Unit> function1;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        if (context != null && intent != null) {
            boolean z = this.LIZIZ.LIZ;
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
                                    this.LIZIZ.LIZ = true;
                                }
                            } else {
                                this.LIZIZ.LIZ = false;
                            }
                        }
                    } else if (action.equals("android.media.AUDIO_BECOMING_NOISY")) {
                        this.LIZIZ.LIZ = false;
                        z2 = true;
                    }
                } else if (action.equals("android.intent.action.HEADSET_PLUG")) {
                    C438140Gzx c438140Gzx = this.LIZIZ;
                    if (intent.getIntExtra("state", 0) != 1) {
                        z3 = false;
                    }
                    c438140Gzx.LIZ = z3;
                }
            }
            C438140Gzx c438140Gzx2 = this.LIZIZ;
            boolean z4 = c438140Gzx2.LIZ;
            if ((z != z4 || z2) && (function1 = c438140Gzx2.LIZIZ) != null) {
                function1.invoke(Boolean.valueOf(z4));
            }
        }
    }
}
