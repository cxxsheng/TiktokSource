package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21248717ys {
    public static final void LIZ(Class<?> interfaceType, InterfaceC21248117ym<?> existing, InterfaceC21248117ym<?> current) {
        Intrinsics.checkNotNullParameter(interfaceType, "interfaceType");
        Intrinsics.checkNotNullParameter(existing, "existing");
        Intrinsics.checkNotNullParameter(current, "current");
        if (C21248617yr.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interface ");
            sb.append(interfaceType);
            sb.append(" has more than 1 implementations: ");
            sb.append(existing);
            sb.append(", ");
            sb.append(current);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                C21248617yr.LIZJ.error(strRelease);
            }
        }
    }
}
