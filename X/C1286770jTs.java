package X;

import O.O;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.TopK;
import com.bytedance.apm6.traffic.TrafficTransportService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0jTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286770jTs implements InterfaceC1286800jTv {
    public boolean LIZ;
    public ServiceConnectionC1286870jU2 LIZIZ;
    public InterfaceC1286950jUA LIZJ;
    public final C1287040jUJ LIZLLL = new InterfaceC1286460jTN() { // from class: X.0jUJ
        @Override // X.InterfaceC1286460jTN
        public final void LIZ(String str, JSONObject jSONObject) {
            C1286770jTs c1286770jTs = this.LIZ;
            if (!c1286770jTs.LIZ) {
                return;
            }
            c1286770jTs.LIZ(str, jSONObject);
        }
    };

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1286800jTv
    public final TopK<C1286980jUD> LJ() {
        return null;
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJFF() {
        return null;
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJII() {
        return null;
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIIIIZZ(double d) {
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIIJ(double d) {
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIIJJI() {
        return null;
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIIL(String str) {
        return null;
    }

    @Override // X.InterfaceC1286800jTv
    public final long LJIILIIL() {
        return 0L;
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIILJJIL(String str) {
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIILL() {
        return null;
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIILLIIL() {
        return null;
    }

    @Override // X.InterfaceC1286800jTv
    public final void clear() {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0jU2] */
    @Override // X.InterfaceC1286800jTv
    public final void start() {
        if (ApmContext.isDebugMode()) {
            C1284320jPv.LIZLLL("APM-Traffic-Detail", "SubBiz start called");
        }
        this.LIZ = true;
        C1285410jRg.LIZ = true;
        this.LIZIZ = new ServiceConnection() { // from class: X.0jU2
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                this.a.LIZJ = null;
            }

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                InterfaceC1286950jUA c1286890jU4;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    C1286770jTs c1286770jTs = this.a;
                    if (iBinder == null) {
                        c1286890jU4 = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.apm6.traffic.ITrafficTransportInterface");
                        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1286950jUA)) {
                            c1286890jU4 = (InterfaceC1286950jUA) iInterfaceQueryLocalInterface;
                        } else {
                            c1286890jU4 = new C1286890jU4(iBinder);
                        }
                    }
                    c1286770jTs.LIZJ = c1286890jU4;
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        Context context = ApmContext.getContext();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, new Intent(context, (Class<?>) TrafficTransportService.class), this.LIZIZ, 1);
        C1284570jQK c1284570jQK = C1286200jSx.LIZ;
        C1287040jUJ c1287040jUJ = this.LIZLLL;
        c1284570jQK.A = c1287040jUJ;
        if (!((LinkedList) c1284570jQK.z).contains(c1287040jUJ) && c1287040jUJ != null) {
            ((LinkedList) c1284570jQK.z).add(c1287040jUJ);
        }
        C1284700jQX.LJI().i = new InterfaceC1286450jTM() { // from class: X.0jUG
            @Override // X.InterfaceC1286450jTM
            public final void LIZ(String str, JSONObject jSONObject) {
                if (this.LIZ.LIZ && "image_monitor_v2".equals(str)) {
                    this.LIZ.LJIIIZ(jSONObject);
                }
            }
        };
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJI(String str) {
        InterfaceC1286950jUA interfaceC1286950jUA = this.LIZJ;
        if (interfaceC1286950jUA != null) {
            try {
                interfaceC1286950jUA.LJI(str);
                if (ApmContext.isDebugMode()) {
                    C1284320jPv.LIZLLL("APM-Traffic-Detail", O.C("SubBiz initCustomMetricBizTrafficStats ", str));
                }
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.biz.SubProcessBizTrafficStats", "initCustomMetricBizTrafficStats", "android/os/RemoteException", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIIIZ(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (this.LIZJ != null) {
            if (jSONObject != null) {
                try {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (RemoteException | NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.biz.SubProcessBizTrafficStats", "httpImageApiTrafficStats", "android/os/RemoteException", ProfileManager.VERSION);
                    return;
                }
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            this.LIZJ.LJLIL(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (ApmContext.isDebugMode()) {
                C1284320jPv.LIZLLL("APM-Traffic-Detail", O.C("SubBiz httpImageApiTrafficStats extJson=", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            }
        }
    }

    @Override // X.InterfaceC1286800jTv
    public final void LIZ(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (this.LIZJ != null) {
            if (jSONObject != null) {
                try {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (RemoteException | NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.biz.SubProcessBizTrafficStats", "httpApiTrafficStats", "android/os/RemoteException", ProfileManager.VERSION);
                    return;
                }
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            this.LIZJ.LJJIIZ(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (ApmContext.isDebugMode()) {
                C1284320jPv.LIZLLL("APM-Traffic-Detail", O.C("SubBiz httpApiTrafficStats url=", str, ", extJson=", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            }
        }
    }

    @Override // X.InterfaceC1286800jTv
    public final void LIZJ(final long j, final String str, final String str2) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jU8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1286950jUA interfaceC1286950jUA = this.d.LIZJ;
                if (interfaceC1286950jUA != null) {
                    try {
                        interfaceC1286950jUA.LIZJ(j, str, str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm.per1.tra6.biz.SubProcessBizTrafficStats$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1286800jTv
    public final void LIZIZ(final long j, final String str, final String str2, final String str3, final JSONObject jSONObject, final JSONObject jSONObject2) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jTy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                if (this.g.LIZJ != null) {
                    try {
                        JSONObject jSONObject3 = jSONObject;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
                        if (jSONObject3 == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                        }
                        JSONObject jSONObject4 = jSONObject2;
                        if (jSONObject4 != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                        }
                        this.g.LIZJ.LLILL(j, str, str2, str3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                        if (ApmContext.isDebugMode()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("SubBiz trafficStats(trafficBytes=");
                            sb.append(j);
                            sb.append(", sourceId=");
                            sb.append(str);
                            sb.append(", business=");
                            sb.append(str2);
                            sb.append(", scene=");
                            sb.append(str3);
                            sb.append(", extraStatus=");
                            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            sb.append(", extraLog=");
                            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                            C1284320jPv.LIZLLL("APM-Traffic-Detail", StringBuilderCache.release(sb));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm.per1.tra6.biz.SubProcessBizTrafficStats$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
    }
}
