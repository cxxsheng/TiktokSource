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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21719719se extends C20436214r7 implements InterfaceC20439314rc {
    public final Function1<Boolean, Unit> LIZIZ;
    public final C21719819sf LIZJ;

    @Override // X.InterfaceC20439314rc
    public final void unregister(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Object systemService = appContext.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).unregisterNetworkCallback(this.LIZJ);
    }

    @Override // X.InterfaceC20439314rc
    public final void LIZLLL(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Object systemService = appContext.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build(), this.LIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.19sf] */
    public C21719719se(Function1<? super Boolean, Unit> networkCallback, InterfaceC20437014rF pigeonExtendContext) {
        super(pigeonExtendContext);
        Intrinsics.checkNotNullParameter(networkCallback, "networkCallback");
        Intrinsics.checkNotNullParameter(pigeonExtendContext, "pigeonExtendContext");
        this.LIZIZ = networkCallback;
        this.LIZJ = new ConnectivityManager.NetworkCallback() { // from class: X.19sf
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
                this.LIZ.LIZ().alogi("imsdk_extend", "monitorNetChange onUnavailable", null);
                this.LIZ.LIZIZ.invoke(Boolean.FALSE);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                this.LIZ.LIZ().alogi("imsdk_extend", "monitorNetChange onLost", null);
                super.onLost(network);
                this.LIZ.LIZIZ.invoke(Boolean.FALSE);
            }

            public final void LIZ(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                super.onAvailable(network);
                C21719719se c21719719se = this.LIZ;
                try {
                    Unit unit = null;
                    c21719719se.LIZ().alogi("imsdk_extend", "monitorNetChange onAvailable", null);
                    Context context = c21719719se.getContext();
                    if (context != null) {
                        boolean z = false;
                        try {
                            Object systemService = context.getSystemService("connectivity");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
                            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                                    z = true;
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.cli.net26.net40", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        c21719719se.LIZIZ.invoke(Boolean.valueOf(z));
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.imc14.im.mul11.ims3.cli.net26.NetListenerHighVersion$listener$1", "com_ss_android_ecom_pigeon_imcloudproxy_impl_multi_imsdk_extend_client_netlistener_NetListenerHighVersion$listener$1_fork_by_transmit_onAvailable", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }
}
