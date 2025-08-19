package cn.com.chinatelecom.account.api.c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import cn.com.chinatelecom.account.api.CtAuth;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.net.InetAddress;

/* loaded from: classes3.dex */
public class c {
    public static final String a = "c";
    public static Handler b;
    public boolean c;
    public Context d;
    public ConnectivityManager.NetworkCallback e;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "c_<clinit>_b");
        b = transmitHandler;
    }

    public c(Context context) {
        this.d = context;
    }

    public static int a(String str) {
        try {
            byte[] bArrM137x759bbf3f = m137x759bbf3f(InetAddress.getByName(str));
            return (bArrM137x759bbf3f[0] & 255) | ((bArrM137x759bbf3f[3] & 255) << 24) | ((bArrM137x759bbf3f[2] & 255) << 16) | ((bArrM137x759bbf3f[1] & 255) << 8);
        } catch (Throwable th) {
            CtAuth.warn(a, "When InetAddress.getByName(),throws exception", th);
            return -1;
        }
    }

    public static void android_net_ConnectivityManager_fork_by_transmit_requestNetwork(ConnectivityManager connectivityManager, NetworkRequest networkRequest, ConnectivityManager.NetworkCallback networkCallback) {
        if (networkCallback != null) {
            CallbackContextCarrier.captureAndSet(networkCallback);
        }
        connectivityManager.requestNetwork(networkRequest, networkCallback);
    }

    public static String b(String str) {
        int iIndexOf = str.indexOf("://");
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf + 3);
        }
        int iIndexOf2 = str.indexOf(58);
        if (iIndexOf2 >= 0) {
            str = str.substring(0, iIndexOf2);
        }
        int iIndexOf3 = str.indexOf(47);
        if (iIndexOf3 >= 0) {
            str = str.substring(0, iIndexOf3);
        }
        int iIndexOf4 = str.indexOf(63);
        return iIndexOf4 >= 0 ? str.substring(0, iIndexOf4) : str;
    }

    private void b(final b bVar) {
        b.postDelayed(new Runnable() { // from class: cn.com.chinatelecom.account.api.c.c.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.d() || bVar == null) {
                    return;
                }
                c.this.c();
                bVar.a();
            }
        }, 2500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) this.d.getSystemService("connectivity");
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, 5).getState().compareTo(NetworkInfo.State.CONNECTED) != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("startUsingNetworkFeature", Integer.TYPE, String.class), connectivityManager, new Object[]{0, "enableHIPRI"});
                int i = 0;
                while (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, 5).getState().compareTo(NetworkInfo.State.CONNECTED) != 0) {
                    try {
                        Thread.sleep(500L);
                        i++;
                        if (i >= 5) {
                            break;
                        }
                    } catch (Throwable th) {
                        CtAuth.warn(a, "STMN_V4", th);
                    }
                }
            }
            int iA = a(b(str));
            Class<?> cls = Integer.TYPE;
            boolean zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("requestRouteToHost", cls, cls), connectivityManager, new Object[]{5, Integer.valueOf(iA)})).booleanValue();
            String str2 = a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("STMN_V4 ：");
            sb.append(zBooleanValue);
            CtAuth.info(str2, StringBuilderCache.release(sb));
            return zBooleanValue ? 0 : -2;
        } catch (Throwable th2) {
            CtAuth.warn(a, "STMN_V4_T", th2);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c() {
        this.c = true;
    }

    /* renamed from: cn_com_chinatelecom_account_api_c_c_-686916618_java_net_InetAddress_getAddress, reason: not valid java name */
    public static byte[] m137x759bbf3f(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(100029, inetAddress)) {
            return inetAddress.getAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100029, inetAddress, objArr)) {
            return inetAddress.getAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(-686916618);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, "byte[]", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (byte[]) resultPreInvoke.getReturnValue();
        }
        byte[] address = inetAddress.getAddress();
        heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, address, extraInfo, true);
        return address;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean d() {
        return this.c;
    }

    public void a() {
        try {
            if (this.e != null) {
                ((ConnectivityManager) this.d.getSystemService("connectivity")).unregisterNetworkCallback(this.e);
                this.e = null;
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void a(final b bVar) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            b(bVar);
            ConnectivityManager connectivityManager = (ConnectivityManager) this.d.getSystemService("connectivity");
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            NetworkRequest networkRequestBuild = builder.build();
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: cn.com.chinatelecom.account.api.c.c.2
                public AsyncContext _async_context;

                public void cn_com_chinatelecom_account_api_c_c$2_fork_by_transmit_onAvailable(Network network) {
                    if (c.this.d() || bVar == null) {
                        return;
                    }
                    c.this.c();
                    bVar.a(network, System.currentTimeMillis() - jCurrentTimeMillis);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        cn_com_chinatelecom_account_api_c_c$2_fork_by_transmit_onAvailable(network);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            this.e = networkCallback;
            android_net_ConnectivityManager_fork_by_transmit_requestNetwork(connectivityManager, networkRequestBuild, networkCallback);
        } catch (Throwable unused) {
            if (d() || bVar == null) {
                return;
            }
            bVar.a(System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }

    public void a(final b bVar, final String str) {
        new d().a(new e() { // from class: cn.com.chinatelecom.account.api.c.c.3
            public CallbackRunnable _d_p;

            @Override // cn.com.chinatelecom.account.api.c.e
            public void a() {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                int iC = c.this.c(str);
                if (iC == 0) {
                    bVar.a(null, System.currentTimeMillis() - jCurrentTimeMillis);
                } else if (iC == -1) {
                    c.b.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.c.c.3.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            bVar.a(System.currentTimeMillis() - jCurrentTimeMillis);
                        }
                    });
                } else {
                    c.b.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.c.c.3.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            bVar.a();
                        }
                    });
                }
            }
        });
    }
}
