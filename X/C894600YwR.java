package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894600YwR {
    public static final HashMap<String, C898630Z7a> LIZ = new HashMap<>();

    public static C898630Z7a LIZ(String str) {
        if (str == null) {
            return null;
        }
        if (!Intrinsics.areEqual(str, "general_search") && !Intrinsics.areEqual(str, "cachalot_general")) {
            return LIZ.get(str);
        }
        return LIZ.get("general");
    }
}
