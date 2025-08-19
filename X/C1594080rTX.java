package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rTX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1594080rTX {
    public final Object LIZ;
    public final boolean LIZIZ;

    public Object LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZ() {
        Boolean bool;
        Object objLIZJ = LIZJ();
        if ((objLIZJ instanceof Boolean) && (bool = (Boolean) objLIZJ) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final int LIZIZ(int i) {
        Number number;
        Object objLIZJ = LIZJ();
        if ((objLIZJ instanceof Number) && (number = (Number) objLIZJ) != null) {
            return number.intValue();
        }
        return i;
    }

    public final String LIZLLL(String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "default");
        Object objLIZJ = LIZJ();
        if ((objLIZJ instanceof String) && (str2 = (String) objLIZJ) != null) {
            return str2;
        }
        return str;
    }

    public C1594080rTX(Object result, boolean z) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
        this.LIZIZ = z;
    }
}
