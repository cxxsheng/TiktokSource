package X;

import com.bytedance.android.ec.yata.YaTaInstance;
import java.util.Map;

/* renamed from: X.0Dx3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359900Dx3 {
    public static Boolean LIZ(YaTaInstance yaTaInstance, Boolean bool) {
        Object objLJIIIIZZ;
        Boolean bool2;
        Map map;
        Object obj = null;
        if (yaTaInstance != null) {
            objLJIIIIZZ = yaTaInstance.LJIIIIZZ("pagination");
        } else {
            objLJIIIIZZ = null;
        }
        if ((objLJIIIIZZ instanceof Map) && (map = (Map) objLJIIIIZZ) != null) {
            obj = map.get("has_more");
        }
        if ((obj instanceof Boolean) && (bool2 = (Boolean) obj) != null) {
            return bool2;
        }
        return bool;
    }
}
