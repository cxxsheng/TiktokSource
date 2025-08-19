package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10lX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19382410lX {
    public static C19382310lW LIZ(String expKey, Map map) {
        String str;
        Intrinsics.checkNotNullParameter(expKey, "expKey");
        Intrinsics.checkNotNullParameter(map, "map");
        Object obj = map.get("label_date");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        return new C19382310lW(expKey, str, map, null);
    }
}
