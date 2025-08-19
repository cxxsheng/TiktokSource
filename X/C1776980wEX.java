package X;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0wEX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776980wEX implements InterfaceC1777000wEZ {
    public Map<String, InterfaceC1777000wEZ> LIZ;
    public C1776990wEY LIZIZ;

    public C1776980wEX() {
        HashMap map = new HashMap();
        this.LIZ = map;
        map.put("android.permission.CAMERA", new C1776960wEV());
        ((HashMap) this.LIZ).put("android.permission.RECORD_AUDIO", new C1776970wEW());
        this.LIZIZ = new C1776990wEY();
    }

    @Override // X.InterfaceC1777000wEZ
    public final boolean LIZ(Context context, String str) {
        if (((HashMap) this.LIZ).containsKey(str)) {
            return ((InterfaceC1777000wEZ) ((HashMap) this.LIZ).get(str)).LIZ(context, str);
        }
        return this.LIZIZ.LIZ(context, str);
    }
}
