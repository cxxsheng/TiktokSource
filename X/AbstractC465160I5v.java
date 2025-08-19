package X;

import O.O;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.webkit.URLUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.0I5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC465160I5v<T> extends AbstractRunnableC465190I5y<T> {
    public CallbackRunnable _d_p;
    public Network i;

    @Override // java.lang.Runnable
    public final void run() {
        C0I63 c0i63;
        String strLIZIZ;
        C0I65 c0i65;
        String strRelease = this.a;
        Map<String, String> map = this.b;
        if (C1G1S.LJIIIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("请求url:");
            sb.append(strRelease);
            sb.append("; 请求参数:");
            sb.append(C441910HEk.LIZJ(map));
            C444500HOj.LIZIZ(StringBuilderCache.release(sb));
        }
        String strLIZJ = C441910HEk.LIZJ(map);
        if (!TextUtils.isEmpty(strLIZJ)) {
            if (!TextUtils.isEmpty(strRelease)) {
                if (strRelease.endsWith("?")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(strLIZJ);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("?");
                    sb3.append(strLIZJ);
                    strRelease = StringBuilderCache.release(sb3);
                }
            } else {
                strRelease = "";
            }
        }
        if (!URLUtil.isValidUrl(strRelease)) {
            LIZ(new IllegalArgumentException("target url is invalid"));
            return;
        }
        C0I65 c0i652 = null;
        boolean z = false;
        if (this.f) {
            if (C1G1S.LIZ() && (c0i65 = C1G1S.LIZ.LJIIJJI) != null) {
                z = true;
                c0i652 = c0i65;
            }
            if (C444000HMl.LIZ == null) {
                synchronized (C444000HMl.class) {
                    if (C444000HMl.LIZ == null) {
                        C444000HMl.LIZ = new C444000HMl();
                    }
                }
            }
            c0i63 = C444000HMl.LIZ;
        } else {
            if (C1G1S.LIZ()) {
                c0i63 = C1G1S.LIZ.LIZLLL;
            }
            LIZ(new IllegalStateException("do not have a network executor"));
        }
        if (c0i63 != null || c0i652 != null) {
            try {
                Context contextLIZIZ = C1G1S.LIZIZ();
                if (C1G1S.LIZLLL && contextLIZIZ != null) {
                    LIZLLL(contextLIZIZ, strRelease);
                    return;
                }
                if (!z || c0i652 == null) {
                    strLIZIZ = c0i63.LIZIZ(strRelease, this.c);
                } else {
                    strLIZIZ = c0i652.LIZIZ(strRelease);
                }
                LIZIZ(LIZJ(strLIZIZ));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ne.ta.DoGetTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                LIZ(e);
                return;
            }
        }
        LIZ(new IllegalStateException("do not have a network executor"));
    }

    public void onWifiMobileEvent(boolean z, String str) throws JSONException {
        C0I5T.LIZIZ = z;
        C0I5T.LJFF = System.currentTimeMillis();
        C0I5T.LIZJ = str;
        C0I5T.onEvent();
    }

    public final void LIZLLL(Context context, final String str) {
        final ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            C0I5T.LIZLLL = System.currentTimeMillis();
            this.i = connectivityManager.getBoundNetworkForProcess();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("原始网络状态 ");
            sb.append(this.i);
            C444500HOj.LIZIZ(StringBuilderCache.release(sb));
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addCapability(12).build();
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: X.0I5u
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
                public final void onUnavailable() throws JSONException {
                    try {
                        connectivityManager.unregisterNetworkCallback(this);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ne.ta.DoGetTask$1", "onUnavailable", "java/lang/Exception", ProfileManager.VERSION);
                        this.LIZJ.onWifiMobileEvent(false, O.C("解绑异常onUnavailable:", Log.getStackTraceString(e)));
                    }
                    C444500HOj.LIZ("doPostByCellular# onUnavailable ~~~");
                    this.LIZJ.LIZ(new IllegalStateException("doPostByCellular# Mobile network unavailable"));
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(Network network) throws JSONException {
                    try {
                        connectivityManager.unregisterNetworkCallback(this);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ne.ta.DoGetTask$1", "onLost", "java/lang/Exception", ProfileManager.VERSION);
                        this.LIZJ.onWifiMobileEvent(false, O.C("解绑异常onLost:", Log.getStackTraceString(e)));
                    }
                    C444500HOj.LIZ("doPostByCellular# onLost ~~~");
                    this.LIZJ.LIZ(new IllegalStateException("doPostByCellular# Mobile network onLost"));
                }

                public final void LIZ(Network network) throws JSONException {
                    AbstractC465160I5v abstractC465160I5v;
                    StringBuilder sb2;
                    C444020HMn c444020HMn;
                    String strLIZ;
                    super.onAvailable(network);
                    C0I5T.LJ = System.currentTimeMillis();
                    C0I5T.LIZ = true;
                    try {
                        try {
                            C444500HOj.LIZIZ("doPostByCellular# 当前请求切换网络类型成功, url: " + str);
                            if (C1G1S.LIZ()) {
                                c444020HMn = C1G1S.LIZ.LJ;
                            } else {
                                c444020HMn = null;
                            }
                            if (c444020HMn == null) {
                                strLIZ = "";
                            } else {
                                List<Pair<String, String>> list = this.LIZJ.c;
                                HashMap map = new HashMap();
                                if (list != null) {
                                    for (Pair<String, String> pair : list) {
                                        map.put(pair.first, pair.second);
                                    }
                                }
                                strLIZ = c444020HMn.LIZ(network, str, map);
                            }
                            C444500HOj.LIZ("强切# 请求成功=" + strLIZ);
                            AbstractC465160I5v abstractC465160I5v2 = this.LIZJ;
                            abstractC465160I5v2.LIZIZ(abstractC465160I5v2.LIZJ(strLIZ));
                            this.LIZJ.onWifiMobileEvent(true, "");
                            try {
                                connectivityManager.unregisterNetworkCallback(this);
                            } catch (Exception e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ne.ta.DoGetTask$1", "com_bytedance_sdk_mobiledata_net_task_DoGetTask$1_fork_by_transmit_onAvailable", "java/lang/Exception", ProfileManager.VERSION);
                                abstractC465160I5v = this.LIZJ;
                                sb2 = new StringBuilder("解绑异常onAvailable:");
                                sb2.append(Log.getStackTraceString(e));
                                abstractC465160I5v.onWifiMobileEvent(false, sb2.toString());
                                C444500HOj.LIZ("doPostByCellular# unregisterNetworkCallback success~~~");
                            }
                        } catch (Throwable th) {
                            try {
                                connectivityManager.unregisterNetworkCallback(this);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.sd.mobiledata.ne.ta.DoGetTask$1", "com_bytedance_sdk_mobiledata_net_task_DoGetTask$1_fork_by_transmit_onAvailable", "java/lang/Exception", ProfileManager.VERSION);
                                this.LIZJ.onWifiMobileEvent(false, "解绑异常onAvailable:" + Log.getStackTraceString(e2));
                            }
                            C444500HOj.LIZ("doPostByCellular# unregisterNetworkCallback success~~~");
                            throw th;
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.sd.mobiledata.ne.ta.DoGetTask$1", "com_bytedance_sdk_mobiledata_net_task_DoGetTask$1_fork_by_transmit_onAvailable", "java/lang/Exception", ProfileManager.VERSION);
                        if (C1G1S.LJIIIZ()) {
                            C444500HOj.LIZ("doPostByCellular#, error: " + Log.getStackTraceString(e3));
                        }
                        this.LIZJ.LIZ(e3);
                        this.LIZJ.onWifiMobileEvent(false, Log.getStackTraceString(e3));
                        try {
                            connectivityManager.unregisterNetworkCallback(this);
                        } catch (Exception e4) {
                            e = e4;
                            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ne.ta.DoGetTask$1", "com_bytedance_sdk_mobiledata_net_task_DoGetTask$1_fork_by_transmit_onAvailable", "java/lang/Exception", ProfileManager.VERSION);
                            abstractC465160I5v = this.LIZJ;
                            sb2 = new StringBuilder("解绑异常onAvailable:");
                            sb2.append(Log.getStackTraceString(e));
                            abstractC465160I5v.onWifiMobileEvent(false, sb2.toString());
                            C444500HOj.LIZ("doPostByCellular# unregisterNetworkCallback success~~~");
                        }
                    }
                    C444500HOj.LIZ("doPostByCellular# unregisterNetworkCallback success~~~");
                }
            };
            CallbackContextCarrier.captureAndSet(networkCallback);
            connectivityManager.requestNetwork(networkRequestBuild, networkCallback);
        }
    }

    public AbstractC465160I5v(String str, Map<String, String> map, C0I64<T> c0i64) {
        super(str, map, null, c0i64);
    }

    public AbstractC465160I5v(String str, Map<String, String> map, List<Pair<String, String>> list, C0I64<T> c0i64) {
        super(str, map, list, c0i64);
    }
}
