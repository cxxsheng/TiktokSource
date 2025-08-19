package X;

import com.GlobalProxyLancet;
import com.benchmark.strategy.nativePort.BXDataProviderPort;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wVK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787390wVK {
    public static final C1787390wVK LIZIZ = new C1787390wVK();
    public final BXDataProviderPort LIZ = new BXDataProviderPort();

    public C1787390wVK() {
        new ConcurrentHashMap();
    }

    public final String LIZLLL(int i, String str) throws JSONException {
        Object objLIZ;
        if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(str)) != null) {
            return (String) objLIZ;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = this.LIZ.getString(i, str);
        LJ(i, jCurrentTimeMillis, str);
        return string;
    }

    public final float LIZIZ(int i, String str) throws JSONException {
        Object objLIZ;
        if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(str)) != null) {
            return ((Float) objLIZ).floatValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        float f = this.LIZ.getFloat(i, str, 1.0f);
        LJ(i, jCurrentTimeMillis, str);
        return f;
    }

    public static void LJ(int i, long j, String str) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cost_time", jCurrentTimeMillis);
            jSONObject.put("appid", i);
            jSONObject.put("request_key", str);
            C1791950wcg.onEvent("bytebench_strategy_get_operation_cost_time", jSONObject);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final boolean LIZ(int i, String str, boolean z) throws JSONException {
        Object objLIZ;
        if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(str)) != null) {
            return ((Boolean) objLIZ).booleanValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.LIZ.getBoolean(i, str, z);
        LJ(i, jCurrentTimeMillis, str);
        return z2;
    }

    public final int LIZJ(int i, String str, int i2) throws JSONException {
        Object objLIZ;
        if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(str)) != null) {
            return ((Integer) objLIZ).intValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i3 = this.LIZ.getInt(i, str, i2);
        LJ(i, jCurrentTimeMillis, str);
        return i3;
    }
}
