package com.byted.cast.common.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import com.byted.cast.common.CastLogger;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushClient;

/* loaded from: classes41.dex */
public class NetworkChangeReceiver {
    public static final String TAG = "NetworkChangeReceiver";
    public boolean isRegistered;
    public Context mContext;
    public final CastLogger mLogger;
    public ConnectivityManager mManager;
    public ConnectivityManager.NetworkCallback mNetworkCallback;
    public BroadcastReceiver mNetworkChangeReceiver;
    public NetworkChangeListener mNetworkChangedListener;

    public interface NetworkChangeListener {
        void onAvailable(Network network);

        void onLost(Network network);

        void onReceive(Context context, Intent intent);
    }

    public void unRegister() {
        if (!this.isRegistered) {
            this.mLogger.w(TAG, "no need unregister network callback");
            return;
        }
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        castLogger.i(str, "unRegister network callback");
        this.isRegistered = false;
        ConnectivityManager connectivityManager = this.mManager;
        if (connectivityManager == null) {
            this.mLogger.i(str, "mManager is null");
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(this.mNetworkCallback);
            this.mNetworkCallback = null;
        } catch (Throwable unused) {
        }
    }

    public void register() {
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        castLogger.i(str, MiPushClient.COMMAND_REGISTER);
        if (this.isRegistered) {
            this.mLogger.w(str, "already registered");
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            if (this.mManager == null) {
                this.mLogger.i(str, "mManager is null");
                return;
            }
            try {
                this.mManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(15).build(), this.mNetworkCallback);
            } catch (Throwable th) {
                CastLogger castLogger2 = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register failed, ");
                sb.append(th.getMessage());
                castLogger2.e(str2, StringBuilderCache.release(sb));
                return;
            }
        } else {
            try {
                this.mManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), this.mNetworkCallback);
            } catch (Throwable th2) {
                CastLogger castLogger3 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("register failed, ");
                sb2.append(th2.getMessage());
                castLogger3.e(str3, StringBuilderCache.release(sb2));
                return;
            }
        }
        this.isRegistered = true;
    }

    /* renamed from: com.byted.cast.common.network.NetworkChangeReceiver$2, reason: invalid class name */
    public class AnonymousClass2 extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_byted_cast_common_network_NetworkChangeReceiver$2_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_byted_cast_common_network_NetworkChangeReceiver$2_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_byted_cast_common_network_NetworkChangeReceiver$2_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public AnonymousClass2() {
        }

        public void com_byted_cast_common_network_NetworkChangeReceiver$2__onReceive$___twin___(Context context, Intent intent) {
            NetworkChangeReceiver.this.mLogger.d(NetworkChangeReceiver.TAG, "network changed");
            NetworkChangeListener networkChangeListener = NetworkChangeReceiver.this.mNetworkChangedListener;
            if (networkChangeListener != null) {
                networkChangeListener.onReceive(context, intent);
            }
        }

        public static void com_byted_cast_common_network_NetworkChangeReceiver$2_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass2 anonymousClass2, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_byted_cast_common_network_NetworkChangeReceiver$2_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass2, context, intent);
        }

        public static void com_byted_cast_common_network_NetworkChangeReceiver$2_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass2 anonymousClass2, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            anonymousClass2.com_byted_cast_common_network_NetworkChangeReceiver$2__onReceive$___twin___(context, intent);
        }
    }

    public NetworkChangeReceiver(Context context, NetworkChangeListener networkChangeListener) {
        CastLogger castLogger = CastLogger.getInstance();
        this.mLogger = castLogger;
        String str = TAG;
        castLogger.i(str, "init");
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mNetworkChangedListener = networkChangeListener;
        this.mManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
        castLogger.i(str, "api level >= 21");
        this.mNetworkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.byted.cast.common.network.NetworkChangeReceiver.1
            public AsyncContext _async_context;

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_byted_cast_common_network_NetworkChangeReceiver$1_fork_by_transmit_onAvailable(network);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_byted_cast_common_network_NetworkChangeReceiver$1_fork_by_transmit_onAvailable(Network network) {
                super.onAvailable(network);
                NetworkChangeReceiver.this.mLogger.i(NetworkChangeReceiver.TAG, "onAvailable");
                NetworkChangeListener networkChangeListener2 = NetworkChangeReceiver.this.mNetworkChangedListener;
                if (networkChangeListener2 != null) {
                    networkChangeListener2.onAvailable(network);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                NetworkChangeReceiver.this.mLogger.i(NetworkChangeReceiver.TAG, "onLost");
                NetworkChangeListener networkChangeListener2 = NetworkChangeReceiver.this.mNetworkChangedListener;
                if (networkChangeListener2 != null) {
                    networkChangeListener2.onLost(network);
                }
            }
        };
    }
}
