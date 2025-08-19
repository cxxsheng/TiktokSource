package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0H0G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H0G {
    public C0H0F LIZ = new BroadcastReceiver() { // from class: X.0H0F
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
            if (!AppMonitor.INSTANCE.isAppBackground()) {
                if (intent != null) {
                    if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                } else {
                    return;
                }
            } else if (intent == null) {
                return;
            }
            this.LIZ.LIZLLL = intent.getIntExtra("temperature", 0) / 10.0f;
            this.LIZ.LJ = intent.getIntExtra("status", 1);
            C0H0G c0h0g = this.LIZ;
            intent.getIntExtra("plugged", -1);
            c0h0g.getClass();
        }
    };
    public IntentFilter LIZIZ = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    public boolean LIZJ;
    public float LIZLLL;
    public int LJ;

    public final synchronized void LIZ() {
        if (this.LIZJ) {
            return;
        }
        try {
            this.LIZJ = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(ApmContext.getContext(), this.LIZ, this.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.TemperatureDataManager", "registerTemperatureReceiver", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
