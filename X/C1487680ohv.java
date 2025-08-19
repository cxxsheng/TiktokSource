package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487680ohv implements InterfaceC1487730oi0 {
    public final C0A7J LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1487680ohv) && Intrinsics.areEqual(this.LIZ, ((C1487680ohv) obj).LIZ);
    }

    public final int hashCode() {
        C0A7J c0a7j = this.LIZ;
        if (c0a7j == null) {
            return 0;
        }
        return c0a7j.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonGuideStateShow(message=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1487680ohv(C0A7J c0a7j) {
        this.LIZ = c0a7j;
    }
}
