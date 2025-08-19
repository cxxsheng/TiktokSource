package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;

/* renamed from: X.0GzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C437870GzW extends BroadcastReceiver {
    public WeakReference<ViewOnClickListenerC21413118kI> LIZ;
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
        ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        if (intent.getExtras() != null) {
            int i = intent.getExtras().getInt("level");
            int i2 = intent.getExtras().getInt("scale");
            boolean z = true;
            int i3 = intent.getExtras().getInt("status", 1);
            if (i2 > 0) {
                int i4 = (i * 100) / i2;
                WeakReference<ViewOnClickListenerC21413118kI> weakReference = this.LIZ;
                if (weakReference != null && (viewOnClickListenerC21413118kI = weakReference.get()) != null) {
                    viewOnClickListenerC21413118kI.f4476t = i4;
                    if (i3 != 2) {
                        z = false;
                    }
                    viewOnClickListenerC21413118kI.u = z;
                    viewOnClickListenerC21413118kI.LIZJ();
                }
            }
        }
    }
}
