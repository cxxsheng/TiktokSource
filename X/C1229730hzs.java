package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229730hzs implements InterfaceC534800KrT {
    public final C1BCP LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterEvent, param:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C1229730hzs(C1BCP param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
    }
}
