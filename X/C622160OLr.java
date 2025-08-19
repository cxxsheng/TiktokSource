package X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0OLr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622160OLr {
    public final Map<String, String> LIZ = new HashMap();

    public final void LIZLLL(Map map) {
        if (map != null) {
            ((HashMap) this.LIZ).putAll(map);
        }
    }

    public final String LJFF(String str) {
        return (String) ((HashMap) this.LIZ).get(str);
    }

    public final Boolean LJI(String str) {
        return Boolean.valueOf(((HashMap) this.LIZ).containsKey(str));
    }

    public final void LIZJ(String str, String str2) {
        LJ(str, str2);
    }

    public final void LIZ(int i, String str) {
        LJ(str, String.valueOf(i));
    }

    public final void LIZIZ(long j, String str) {
        LJ(str, String.valueOf(j));
    }

    public final void LJ(String str, String str2) {
        C622170OLs c622170OLs = InterfaceC622180OLt.LIZ;
        if (!TextUtils.isEmpty(str2)) {
            ((HashMap) this.LIZ).put(str, c622170OLs.LIZ(str2));
        }
    }
}
