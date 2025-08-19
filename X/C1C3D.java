package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C3D, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C3D extends C1C39 {
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    @Override // X.C1C39
    public final String LIZ(String str) {
        return "async";
    }

    public C1C3D(C1C36 c1c36) {
        super(CollectionsKt__CollectionsJVMKt.listOf("getNetworkType"), c1c36);
        this.LIZJ = "unknown";
        this.LIZLLL = "wifi";
        this.LJ = "none";
    }

    @Override // X.C1C39
    public final void LIZJ(Map<String, ? extends Object> map, final InterfaceC1809530x52 interfaceC1809530x52) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1C3E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String netGeneration;
                C1C3D c1c3d = this.a;
                Context contextLIZ = c1c3d.LIZIZ.LIZ();
                Object systemService = contextLIZ.getApplicationContext().getSystemService("connectivity");
                if (systemService != null) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager));
                    if (networkCapabilities != null) {
                        if (networkCapabilities.hasTransport(0)) {
                            netGeneration = NetUtil.getNetGeneration(contextLIZ.getApplicationContext());
                            Intrinsics.checkExpressionValueIsNotNull(netGeneration, "NetUtil.getNetGeneration…ntext.applicationContext)");
                        } else if (networkCapabilities.hasTransport(1)) {
                            netGeneration = c1c3d.LIZLLL;
                        } else {
                            netGeneration = c1c3d.LIZJ;
                        }
                    } else {
                        netGeneration = c1c3d.LJ;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("networkType", netGeneration);
                    this.a.getClass();
                    C1C39.LJ("getNetworkType", jSONObject);
                    InterfaceC1809530x52 interfaceC1809530x522 = interfaceC1809530x52;
                    if (interfaceC1809530x522 != null) {
                        interfaceC1809530x522.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
        });
    }
}
