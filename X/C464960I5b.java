package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.telephony.TelephonyManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0I5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464960I5b {
    public final Context LIZ;
    public C0I5D LIZIZ;
    public volatile boolean LIZJ;
    public volatile String LIZLLL;
    public C0I5E LJ;
    public final PthreadHandlerThreadV2 LJFF = new PthreadHandlerThreadV2("kite-network-type-monitor-thread");
    public HandlerC464950I5a LJI;
    public TransmitHandler LJII;

    public static int LIZ(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102048, telephonyManager)) {
            return telephonyManager.getSimState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102048, telephonyManager, objArr)) {
            return telephonyManager.getSimState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1720797491);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }

    public final void LIZIZ() {
        ((ConnectivityManager) this.LIZ.getSystemService("connectivity")).registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).addTransportType(0).build(), new ConnectivityManager.NetworkCallback() { // from class: X.0I5r
            public AsyncContext _async_context;

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    C0HQY.LIZLLL("[network_monitor] ", "onAvailable# 网络状态发生变化，开始回调~~~");
                    HandlerC464950I5a handlerC464950I5a = this.LIZ.LJI;
                    if (handlerC464950I5a != null) {
                        handlerC464950I5a.sendEmptyMessage(1);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                C0HQY.LIZLLL("[network_monitor] ", "onLost# 网络状态发生变化，开始回调~~~");
                HandlerC464950I5a handlerC464950I5a = this.LIZ.LJI;
                if (handlerC464950I5a != null) {
                    handlerC464950I5a.sendEmptyMessage(1);
                }
            }
        });
    }

    public C464960I5b(Context context) {
        this.LIZ = context;
    }
}
