package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1AI2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AI2 {
    public final Map<String, String> LIZ = new HashMap();

    public final void LIZLLL(String str, String str2) {
        LJ(str, str2);
    }

    public final void LIZ(int i, String str) {
        LJ(str, String.valueOf(i));
    }

    public final void LIZIZ(long j, String str) {
        LJ(str, String.valueOf(j));
    }

    public final void LIZJ(Object obj, String str) {
        if (obj != null) {
            LIZLLL(str, GsonProtectorUtils.toJson(new Gson(), obj));
        }
    }

    public final void LJ(String str, String str2) {
        C2178861A8z c2178861A8z = C1A90.LIZ;
        ((HashMap) this.LIZ).put(str, c2178861A8z.LIZ(str2));
    }
}
