package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486660ogH {
    public static final void LIZ(Class serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Service not found: ");
        sb.append(serviceCls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
