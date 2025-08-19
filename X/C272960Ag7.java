package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ag7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272960Ag7 {
    public static final void LIZ(String key, String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            ((HashMap) map).put(key, str);
        }
    }
}
