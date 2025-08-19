package X;

import O.O;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0I5S, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I5S {
    public static Network LIZ;

    public static void onWifiMobileEvent(boolean z, String str) {
        C0I5G.LIZ().LJFF.LIZJ = z;
        C0I5Q c0i5q = C0I5G.LIZ().LJFF;
        c0i5q.getClass();
        c0i5q.LJI = System.currentTimeMillis();
        C0I5G.LIZ().LJFF.LIZLLL = str;
        C0I5G.LIZ().LJFF.LIZLLL();
    }

    public static void LIZ(Context context, final C0I5X c0i5x) {
        if (context != null) {
            final ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                LIZ = connectivityManager.getBoundNetworkForProcess();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("原始网络状态 ");
                sb.append(LIZ);
                C0HQY.LIZLLL("[network_switch] ", StringBuilderCache.release(sb));
                C0HQY.LIZLLL("[network_switch] ", "------开始强切------");
                C0I5Q c0i5q = C0I5G.LIZ().LJFF;
                c0i5q.getClass();
                c0i5q.LJ = System.currentTimeMillis();
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addCapability(12).build();
                ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: X.0I5R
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
                        C0I5Q c0i5q2 = C0I5G.LIZ().LJFF;
                        c0i5q2.getClass();
                        c0i5q2.LJFF = System.currentTimeMillis();
                        try {
                            connectivityManager.unregisterNetworkCallback(this);
                            C0HQY.LIZLLL("[network_switch] ", "onUnavailable# 解绑成功");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.kite_device.uti.NetworkTypeSwitchHelper$1", "onUnavailable", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        c0i5x.onError(new RuntimeException("绑定失败#onUnavailable"));
                        C0I5S.onWifiMobileEvent(false, "绑定失败#onUnavailable");
                        C0HQY.LIZIZ("[network_switch] ", "切换失败，onUnavailable");
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onLost(Network network) {
                        C0I5Q c0i5q2 = C0I5G.LIZ().LJFF;
                        c0i5q2.getClass();
                        c0i5q2.LJFF = System.currentTimeMillis();
                        try {
                            connectivityManager.unregisterNetworkCallback(this);
                            C0HQY.LIZLLL("[network_switch] ", "onLost# 解绑成功");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.kite_device.uti.NetworkTypeSwitchHelper$1", "onLost", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        c0i5x.onError(new RuntimeException("绑定失败#onLost"));
                        C0I5S.onWifiMobileEvent(false, "绑定失败#onLost");
                        C0HQY.LIZIZ("[network_switch] ", "切换失败，onLost");
                    }

                    public final void LIZ(Network network) {
                        C0I5Q c0i5q2;
                        super.onAvailable(network);
                        C0I5G.LIZ().LJFF.LJFF = System.currentTimeMillis();
                        String strC = "";
                        try {
                            try {
                                C0HQY.LIZLLL("[network_switch] ", "onAvailable# 强切成功，根据当前NETWORK发送请求~~~");
                                c0i5x.LIZ(network);
                                C0I5G.LIZ().LJFF.LIZIZ = true;
                                C0HQY.LIZLLL("[network_switch] ", "onAvailable# 强切成功，请求完成~");
                                try {
                                    connectivityManager.unregisterNetworkCallback(this);
                                    C0HQY.LIZLLL("[network_switch] ", "onAvailable# 解绑成功");
                                    C0I5G.LIZ().LJFF.LIZJ = true;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.kite_device.uti.NetworkTypeSwitchHelper$1", "com_bytedance_kite_device_util_NetworkTypeSwitchHelper$1_fork_by_transmit_onAvailable", "java/lang/Exception", ProfileManager.VERSION);
                                    C0I5G.LIZ().LJFF.LIZJ = false;
                                    strC = O.C(" onAvailable# 解绑失败:", Log.getStackTraceString(e));
                                }
                                C0I5G.LIZ().LJFF.LIZLLL = strC;
                                c0i5q2 = C0I5G.LIZ().LJFF;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.kite_device.uti.NetworkTypeSwitchHelper$1", "com_bytedance_kite_device_util_NetworkTypeSwitchHelper$1_fork_by_transmit_onAvailable", "java/lang/Exception", ProfileManager.VERSION);
                                c0i5x.onError(e2);
                                C0I5G.LIZ().LJFF.LIZIZ = false;
                                String strC2 = O.C("onAvailable# 绑定过程中抛出异常:", Log.getStackTraceString(e2));
                                try {
                                    connectivityManager.unregisterNetworkCallback(this);
                                    C0HQY.LIZLLL("[network_switch] ", "onAvailable# 解绑成功");
                                    C0I5G.LIZ().LJFF.LIZJ = true;
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.kite_device.uti.NetworkTypeSwitchHelper$1", "com_bytedance_kite_device_util_NetworkTypeSwitchHelper$1_fork_by_transmit_onAvailable", "java/lang/Exception", ProfileManager.VERSION);
                                    C0I5G.LIZ().LJFF.LIZJ = false;
                                    new StringBuilder();
                                    strC2 = O.C(strC2, " onAvailable# 解绑失败:", Log.getStackTraceString(e3));
                                }
                                C0I5G.LIZ().LJFF.LIZLLL = strC2;
                                c0i5q2 = C0I5G.LIZ().LJFF;
                            }
                            c0i5q2.LJI = System.currentTimeMillis();
                            C0I5G.LIZ().LJFF.LIZLLL();
                        } catch (Throwable th) {
                            try {
                                connectivityManager.unregisterNetworkCallback(this);
                                C0HQY.LIZLLL("[network_switch] ", "onAvailable# 解绑成功");
                                C0I5G.LIZ().LJFF.LIZJ = true;
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.b.kite_device.uti.NetworkTypeSwitchHelper$1", "com_bytedance_kite_device_util_NetworkTypeSwitchHelper$1_fork_by_transmit_onAvailable", "java/lang/Exception", ProfileManager.VERSION);
                                C0I5G.LIZ().LJFF.LIZJ = false;
                                strC = O.C(" onAvailable# 解绑失败:", Log.getStackTraceString(e4));
                            }
                            C0I5G.LIZ().LJFF.LIZLLL = strC;
                            C0I5G.LIZ().LJFF.LJI = System.currentTimeMillis();
                            C0I5G.LIZ().LJFF.LIZLLL();
                            throw th;
                        }
                    }
                };
                CallbackContextCarrier.captureAndSet(networkCallback);
                connectivityManager.requestNetwork(networkRequestBuild, networkCallback);
                return;
            }
            return;
        }
        C0HQY.LIZIZ("[network_switch] ", "网络类型切换失败，context或callback为空");
    }
}
