package X;

import O.O;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.TelephonyManager;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.common.constant.NetStatusType;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0Xd5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857120Xd5 implements InterfaceC857020Xcv {
    public final C857130Xd6 LIZ;
    public final ConnectivityManager LIZIZ;

    @Override // X.InterfaceC857020Xcv
    public final void LIZ() {
        this.LIZIZ.registerDefaultNetworkCallback(this.LIZ);
    }

    public final NetStatusType LIZJ() {
        NetworkCapabilities networkCapabilities;
        try {
            Network networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(this.LIZIZ);
            if (networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork != null && (networkCapabilities = this.LIZIZ.getNetworkCapabilities(networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork)) != null) {
                if (networkCapabilities.hasTransport(1)) {
                    return NetStatusType.NETWORK_STATUS_WIFI;
                }
                if (networkCapabilities.hasTransport(3)) {
                    return LIZIZ();
                }
                if (networkCapabilities.hasTransport(0)) {
                    return LIZIZ();
                }
                if (networkCapabilities.hasTransport(4)) {
                    return NetStatusType.NETWORK_STATUS_VPN;
                }
                return NetStatusType.NETWORK_STATUS_NOT_REACHABLE;
            }
            return NetStatusType.NETWORK_STATUS_NOT_REACHABLE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.ne.ConnectivityApi24", "retrieveNetworkAccessState", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("ConnectivityApi24", O.C("retrieveNetworkAccessState failed ", th.getMessage()), new Object[0]);
            return NetStatusType.NETWORK_STATUS_NOT_REACHABLE;
        }
    }

    public final NetStatusType LIZIZ() {
        TelephonyManager telephonyManager;
        Integer numValueOf;
        Context context = C0WE2.LIZIZ;
        if (context != null) {
            try {
                Object systemService = context.getSystemService("phone");
                if (!(systemService instanceof TelephonyManager)) {
                    systemService = null;
                }
                telephonyManager = (TelephonyManager) systemService;
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.os.com.ut.ap.ContextExtensionsKt", "getTelephonyManagerFrom", "java/lang/RuntimeException", ProfileManager.VERSION);
                telephonyManager = null;
            }
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0 && telephonyManager != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getDataNetworkType(telephonyManager))) != null) {
                if (numValueOf.intValue() == 0) {
                    return NetStatusType.NETWORK_STATUS_DATA;
                }
                if (numValueOf.intValue() != 1 && numValueOf.intValue() != 4 && numValueOf.intValue() != 2 && numValueOf.intValue() != 7 && numValueOf.intValue() != 11) {
                    if (numValueOf.intValue() != 6 && numValueOf.intValue() != 3 && numValueOf.intValue() != 5 && numValueOf.intValue() != 8 && numValueOf.intValue() != 9 && numValueOf.intValue() != 10 && numValueOf.intValue() != 12 && numValueOf.intValue() != 14 && numValueOf.intValue() != 15) {
                        if (numValueOf.intValue() == 13) {
                            return NetStatusType.NETWORK_STATUS_4G;
                        }
                        if (numValueOf.intValue() == 20) {
                            return NetStatusType.NETWORK_STATUS_5G;
                        }
                    } else {
                        return NetStatusType.NETWORK_STATUS_3G;
                    }
                } else {
                    return NetStatusType.NETWORK_STATUS_2G;
                }
            }
            return NetStatusType.NETWORK_STATUS_DATA;
        }
        return NetStatusType.NETWORK_STATUS_DATA;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Xd6] */
    public C857120Xd5(ConnectivityManager connectivityManager, final C856960Xcp c856960Xcp) {
        this.LIZIZ = connectivityManager;
        this.LIZ = new ConnectivityManager.NetworkCallback(c856960Xcp) { // from class: X.0Xd6
            public final InterfaceC856970Xcq LIZ;
            public AsyncContext _async_context;

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onUnavailable() {
                super.onUnavailable();
                InterfaceC856970Xcq interfaceC856970Xcq = this.LIZ;
                if (interfaceC856970Xcq != null) {
                    interfaceC856970Xcq.LIZ(false, this.LIZIZ.LIZJ());
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    super.onAvailable(network);
                    InterfaceC856970Xcq interfaceC856970Xcq = this.LIZ;
                    if (interfaceC856970Xcq != null) {
                        interfaceC856970Xcq.LIZ(true, this.LIZIZ.LIZJ());
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                this.LIZ = c856960Xcp;
            }
        };
    }
}
