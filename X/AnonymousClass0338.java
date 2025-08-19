package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0338, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0338 {
    public final boolean LIZ;

    public AnonymousClass0338() {
        this(false, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0338)) {
            return false;
        }
        AnonymousClass0338 anonymousClass0338 = (AnonymousClass0338) obj;
        anonymousClass0338.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && this.LIZ == anonymousClass0338.LIZ;
    }

    public final int hashCode() {
        return 0 + (this.LIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoPlayConfig(hitTargetRegionDelegate=");
        sb.append((Object) null);
        sb.append(", withAiPlayHandler=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0338(boolean z, int i) {
        this.LIZ = (i & 2) != 0 ? false : z;
    }
}
