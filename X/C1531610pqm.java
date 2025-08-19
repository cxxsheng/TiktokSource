package X;

import com.bytedance.forest.Forest;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531610pqm {
    public final Forest LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1531610pqm)) {
            return false;
        }
        C1531610pqm c1531610pqm = (C1531610pqm) obj;
        return Intrinsics.areEqual(this.LIZ, c1531610pqm.LIZ) && this.LIZIZ == c1531610pqm.LIZIZ;
    }

    public final int hashCode() {
        Forest forest = this.LIZ;
        return ((forest == null ? 0 : forest.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForestClientWrapper(forest=");
        sb.append(this.LIZ);
        sb.append(", syncRequest=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1531610pqm(Forest forest, boolean z) {
        this.LIZ = forest;
        this.LIZIZ = z;
    }
}
