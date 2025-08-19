package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m4R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386320m4R {
    public final C1386470m4g LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1386320m4R) && Intrinsics.areEqual(this.LIZ, ((C1386320m4R) obj).LIZ);
    }

    public final int hashCode() {
        C1386470m4g c1386470m4g = this.LIZ;
        if (c1386470m4g == null) {
            return 0;
        }
        return c1386470m4g.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishStates(publishButtonStatus=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1386320m4R(C1386470m4g c1386470m4g) {
        this.LIZ = c1386470m4g;
    }
}
