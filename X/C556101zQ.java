package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01zQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C556101zQ {
    public static final String LIZ(Map<String, ? extends Object> map, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return "true";
            }
            return "false";
        }
        return null;
    }
}
