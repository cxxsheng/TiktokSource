package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0H23, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H23 {
    public final Context LIZ;
    public final C0H22 LIZIZ = new BroadcastReceiver() { // from class: X.0H22
        public String LIZ;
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
            String action = intent.getAction();
            this.LIZ = action;
            if (this.LIZIZ.LIZJ != null) {
                if ("android.intent.action.SCREEN_ON".equals(action)) {
                    this.LIZIZ.LIZJ.onScreenOn();
                } else if ("android.intent.action.SCREEN_OFF".equals(this.LIZ)) {
                    this.LIZIZ.LIZJ.onScreenOff();
                } else {
                    if (!"android.intent.action.USER_PRESENT".equals(this.LIZ)) {
                        return;
                    }
                    this.LIZIZ.LIZJ.LIZ();
                }
            }
        }
    };
    public C0H24 LIZJ;

    public final void LIZ() {
        Context context = this.LIZ;
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, this.LIZIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0H22] */
    public C0H23(Context context) {
        this.LIZ = context;
    }

    public final void LIZIZ(C0H24 c0h24) {
        this.LIZJ = c0h24;
        if (this.LIZ != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZ, this.LIZIZ, intentFilter);
        }
    }
}
