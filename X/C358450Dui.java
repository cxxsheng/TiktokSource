package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358450Dui {
    public static final Object LIZ(Object obj, String key) {
        Map map;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!(obj instanceof Map) || (map = (Map) obj) == null) {
            return null;
        }
        return map.get(key);
    }
}
