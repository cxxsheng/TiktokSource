package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ucm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780490Ucm implements InterfaceC780500Ucn {
    public final boolean LIZ;
    public final Throwable LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780490Ucm)) {
            return false;
        }
        C780490Ucm c780490Ucm = (C780490Ucm) obj;
        return this.LIZ == c780490Ucm.LIZ && Intrinsics.areEqual(this.LIZIZ, c780490Ucm.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Throwable th = this.LIZIZ;
        return i + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CourseInfoSkeletonViewItem(isLoading=");
        sb.append(this.LIZ);
        sb.append(", error=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780490Ucm(boolean z) {
        this.LIZ = z;
    }
}
