package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0H6Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H6Q extends BroadcastReceiver {
    public WeakReference<Context> LIZ;
    public NetworkUtils.NetworkType LIZIZ = NetworkUtils.NetworkType.NONE;
    public final Map<WeakReference<C0H6R>, Cert> LIZJ = new HashMap();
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

    static {
        TokenCert.with("bpea-livenetworkbroadcastceceiver_get_network_type");
    }

    public final void LIZIZ(C0H6R c0h6r) {
        for (Map.Entry entry : ((HashMap) this.LIZJ).entrySet()) {
            if (c0h6r.equals(((Reference) entry.getKey()).get())) {
                ((HashMap) this.LIZJ).remove(entry.getKey());
                return;
            }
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
            NetworkUtils.NetworkType networkType = this.LIZIZ;
            for (Map.Entry entry : ((HashMap) this.LIZJ).entrySet()) {
                C0H6R c0h6r = (C0H6R) ((Reference) entry.getKey()).get();
                if (c0h6r != null) {
                    NetworkUtils.NetworkType networkTypeLIZIZ = NetworkUtils.LIZIZ(context, (Cert) entry.getValue());
                    this.LIZIZ = networkTypeLIZIZ;
                    if (networkType != networkTypeLIZIZ) {
                        c0h6r.LIZ(networkTypeLIZIZ);
                    }
                }
            }
        }
    }
}
