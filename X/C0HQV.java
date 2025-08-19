package X;

import android.net.Network;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0HQV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQV {
    public final List<C0HQT> LIZ;
    public final String LIZIZ;

    public static Map LIZ() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        return map;
    }

    public C0HQV() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        arrayList.add(new C0HQT() { // from class: X.0HQS
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0HQT
            public final C0HO1 LIZ(C0HQU c0hqu) throws UnsupportedEncodingException {
                C0HQR c0hqr = c0hqu.LIZJ;
                String string = c0hqr.LIZ;
                Map<String, String> map = c0hqr.LIZLLL;
                if (map != null && !map.isEmpty()) {
                    StringBuilder sb = new StringBuilder(string);
                    String str = "?";
                    if (string.contains("?")) {
                        str = "&";
                    }
                    sb.append(str);
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String strEncode = URLEncoder.encode(entry.getKey(), "UTF-8");
                        String strEncode2 = URLEncoder.encode(entry.getValue(), "UTF-8");
                        sb.append(strEncode);
                        sb.append("=");
                        sb.append(strEncode2);
                        sb.append("&");
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    string = sb.toString();
                }
                c0hqr.LIZ = string;
                try {
                    Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.kite_device.network.impl.RequestBuildHandler$1
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public boolean markAsNewUser() {
                            return false;
                        }

                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 0;
                        }
                    });
                    if (pairBuildBDNetworkTag != null) {
                        c0hqr.LIZJ.put(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.kite_device.n.im.RequestBuildHandler", "h", "java/lang/Throwable", ProfileManager.VERSION);
                }
                C0HQY.LIZ("[network] ", "RequestBuildHandler# build a request - " + c0hqr);
                return c0hqu.LIZ(c0hqr);
            }
        });
        arrayList.add(new C0HQT() { // from class: X.0HQQ
            @Override // X.C0HQT
            public final C0HO1 LIZ(C0HQU c0hqu) {
                C0HO1 c0ho1LIZIZ;
                C0HQR c0hqr = c0hqu.LIZJ;
                try {
                    c0ho1LIZIZ = LIZIZ(c0hqr, c0hqr.LIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.kite_device.n.im.RequestExecutorHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
                    c0ho1LIZIZ = C0HO1.LIZIZ(e);
                    C0HQY.LIZJ("[network] ", e);
                }
                if (c0ho1LIZIZ == null) {
                    c0ho1LIZIZ = C0HO1.LIZ();
                }
                Map<String, String> map = c0ho1LIZIZ.LIZJ;
                if (map != null && map.containsKey("X-Tt-Logid")) {
                    c0ho1LIZIZ.LJFF = c0ho1LIZIZ.LIZJ.get("X-Tt-Logid");
                }
                C0HQY.LIZ("[network] ", "RequestExecutorHandler# receive response --- " + c0ho1LIZIZ);
                return c0ho1LIZIZ;
            }

            public static C0HO1 LIZIZ(C0HQR c0hqr, String str) throws UnsupportedEncodingException {
                C0I51 c0i51 = C0I50.LIZ;
                InterfaceC444220HNh interfaceC444220HNh = c0i51.LIZ.LIZJ;
                C0HO3 c0ho3 = c0i51.LIZ.LIZLLL;
                if (c0hqr.LJFF && c0hqr.LJI != null) {
                    int i = C0HQP.LIZ[c0hqr.LIZIZ.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            return C0HO1.LIZ();
                        }
                        C0HQY.LIZLLL("[network] ", "RequestExecutorHandler POST# 开启WIFI强切蜂窝能力~~~");
                        byte[] bytes = c0hqr.LJ.getBytes("UTF-8");
                        Network network = c0hqr.LJI;
                        Map<String, String> map = c0hqr.LIZJ;
                        c0ho3.getClass();
                        return C0HO3.LIZ(network, "POST", str, map, bytes);
                    }
                    C0HQY.LIZLLL("[network] ", "RequestExecutorHandler GET# 开启WIFI强切蜂窝能力~~~");
                    Network network2 = c0hqr.LJI;
                    Map<String, String> map2 = c0hqr.LIZJ;
                    c0ho3.getClass();
                    return C0HO3.LIZ(network2, "GET", str, map2, null);
                }
                int i2 = C0HQP.LIZ[c0hqr.LIZIZ.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        return C0HO1.LIZ();
                    }
                    return interfaceC444220HNh.post(str, c0hqr.LIZJ, c0hqr.LJ.getBytes("UTF-8"));
                }
                return interfaceC444220HNh.get(str, c0hqr.LIZJ);
            }
        });
        this.LIZIZ = C0I50.LIZ().LJFF;
    }

    public final C0HO1 LIZIZ(C0HQR c0hqr) {
        C0I5G.LIZ().LIZ.LJIIIIZZ = c0hqr.LIZ;
        return new C0HQU(this.LIZ, 0, c0hqr).LIZ(c0hqr);
    }
}
