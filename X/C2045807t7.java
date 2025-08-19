package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07t7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2045807t7 {
    public static final void LIZ(String key, String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            ((HashMap) map).put(key, str);
        }
    }
}
