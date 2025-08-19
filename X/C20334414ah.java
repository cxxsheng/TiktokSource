package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14ah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20334414ah {
    public final boolean LIZ;
    public final C20334314ag LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20334414ah)) {
            return false;
        }
        C20334414ah c20334414ah = (C20334414ah) obj;
        return this.LIZ == c20334414ah.LIZ && Intrinsics.areEqual(this.LIZIZ, c20334414ah.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        C20334314ag c20334314ag = this.LIZIZ;
        return i + (c20334314ag == null ? 0 : c20334314ag.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchResult(success=");
        sb.append(this.LIZ);
        sb.append(", syncCursor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20334414ah(boolean z, C20334314ag c20334314ag) {
        this.LIZ = z;
        this.LIZIZ = c20334314ag;
    }
}
