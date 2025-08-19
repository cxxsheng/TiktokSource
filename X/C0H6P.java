package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.live.core.utils.NetworkUtils;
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

/* renamed from: X.0H6P, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H6P extends BroadcastReceiver {
    public WeakReference<Context> LIZ;
    public NetworkUtils.NetworkType LIZIZ = NetworkUtils.NetworkType.NONE;
    public final Map<WeakReference<AnonymousClass0719>, Cert> LIZJ = new HashMap();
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
                AnonymousClass0719 anonymousClass0719 = (AnonymousClass0719) ((Reference) entry.getKey()).get();
                if (anonymousClass0719 != null) {
                    NetworkUtils.NetworkType networkTypeLIZIZ = NetworkUtils.LIZIZ(context, (Cert) entry.getValue());
                    this.LIZIZ = networkTypeLIZIZ;
                    if (networkType != networkTypeLIZIZ) {
                        anonymousClass0719.onNetworkTypeChange(networkTypeLIZIZ);
                    }
                }
            }
        }
    }
}
