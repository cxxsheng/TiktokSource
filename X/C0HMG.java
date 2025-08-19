package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0HMG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HMG {
    public static volatile C0HMG LJ;
    public final ConnectivityManager LIZ;
    public Network LIZIZ;
    public C0HMH LIZJ;
    public boolean LIZLLL;

    public final synchronized void LIZJ() {
        C0HMH c0hmh;
        ConnectivityManager connectivityManager = this.LIZ;
        if (connectivityManager == null) {
            return;
        }
        try {
            c0hmh = this.LIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.ut.net4", "unregisterNetwork", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (c0hmh == null) {
            return;
        }
        connectivityManager.unregisterNetworkCallback(c0hmh);
        this.LIZJ = null;
        this.LIZIZ = null;
    }

    public C0HMG(Context context) {
        try {
            this.LIZ = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.ut.net4", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static C0HMG LIZ(Context context) {
        if (LJ == null) {
            synchronized (C0HMG.class) {
                if (LJ == null) {
                    LJ = new C0HMG(context);
                }
            }
        }
        return LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0HMH, android.net.ConnectivityManager$NetworkCallback, java.lang.Object] */
    public final void LIZIZ(final C0HMK c0hmk) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo;
        ConnectivityManager connectivityManager = this.LIZ;
        if (connectivityManager == null) {
            c0hmk.LIZ(null);
            return;
        }
        Network network = this.LIZIZ;
        if (network != null && !this.LIZLLL && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, network)) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.isAvailable()) {
            c0hmk.LIZ(this.LIZIZ);
            return;
        }
        C0HMH c0hmh = this.LIZJ;
        if (c0hmh != null) {
            try {
                this.LIZ.unregisterNetworkCallback(c0hmh);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.ut.net4", "requestCellular", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZJ = null;
            }
        }
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(0).build();
        ?? r1 = new ConnectivityManager.NetworkCallback() { // from class: X.0HMH
            public AsyncContext _async_context;

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(network2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network2) {
                this.LIZIZ.LIZLLL = true;
            }

            public final void LIZ(Network network2) {
                try {
                    this.LIZIZ.LIZIZ = network2;
                    c0hmk.LIZ(network2);
                    this.LIZIZ.LIZLLL = false;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ad.com.uaid.identity.ut.NetworkUtils$1", "com_bytedance_ad_common_uaid_identity_utils_NetworkUtils$1_fork_by_transmit_onAvailable", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZIZ.LIZIZ = null;
                    c0hmk.LIZ(null);
                }
            }
        };
        this.LIZJ = r1;
        try {
            ConnectivityManager connectivityManager2 = this.LIZ;
            CallbackContextCarrier.captureAndSet(r1);
            connectivityManager2.requestNetwork(networkRequestBuild, (ConnectivityManager.NetworkCallback) r1);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ad.com.uaid.identity.ut.net4", "requestCellular", "java/lang/Exception", ProfileManager.VERSION);
            c0hmk.LIZ(null);
        }
    }
}
