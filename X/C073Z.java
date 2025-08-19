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

/* renamed from: X.073Z, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C073Z {
    public final C438280H0l LIZ = new BroadcastReceiver() { // from class: X.0H0l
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
            if (this.LIZIZ.LIZIZ != null) {
                if ("android.intent.action.SCREEN_ON".equals(action)) {
                    this.LIZIZ.LIZIZ.onScreenOn();
                } else if ("android.intent.action.SCREEN_OFF".equals(this.LIZ)) {
                    this.LIZIZ.LIZIZ.onScreenOff();
                } else {
                    if (!"android.intent.action.USER_PRESENT".equals(this.LIZ)) {
                        return;
                    }
                    this.LIZIZ.LIZIZ.LIZ();
                }
            }
        }
    };
    public InterfaceC438290H0m LIZIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0H0l] */
    public C073Z(Context context) {
    }
}
