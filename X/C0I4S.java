package X;

import android.net.Network;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0I4S, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I4S {
    public static volatile C0I4S LIZIZ;
    public final C0HQV LIZ = new C0HQV();

    public static C0I4S LIZJ() {
        if (LIZIZ == null) {
            synchronized (C0I4S.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0I4S();
                }
            }
        }
        return LIZIZ;
    }

    public final C0HO1 LIZ(Network network, Map map, NetworkMethodEnum networkMethodEnum, String str) {
        C0HQR c0hqr;
        C0I5M c0i5m = C0I5G.LIZ().LIZLLL;
        c0i5m.getClass();
        c0i5m.LJI = System.currentTimeMillis();
        C0HQV c0hqv = this.LIZ;
        c0hqv.getClass();
        if (network != null) {
            c0hqr = new C0HQR("http://wap.cmpassport.com/openapi/wabpGetUseInfo?", network, networkMethodEnum, C0HQV.LIZ(), map, str);
        } else {
            c0hqr = new C0HQR("http://wap.cmpassport.com/openapi/wabpGetUseInfo?", networkMethodEnum, C0HQV.LIZ(), map, str);
        }
        C0HO1 c0ho1LIZIZ = c0hqv.LIZIZ(c0hqr);
        C0I5M c0i5m2 = C0I5G.LIZ().LIZLLL;
        c0i5m2.getClass();
        c0i5m2.LJII = System.currentTimeMillis();
        return c0ho1LIZIZ;
    }

    public final C0HO1 LIZIZ(Network network, String str, Map<String, String> map, NetworkMethodEnum networkMethodEnum, String str2, String str3) {
        C0HQR c0hqr;
        C0HQV c0hqv = this.LIZ;
        c0hqv.getClass();
        HashMap map2 = new HashMap();
        str2.getClass();
        if (!str2.equals("China_Mobile")) {
            if (str2.equals("China_Telecom")) {
                map2.put("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            }
        } else {
            map2.put("Content-Type", "application/json; charset=utf-8");
        }
        if (network != null) {
            c0hqr = new C0HQR(str, network, networkMethodEnum, map2, map, str3);
        } else {
            c0hqr = new C0HQR(str, networkMethodEnum, map2, map, str3);
        }
        return c0hqv.LIZIZ(c0hqr);
    }
}
