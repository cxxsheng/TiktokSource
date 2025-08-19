package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0IUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471540IUj {
    public static final Map<String, C1744470vO6> LIZ = new LinkedHashMap();

    public static C1744470vO6 LIZ(String str) {
        if (str == null) {
            return null;
        }
        for (Map.Entry entry : ((LinkedHashMap) LIZ).entrySet()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) StringsKt__StringsKt.substringAfterLast$default((String) entry.getKey(), "/", (String) null, 2, (Object) null), false, 2, (Object) null)) {
                return (C1744470vO6) entry.getValue();
            }
        }
        return null;
    }
}
