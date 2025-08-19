package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wc8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791610wc8 {
    public static C1791600wc7 LIZ(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify failed. ");
        sb.append(errorMsg);
        return new C1791600wc7(3, StringBuilderCache.release(sb));
    }

    public static C1791600wc7 LIZJ(String successMsg) {
        Intrinsics.checkNotNullParameter(successMsg, "successMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify success. ");
        sb.append(successMsg);
        return new C1791600wc7(0, StringBuilderCache.release(sb));
    }

    public final C1791600wc7 LIZIZ(InterfaceC1790950wb4 pzComponent) {
        Intrinsics.checkNotNullParameter(pzComponent, "pzComponent");
        if (pzComponent.LIZ()) {
            if (pzComponent.LIZIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("verify downgrade. ");
                sb.append("");
                return new C1791600wc7(4, StringBuilderCache.release(sb));
            }
            return LIZJ("");
        }
        return LIZ("");
    }
}
