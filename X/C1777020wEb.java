package X;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0wEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777020wEb implements InterfaceC1777050wEe {
    public Map<String, InterfaceC1777050wEe> LIZ;
    public C1777030wEc LIZIZ;

    public C1777020wEb() {
        HashMap map = new HashMap();
        this.LIZ = map;
        map.put("android.permission.CAMERA", new C1776950wEU());
        ((HashMap) this.LIZ).put("android.permission.RECORD_AUDIO", new C1777010wEa());
        this.LIZIZ = new C1777030wEc();
    }

    @Override // X.InterfaceC1777050wEe
    public final boolean LIZ(Context context, String str) {
        if (((HashMap) this.LIZ).containsKey(str)) {
            return ((InterfaceC1777050wEe) ((HashMap) this.LIZ).get(str)).LIZ(context, str);
        }
        return this.LIZIZ.LIZ(context, str);
    }
}
