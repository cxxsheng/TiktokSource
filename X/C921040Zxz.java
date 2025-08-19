package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921040Zxz {
    public static final void LIZ(String key, String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            map.put(key, str);
        }
    }
}
