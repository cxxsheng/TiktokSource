package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0cDO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007470cDO {
    public final Map<String, String> LIZ = new HashMap();

    public final void LJ(HashMap map) {
        if (map != null) {
            ((HashMap) this.LIZ).putAll(map);
        }
    }

    public final void LIZLLL(String str, String str2) {
        LJFF(str, str2);
    }

    public final void LIZ(int i, String str) {
        LJFF(str, String.valueOf(i));
    }

    public final void LIZIZ(long j, String str) {
        LJFF(str, String.valueOf(j));
    }

    public final void LIZJ(Object obj, String str) {
        if (obj != null) {
            LIZLLL(str, GsonProtectorUtils.toJson(new Gson(), obj));
        }
    }

    public final void LJFF(String str, String str2) {
        C1007480cDP c1007480cDP = InterfaceC1007490cDQ.LIZ;
        ((HashMap) this.LIZ).put(str, c1007480cDP.LIZ(str2));
    }
}
