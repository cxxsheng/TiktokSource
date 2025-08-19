package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13SR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13SR {
    public static ConnectivityManager LIZ;
    public static final TransmitHandler LIZIZ;
    public static final List<Function1<C13SZ, Unit>> LIZJ;
    public static C13SZ LIZLLL;
    public static Boolean LJ;
    public static C13SW LJFF;
    public static C13SU LJI;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NetConnectManager_<clinit>_mainHandler");
        LIZIZ = transmitHandler;
        LIZJ = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.13SW, android.net.ConnectivityManager$NetworkCallback] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.13SU, android.content.BroadcastReceiver] */
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (Build.VERSION.SDK_INT >= 24) {
            ?? r1 = new ConnectivityManager.NetworkCallback() { // from class: X.13SW
                public AsyncContext _async_context;

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(Network network) {
                    Intrinsics.checkNotNullParameter(network, "network");
                    super.onLost(network);
                    ConnectivityManager connectivityManager = C13SR.LIZ;
                    C13SR.LIZLLL = C20054613Sb.LIZIZ;
                    C13SR.LIZIZ.postDelayed(new Runnable() { // from class: X.13SX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (Intrinsics.areEqual(C13SR.LIZLLL, C20054613Sb.LIZIZ) && Intrinsics.areEqual(C13SR.LJ, Boolean.TRUE)) {
                                C13SR.LJ = Boolean.FALSE;
                                Iterator<Function1<C13SZ, Unit>> it = C13SR.LIZJ.iterator();
                                while (it.hasNext()) {
                                    it.next().invoke(C20054613Sb.LIZIZ);
                                }
                            }
                        }
                    }, 500L);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onCapabilitiesChanged(Network network, final NetworkCapabilities networkCapabilities) {
                    Intrinsics.checkNotNullParameter(network, "network");
                    Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
                    super.onCapabilitiesChanged(network, networkCapabilities);
                    C13SR.LIZIZ.post(new Runnable() { // from class: X.13SV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C13SZ c13sz;
                            boolean zHasCapability = networkCapabilities.hasCapability(16);
                            boolean zHasTransport = networkCapabilities.hasTransport(0);
                            boolean zHasTransport2 = networkCapabilities.hasTransport(1);
                            if (zHasCapability) {
                                if (zHasTransport) {
                                    c13sz = C20054513Sa.LIZIZ;
                                } else if (zHasTransport2) {
                                    c13sz = C20054713Sc.LIZIZ;
                                } else {
                                    c13sz = C20054613Sb.LIZIZ;
                                }
                                Boolean bool = C13SR.LJ;
                                if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                                    C13SR.LJ = Boolean.TRUE;
                                }
                                if (!Intrinsics.areEqual(C13SR.LIZLLL, c13sz)) {
                                    C13SR.LIZLLL = c13sz;
                                    Iterator<Function1<C13SZ, Unit>> it = C13SR.LIZJ.iterator();
                                    while (it.hasNext()) {
                                        it.next().invoke(c13sz);
                                    }
                                }
                            }
                        }
                    });
                }
            };
            ConnectivityManager connectivityManager = LIZ;
            if (connectivityManager != 0) {
                connectivityManager.registerDefaultNetworkCallback(r1);
            }
            LJFF = r1;
            return;
        }
        ?? r2 = new BroadcastReceiver() { // from class: X.13SU
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context2, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public static void LIZ(Context context2, Intent intent) {
                ConnectivityManager connectivityManager2;
                NetworkInfo[] allNetworkInfo;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                if (context2 != null && (connectivityManager2 = (ConnectivityManager) context2.getSystemService(ConnectivityManager.class)) != null && (allNetworkInfo = connectivityManager2.getAllNetworkInfo()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (NetworkInfo networkInfo : allNetworkInfo) {
                        if ((networkInfo.getType() == 0 || networkInfo.getType() == 1) && networkInfo.isConnected()) {
                            arrayList.add(networkInfo);
                        }
                    }
                    NetworkInfo networkInfo2 = (NetworkInfo) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                    if (networkInfo2 != null) {
                        Boolean bool = C13SR.LJ;
                        if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                            C13SR.LJ = Boolean.TRUE;
                        }
                        int type = networkInfo2.getType();
                        C13SZ c13sz = C20054513Sa.LIZIZ;
                        if (type != 0) {
                            c13sz = C20054713Sc.LIZIZ;
                            if (type != 1) {
                                c13sz = C20054613Sb.LIZIZ;
                            }
                        }
                        if (!Intrinsics.areEqual(c13sz, C13SR.LIZLLL)) {
                            C13SR.LIZLLL = c13sz;
                            Iterator it = ((ArrayList) C13SR.LIZJ).iterator();
                            while (it.hasNext()) {
                                ((Function1) it.next()).invoke(c13sz);
                            }
                            return;
                        }
                        return;
                    }
                }
                ConnectivityManager connectivityManager3 = C13SR.LIZ;
                C13SR.LIZLLL = C20054613Sb.LIZIZ;
                C13SR.LIZIZ.postDelayed(new Runnable() { // from class: X.13SY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (Intrinsics.areEqual(C13SR.LIZLLL, C20054613Sb.LIZIZ) && Intrinsics.areEqual(C13SR.LJ, Boolean.TRUE)) {
                            C13SR.LJ = Boolean.FALSE;
                            Iterator<Function1<C13SZ, Unit>> it2 = C13SR.LIZJ.iterator();
                            while (it2.hasNext()) {
                                it2.next().invoke(C20054613Sb.LIZIZ);
                            }
                        }
                    }
                }, 500L);
            }
        };
        LJI = r2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, r2, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }
}
