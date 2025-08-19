package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.19sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21719919sg {
    public static volatile C21719919sg LIZLLL = new C21719919sg();
    public boolean LIZ;
    public final Set<Network> LIZIZ = new HashSet();
    public Context LIZJ;

    public final boolean LIZJ() {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        C20317814Vh c20317814Vh = C2335721GOh.LJIIJJI().LIZJ;
        if (c20317814Vh != null && c20317814Vh.LIZJ) {
            return !((HashSet) this.LIZIZ).isEmpty();
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.LIZJ.getSystemService("connectivity");
            if (connectivityManager == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.adtracker.uti.NetworkManager", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public final void LIZ() {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        int type;
        C20317814Vh c20317814Vh = C2335721GOh.LJIIJJI().LIZJ;
        if (c20317814Vh != null && c20317814Vh.LIZJ) {
            if (((HashSet) this.LIZIZ).isEmpty()) {
            }
        } else if (!LIZJ()) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) this.LIZJ.getSystemService("connectivity");
        if (connectivityManager != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected() && (type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) != 1 && type == 0) {
            switch (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                case 18:
                case 20:
                    break;
                case 19:
                default:
                    String subtypeName = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtypeName();
                    if (!subtypeName.equalsIgnoreCase("TD-SCDMA") && !subtypeName.equalsIgnoreCase("WCDMA")) {
                        subtypeName.equalsIgnoreCase("CDMA2000");
                        break;
                    }
                    break;
            }
        }
    }

    public final synchronized void LIZIZ(Context context) {
        this.LIZJ = context;
        C20317814Vh c20317814Vh = C2335721GOh.LJIIJJI().LIZJ;
        if (c20317814Vh != null && c20317814Vh.LIZJ && !this.LIZ) {
            int i = Build.VERSION.SDK_INT;
            ConnectivityManager connectivityManager = (ConnectivityManager) C2335721GOh.LJIIJJI().LIZIZ.getSystemService("connectivity");
            if (connectivityManager == null) {
                C2335721GOh.LJIIJJI().LIZJ.LIZJ = false;
                return;
            }
            NetworkRequest.Builder builderAddCapability = new NetworkRequest.Builder().addTransportType(0).addTransportType(1).addCapability(12);
            if (i >= 28) {
                builderAddCapability.addCapability(21);
            }
            builderAddCapability.addCapability(16);
            try {
                connectivityManager.registerNetworkCallback(builderAddCapability.build(), new ConnectivityManager.NetworkCallback() { // from class: X.19sh
                    public AsyncContext _async_context;

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onAvailable(Network network) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(network);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onUnavailable() {
                        super.onUnavailable();
                        ((HashSet) this.LIZ.LIZIZ).clear();
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onLost(Network network) {
                        super.onLost(network);
                        this.LIZ.LIZLLL(network);
                    }

                    public final void LIZ(Network network) {
                        String str;
                        super.onAvailable(network);
                        C21719919sg c21719919sg = this.LIZ;
                        boolean zIsEmpty = ((HashSet) c21719919sg.LIZIZ).isEmpty();
                        Iterator it = ((HashSet) c21719919sg.LIZIZ).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((Network) it.next()).equals(network)) {
                                    break;
                                }
                            } else {
                                ((HashSet) c21719919sg.LIZIZ).add(network);
                                break;
                            }
                        }
                        boolean z = !((HashSet) c21719919sg.LIZIZ).isEmpty();
                        if (zIsEmpty && z) {
                            for (final AbstractC2335801GOp abstractC2335801GOp : ((ConcurrentHashMap) C2335721GOh.LJIIJJI().LIZLLL.LIZ).values()) {
                                if (abstractC2335801GOp != null) {
                                    C21720219sj.LIZ(new C02K2() { // from class: X.19si
                                        public CallbackRunnable _d_p;

                                        @Override // X.C02K1
                                        public final void LIZ() {
                                            abstractC2335801GOp.LIZLLL();
                                        }
                                    });
                                }
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onNetworkAvailable: ");
                        sb.append(network.toString());
                        if (zIsEmpty && z) {
                            str = ". network become available!!!";
                        } else {
                            str = "";
                        }
                        sb.append(str);
                        StringBuilderCache.release(sb);
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onLosing(Network network, int i2) {
                        super.onLosing(network, i2);
                        this.LIZ.LIZLLL(network);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLosing:");
                        sb.append(network.toString());
                        StringBuilderCache.release(sb);
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.adtracker.uti.NetworkManager", "in", "java/lang/Exception", ProfileManager.VERSION);
                C2335721GOh.LJIIJJI().LIZJ.LIZJ = false;
            }
            this.LIZ = true;
        }
    }

    public final void LIZLLL(Network network) {
        String str;
        boolean z = !((HashSet) this.LIZIZ).isEmpty();
        Iterator it = ((HashSet) this.LIZIZ).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Network network2 = (Network) it.next();
            if (network2.equals(network)) {
                ((HashSet) this.LIZIZ).remove(network2);
                break;
            }
        }
        boolean zIsEmpty = ((HashSet) this.LIZIZ).isEmpty();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkUnavailable: ");
        sb.append(network.toString());
        if (z && zIsEmpty) {
            str = ". network become lost!!!";
        } else {
            str = "";
        }
        sb.append(str);
        StringBuilderCache.release(sb);
    }
}
