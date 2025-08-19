package X;

import com.bytedance.android.ec.yata.YaTaInstance;

/* renamed from: X.0DsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357000DsN {
    public static boolean LIZ(YaTaInstance yaTaInstance) {
        Boolean bool;
        Object objLJIIIIZZ = null;
        if (yaTaInstance != null) {
            objLJIIIIZZ = yaTaInstance.LJIIIIZZ("has_more");
        }
        if ((objLJIIIIZZ instanceof Boolean) && (bool = (Boolean) objLJIIIIZZ) != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
