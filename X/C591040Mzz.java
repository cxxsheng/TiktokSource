package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591040Mzz {
    public static final HashMap<String, Boolean> LIZ;

    static {
        new Object() { // from class: X.0N00
        };
        LIZ = new HashMap<>();
    }

    public static boolean LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Boolean bool = LIZ.get(id);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public static void LIZIZ(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        LIZ.put(id, Boolean.valueOf(z));
    }
}
