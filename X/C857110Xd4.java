package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.oscar.common.constant.NetStatusType;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0Xd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857110Xd4 implements InterfaceC857020Xcv {
    public final C857100Xd3 LIZ;
    public final ConnectivityManager LIZIZ;

    public final NetworkInfo LIZIZ() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(this.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.ne.ConnectivityLegacy", "gact2neti", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC857020Xcv
    public final void LIZ() {
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        Context context = C0WE2.LIZIZ;
        if (context != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.LIZ, intentFilter);
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.b.os.com.ut.ap.ContextExtensionsKt", "registerReceiverSafe", "android/os/RemoteException", ProfileManager.VERSION);
                LLog.LIZJ("ContextExt", "Failed to register receiver", e);
            } catch (IllegalArgumentException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.os.com.ut.ap.ContextExtensionsKt", "registerReceiverSafe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                LLog.LIZJ("ContextExt", "Failed to register receiver", e2);
            } catch (SecurityException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.os.com.ut.ap.ContextExtensionsKt", "registerReceiverSafe", "java/lang/SecurityException", ProfileManager.VERSION);
                LLog.LIZJ("ContextExt", "Failed to register receiver", e3);
            }
        }
    }

    public final NetStatusType LIZJ() {
        NetworkInfo networkInfoLIZIZ = LIZIZ();
        if (networkInfoLIZIZ != null && networkInfoLIZIZ.isConnectedOrConnecting()) {
            if (networkInfoLIZIZ.getType() != 0) {
                return NetStatusType.NETWORK_STATUS_DATA;
            }
            int subtype = networkInfoLIZIZ.getSubtype();
            if (subtype != 20) {
                switch (subtype) {
                }
                return NetStatusType.NETWORK_STATUS_DATA;
            }
            return NetStatusType.NETWORK_STATUS_5G;
        }
        return NetStatusType.NETWORK_STATUS_DATA;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Xd3] */
    public C857110Xd4(ConnectivityManager connectivityManager, final C856960Xcp c856960Xcp) {
        this.LIZIZ = connectivityManager;
        this.LIZ = new BroadcastReceiver(c856960Xcp) { // from class: X.0Xd3
            public final InterfaceC856970Xcq LIZ;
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
                boolean zIsConnectedOrConnecting;
                NetStatusType netStatusTypeLIZJ;
                Integer numValueOf;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                InterfaceC856970Xcq interfaceC856970Xcq = this.LIZ;
                if (interfaceC856970Xcq != null) {
                    NetworkInfo networkInfoLIZIZ = this.LIZIZ.LIZIZ();
                    if (networkInfoLIZIZ != null) {
                        zIsConnectedOrConnecting = networkInfoLIZIZ.isConnectedOrConnecting();
                    } else {
                        zIsConnectedOrConnecting = false;
                    }
                    C857110Xd4 c857110Xd4 = this.LIZIZ;
                    NetworkInfo networkInfoLIZIZ2 = c857110Xd4.LIZIZ();
                    if (networkInfoLIZIZ2 != null && (numValueOf = Integer.valueOf(networkInfoLIZIZ2.getType())) != null) {
                        if (numValueOf.intValue() == 1) {
                            netStatusTypeLIZJ = NetStatusType.NETWORK_STATUS_WIFI;
                        } else if (numValueOf.intValue() != 9 && numValueOf.intValue() == 17) {
                            netStatusTypeLIZJ = NetStatusType.NETWORK_STATUS_VPN;
                        } else {
                            netStatusTypeLIZJ = c857110Xd4.LIZJ();
                        }
                    } else {
                        netStatusTypeLIZJ = NetStatusType.NETWORK_STATUS_NOT_REACHABLE;
                    }
                    interfaceC856970Xcq.LIZ(zIsConnectedOrConnecting, netStatusTypeLIZJ);
                }
            }

            {
                this.LIZ = c856960Xcp;
            }
        };
    }
}
