package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1869407Dt {
    public static final Map<String, String> LIZ = new HashMap();

    @JvmStatic
    public static final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap map = (HashMap) LIZ;
        if (!map.containsKey(key)) {
            return "";
        }
        return (String) map.get(key);
    }
}
