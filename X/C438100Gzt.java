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
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Gzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438100Gzt extends BroadcastReceiver {
    public WeakReference<Context> LIZ;
    public int LIZIZ;
    public final List<WeakReference<InterfaceC438110Gzu>> LIZJ = new ArrayList();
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

    public final void LIZ(Context context, Intent intent) {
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
        if (intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            int i = this.LIZIZ;
            int iLIZ = C453660Hjt.LIZ(context, "bpea-format_formatplayfragment_get_network_type");
            this.LIZIZ = iLIZ;
            List<WeakReference<InterfaceC438110Gzu>> list = this.LIZJ;
            if (list != null && i != iLIZ) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Reference reference = (Reference) it.next();
                    if (reference != null) {
                        ((InterfaceC438110Gzu) reference.get()).LJIILJJIL(this.LIZIZ);
                    }
                }
            }
        }
    }
}
