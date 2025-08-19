package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229680hzn implements InterfaceC534800KrT {
    public final C1230080i0R LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExitEvent, param:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C1229680hzn(C1230080i0R param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
    }
}
