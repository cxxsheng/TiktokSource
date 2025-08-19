package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780510Uco implements InterfaceC780500Ucn {
    public final boolean LIZ;
    public final Throwable LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780510Uco)) {
            return false;
        }
        C780510Uco c780510Uco = (C780510Uco) obj;
        return this.LIZ == c780510Uco.LIZ && Intrinsics.areEqual(this.LIZIZ, c780510Uco.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Throwable th = this.LIZIZ;
        return i + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendListSkeletonViewItem(isLoading=");
        sb.append(this.LIZ);
        sb.append(", error=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780510Uco(boolean z) {
        this.LIZ = z;
    }
}
