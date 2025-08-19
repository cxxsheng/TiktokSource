package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042850d8S {
    public static AbstractC1042870d8U LIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Intrinsics.areEqual(clazz, C1042900d8X.class)) {
            return new C1042900d8X(0);
        }
        if (Intrinsics.areEqual(clazz, C1041710d6c.class)) {
            return new C1041710d6c(0);
        }
        if (Intrinsics.areEqual(clazz, C1040760d55.class)) {
            return new C1040760d55(null);
        }
        if (Intrinsics.areEqual(clazz, C1042840d8R.class)) {
            return new C1042840d8R(0);
        }
        if (Intrinsics.areEqual(clazz, C1042880d8V.class)) {
            return new C1042880d8V(0);
        }
        if (Intrinsics.areEqual(clazz, C1040850d5E.class)) {
            return new C1040850d5E(0);
        }
        if (Intrinsics.areEqual(clazz, C1041750d6g.class)) {
            return new C1041750d6g(0);
        }
        if (Intrinsics.areEqual(clazz, C1042910d8Y.class)) {
            return new C1042910d8Y(0);
        }
        if (Intrinsics.areEqual(clazz, C1042860d8T.class)) {
            return new C1042860d8T(0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported event type: ");
        sb.append(clazz);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
