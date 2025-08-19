package anet.channel.status;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import anet.channel.util.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class c extends ConnectivityManager.NetworkCallback {
    public AsyncContext _async_context;

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            anet_channel_status_c_fork_by_transmit_onAvailable(network);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
    }

    public void anet_channel_status_c_fork_by_transmit_onAvailable(Network network) {
        ALog.i("awcn.NetworkStatusMonitor", "network onAvailable", null, new Object[0]);
        b.a = true;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        ALog.i("awcn.NetworkStatusMonitor", "network onLost", null, new Object[0]);
        b.a = false;
    }
}
