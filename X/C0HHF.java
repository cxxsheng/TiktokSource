package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0HHF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHF implements C0HHH {
    public final C0HHD LIZ = new C0HHD();
    public final C438190H0c LIZIZ = new BroadcastReceiver() { // from class: X.0H0c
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
            if (!isInitialStickyBroadcast() && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                C1A3U c1a3uLJ = C1A3U.LJ();
                c1a3uLJ.getClass();
                Message messageObtain = Message.obtain();
                messageObtain.obj = c1a3uLJ;
                messageObtain.what = 6;
                C1A3U.v.sendMessage(messageObtain);
            }
        }
    };
}
