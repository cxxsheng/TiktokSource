package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0aX3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942780aX3 {
    public final Map<String, String> LIZ = new HashMap();

    public final void LIZLLL(String str, String str2) {
        LJ(str, str2, InterfaceC940690aTg.LIZ);
    }

    public final void LIZ(int i, String str) {
        LJ(str, String.valueOf(i), InterfaceC940690aTg.LIZ);
    }

    public final void LIZIZ(long j, String str) {
        LJ(str, String.valueOf(j), InterfaceC940690aTg.LIZ);
    }

    public final void LIZJ(Object obj, String str) {
        if (obj != null) {
            LIZLLL(str, GsonProtectorUtils.toJson(new Gson(), obj));
        }
    }

    public final void LJFF(String str, boolean z) {
        LJ(str, String.valueOf(z), InterfaceC940690aTg.LIZ);
    }

    public final void LJ(String str, String str2, InterfaceC940690aTg interfaceC940690aTg) {
        ((HashMap) this.LIZ).put(str, interfaceC940690aTg.LIZ(str2));
    }
}
