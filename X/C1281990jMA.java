package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0jMA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281990jMA extends AbstractC1282070jMI {
    public final PowerManager LIZIZ;
    public final BatteryManager LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public float LJFF;

    public final void LIZ(Intent intent) {
        boolean z;
        BatteryManager batteryManager;
        if (intent != null) {
            int intExtra = intent.getIntExtra("status", -1);
            if (intExtra == 2 || (intExtra == 5 && (batteryManager = this.LIZJ) != null && batteryManager.isCharging())) {
                z = true;
            } else {
                z = false;
            }
            this.LIZLLL = z;
            this.LJ = intent.getIntExtra("level", -1);
            this.LJ = (int) ((this.LJ / intent.getIntExtra("scale", -1)) * 100.0f);
            this.LJFF = intent.getIntExtra("temperature", 0) / 10.0f;
        }
    }

    public C1281990jMA(Context context, InterfaceC1276120jCh interfaceC1276120jCh) {
        super(context, interfaceC1276120jCh);
        this.LIZIZ = (PowerManager) context.getSystemService("power");
        this.LIZJ = (BatteryManager) context.getSystemService("batterymanager");
        LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, new BroadcastReceiver() { // from class: X.0Gz4
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    this.LIZ.LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        }, new IntentFilter("android.intent.action.BATTERY_CHANGED")));
    }
}
