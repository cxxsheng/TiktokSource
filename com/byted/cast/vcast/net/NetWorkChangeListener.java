package com.byted.cast.vcast.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import com.byted.cast.vcast.server.LogLevel;
import com.byted.cast.vcast.server.NativeServer;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes41.dex */
public class NetWorkChangeListener extends BroadcastReceiver {
    public AsyncContext _async_context;
    public NativeServer mNativeServer;
    public NetWorkCallBack mNetWorkCallBack;

    public interface NetWorkCallBack {
        void onNetWorkConnected();

        void onNetWorkDisConnected();
    }

    private String getConnectionType(int i) {
        return i == 0 ? "3G " : i == 1 ? "WIFI " : "";
    }

    public void com_byted_cast_vcast_net_NetWorkChangeListener_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_byted_cast_vcast_net_NetWorkChangeListener_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_byted_cast_vcast_net_NetWorkChangeListener_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public void setNetWorkCallBack(NetWorkCallBack netWorkCallBack) {
        this.mNetWorkCallBack = netWorkCallBack;
    }

    public NetWorkChangeListener(NativeServer nativeServer) {
        this.mNativeServer = nativeServer;
    }

    public void com_byted_cast_vcast_net_NetWorkChangeListener__onReceive$___twin___(Context context, Intent intent) {
        NetworkInfo networkInfo;
        int intExtra = 0;
        if ("android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction())) {
            intExtra = intent.getIntExtra("wifi_state", 0);
        }
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && (networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo")) != null) {
            if (NetworkInfo.State.CONNECTED == networkInfo.getState() && networkInfo.isAvailable()) {
                if (networkInfo.getType() == 1 || networkInfo.getType() == 0) {
                    NativeServer nativeServer = this.mNativeServer;
                    LogLevel logLevel = LogLevel.LL_INFO;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(getConnectionType(networkInfo.getType()));
                    sb.append("connect state:");
                    sb.append(intExtra);
                    nativeServer.logger(logLevel, "NetWorkChangeListener", StringBuilderCache.release(sb));
                    this.mNetWorkCallBack.onNetWorkConnected();
                    return;
                }
                return;
            }
            NativeServer nativeServer2 = this.mNativeServer;
            LogLevel logLevel2 = LogLevel.LL_ERROR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getConnectionType(networkInfo.getType()));
            sb2.append("disconnect state:");
            sb2.append(intExtra);
            nativeServer2.logger(logLevel2, "NetWorkChangeListener", StringBuilderCache.release(sb2));
            this.mNetWorkCallBack.onNetWorkDisConnected();
        }
    }

    public static void com_byted_cast_vcast_net_NetWorkChangeListener_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(NetWorkChangeListener netWorkChangeListener, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_byted_cast_vcast_net_NetWorkChangeListener_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(netWorkChangeListener, context, intent);
    }

    public static void com_byted_cast_vcast_net_NetWorkChangeListener_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(NetWorkChangeListener netWorkChangeListener, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        netWorkChangeListener.com_byted_cast_vcast_net_NetWorkChangeListener__onReceive$___twin___(context, intent);
    }
}
