package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407010Fqq {
    public final C409940FvZ[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C407010Fqq) && Intrinsics.areEqual(this.LIZ, ((C407010Fqq) obj).LIZ);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollPercentEvent(items=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C407010Fqq(C409940FvZ[] items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = items;
    }
}
