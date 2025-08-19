package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ezN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114100ezN {
    public static final Map<String, InterfaceC1114110ezO> LIZ = new LinkedHashMap();

    public static InterfaceC1114110ezO LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (InterfaceC1114110ezO) ((LinkedHashMap) LIZ).get(key);
    }
}
