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
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0jLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281790jLq {
    public final C1281750jLm LIZ = new BroadcastReceiver() { // from class: X.0jLm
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
            InterfaceC1281820jLt interfaceC1281820jLt;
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
            String action = intent.getAction();
            action.getClass();
            if (!action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                if (action.equals("android.intent.action.ACTION_POWER_CONNECTED") && (interfaceC1281820jLt = this.LIZ.LIZIZ) != null) {
                    TTVideoEngineLog.i("PlayerMetrics", "onStatePowerConnected");
                    ((C1281800jLr) interfaceC1281820jLt).LIZ.LJI.LIZJ = 0L;
                    return;
                }
                return;
            }
            InterfaceC1281820jLt interfaceC1281820jLt2 = this.LIZ.LIZIZ;
            if (interfaceC1281820jLt2 == null) {
                return;
            }
            C1281800jLr c1281800jLr = (C1281800jLr) interfaceC1281820jLt2;
            TTVideoEngineLog.i("PlayerMetrics", "onStatePowerDisconnected");
            c1281800jLr.LIZ.LJI.LIZJ = System.currentTimeMillis();
            C1281740jLl c1281740jLl = c1281800jLr.LIZ;
            c1281740jLl.LJI.LIZ = C2371431Hla.LIZ(c1281740jLl.LIZ);
            c1281800jLr.LIZ.LJI.getClass();
        }
    };
    public InterfaceC1281820jLt LIZIZ;
    public boolean LIZJ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0jLm] */
    public C1281790jLq(Context context) {
    }
}
