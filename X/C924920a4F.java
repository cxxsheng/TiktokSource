package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924920a4F {
    public static final Map<String, Class<?>> LIZ = new HashMap();

    @JvmStatic
    public static final void LIZ(String key, Class<?> valueType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        ((HashMap) LIZ).put(key, valueType);
    }
}
