package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0H0T, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0H0T extends BroadcastReceiver {
    public final /* synthetic */ C21761519zO LIZ;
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

    public C0H0T(C21761519zO c21761519zO) {
        this.LIZ = c21761519zO;
    }

    public final void LIZ(Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        this.LIZ.LIZ.post(new Runnable() { // from class: X.0H0U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zIsLocationEnabled = LocationUtil.isLocationEnabled();
                Logger.i("LocationServiceObserver");
                C21761519zO c21761519zO = this.a.LIZ;
                if (c21761519zO.LJ) {
                    LocationUtil.uploadDeviceStatus("bdlocation_provider_status_change", 0);
                    this.a.LIZ.LJ = false;
                } else if (zIsLocationEnabled != c21761519zO.LIZLLL) {
                    LocationUtil.uploadDeviceStatus("bdlocation_provider_status_change", 0);
                }
                this.a.LIZ.LIZLLL = zIsLocationEnabled;
            }
        });
    }
}
