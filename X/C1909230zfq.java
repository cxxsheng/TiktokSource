package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0zfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909230zfq {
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

    public final void LJ(String str, String str2) {
        C1909240zfr c1909240zfr = InterfaceC1909250zfs.LIZ;
        ((HashMap) this.LIZ).put(str, c1909240zfr.LIZ(str2));
    }

    public final void LIZJ(Object obj, String str) {
        if (obj != null) {
            if (obj instanceof String) {
                LIZLLL(str, (String) obj);
                return;
            }
            if (obj instanceof Integer) {
                LIZ(((Integer) obj).intValue(), str);
            } else if (obj instanceof Long) {
                LIZIZ(((Long) obj).longValue(), str);
            } else {
                LIZLLL(str, GsonProtectorUtils.toJson(C1906160zat.LIZ(), obj));
            }
        }
    }
}
