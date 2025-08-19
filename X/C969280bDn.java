package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0bDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969280bDn {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void LIZ(InterfaceC969270bDm<T> interfaceC969270bDm, String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, T> params = interfaceC969270bDm.getParams();
        if (TypeIntrinsics.isMutableMap(params) && params != null) {
            params.put(key, value);
        }
    }
}
