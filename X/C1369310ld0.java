package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ld0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369310ld0 {
    public final C1369290lcy LIZ;
    public final C1369290lcy LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1369310ld0)) {
            return false;
        }
        C1369310ld0 c1369310ld0 = (C1369310ld0) obj;
        return Intrinsics.areEqual(this.LIZ, c1369310ld0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1369310ld0.LIZIZ);
    }

    public final int hashCode() {
        C1369290lcy c1369290lcy = this.LIZ;
        int iHashCode = (c1369290lcy == null ? 0 : c1369290lcy.hashCode()) * 31;
        C1369290lcy c1369290lcy2 = this.LIZIZ;
        return iHashCode + (c1369290lcy2 != null ? c1369290lcy2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabSelectedParams(selectedItem=");
        sb.append(this.LIZ);
        sb.append(", cancelItem=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1369310ld0() {
        this(null, null);
    }

    public C1369310ld0(C1369290lcy c1369290lcy, C1369290lcy c1369290lcy2) {
        this.LIZ = c1369290lcy;
        this.LIZIZ = c1369290lcy2;
    }
}
