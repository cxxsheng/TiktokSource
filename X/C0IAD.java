package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IAD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAD {
    public static volatile boolean LIZ = false;
    public static volatile boolean LIZIZ = false;
    public static volatile String LIZJ = "";
    public static volatile int LIZLLL = -1;
    public static volatile long LJ = -2147483648L;
    public static volatile int LJFF = Integer.MIN_VALUE;
    public static volatile String LJI = "";

    public static JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("result", Boolean.valueOf(LIZIZ));
            jSONObject.putOpt("duration", Long.valueOf(LJ));
            jSONObject.putOpt("riskType", Integer.valueOf(LIZLLL));
            jSONObject.putOpt(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, LIZJ);
            jSONObject.putOpt("expectedTime", Integer.valueOf(LJFF));
            jSONObject.putOpt("useCache", Boolean.valueOf(LIZ));
            jSONObject.putOpt("dt", LJI);
            jSONObject.putOpt("params_for_special", "uc_login");
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.mo.DTraitCipherEvent", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static void onEvent() {
        boolean z;
        boolean z2;
        List<String> list = C0IBQ.LIZJ;
        int i = C0IBQ.LIZLLL;
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (LIZJ.contains(it.next())) {
                    if (C0IAC.LIZLLL.nextInt(100) < i) {
                        z = true;
                    }
                }
            }
            z = false;
            Iterator<String> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (LIZJ.contains(it2.next())) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            if (!z && z2) {
                Logger.debug();
                return;
            }
            Logger.debug();
            C0I94 c0i94 = C0I92.LJIJI;
            if (c0i94 == null) {
                return;
            }
            c0i94.onDeviceRegisterEvent("dtrait_ciphertext", LIZ());
            LIZIZ = false;
            LIZJ = "";
            LIZLLL = -1;
            LJI = "";
            LIZ = false;
            LJFF = Integer.MIN_VALUE;
            LJ = -2147483648L;
            return;
        }
        Logger.debug();
        C0I94 c0i942 = C0I92.LJIJI;
        if (c0i942 == null) {
            return;
        }
        c0i942.onDeviceRegisterEvent("dtrait_ciphertext", LIZ());
        LIZIZ = false;
        LIZJ = "";
        LIZLLL = -1;
        LJI = "";
        LIZ = false;
        LJFF = Integer.MIN_VALUE;
        LJ = -2147483648L;
    }
}
