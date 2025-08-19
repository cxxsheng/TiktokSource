package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.livelite.network.NetworkUtils;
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

/* renamed from: X.0Gyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437480Gyt extends BroadcastReceiver {
    public WeakReference<Context> LIZ;
    public NetworkUtils.NetworkType LIZIZ = NetworkUtils.NetworkType.NONE;
    public final List<WeakReference<InterfaceC280590AsQ>> LIZJ = new ArrayList();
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
        InterfaceC280590AsQ interfaceC280590AsQ;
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
            NetworkUtils.NetworkType networkType = this.LIZIZ;
            NetworkUtils.NetworkType networkTypeLIZ = NetworkUtils.LIZ(context);
            this.LIZIZ = networkTypeLIZ;
            List<WeakReference<InterfaceC280590AsQ>> list = this.LIZJ;
            if (list != null && networkType != networkTypeLIZ) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Reference reference = (Reference) it.next();
                    if (reference != null && (interfaceC280590AsQ = (InterfaceC280590AsQ) reference.get()) != null) {
                        interfaceC280590AsQ.LIZ(this.LIZIZ);
                    }
                }
            }
        }
    }
}
