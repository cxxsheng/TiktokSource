package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0omG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490370omG {
    public final Map<String, String> LIZ = new HashMap();

    public final void LIZ(Object obj, String str) {
        if (obj != null) {
            if (obj instanceof String) {
                C1490360omF c1490360omF = InterfaceC1490350omE.LIZ;
                ((HashMap) this.LIZ).put(str, c1490360omF.LIZ((String) obj));
                return;
            }
            if (obj instanceof Integer) {
                String strValueOf = String.valueOf(((Integer) obj).intValue());
                C1490360omF c1490360omF2 = InterfaceC1490350omE.LIZ;
                ((HashMap) this.LIZ).put(str, c1490360omF2.LIZ(strValueOf));
                return;
            }
            if (obj instanceof Long) {
                String strValueOf2 = String.valueOf(((Long) obj).longValue());
                C1490360omF c1490360omF3 = InterfaceC1490350omE.LIZ;
                ((HashMap) this.LIZ).put(str, c1490360omF3.LIZ(strValueOf2));
                return;
            }
            String json = GsonProtectorUtils.toJson(C1007840cDz.LIZIZ(), obj);
            C1490360omF c1490360omF4 = InterfaceC1490350omE.LIZ;
            ((HashMap) this.LIZ).put(str, c1490360omF4.LIZ(json));
        }
    }
}
