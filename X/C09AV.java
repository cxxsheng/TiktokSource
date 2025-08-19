package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09AV, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09AV {
    public final C09AU LIZ;
    public final C09AT LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C09AV)) {
            return false;
        }
        C09AV c09av = (C09AV) obj;
        return Intrinsics.areEqual(this.LIZ, c09av.LIZ) && Intrinsics.areEqual(this.LIZIZ, c09av.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C09AT c09at = this.LIZIZ;
        return iHashCode + (c09at == null ? 0 : c09at.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupTitleVO(specTitleVO=");
        sb.append(this.LIZ);
        sb.append(", chartEntryVO=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C09AV(C09AU specTitleVO, C09AT c09at) {
        Intrinsics.checkNotNullParameter(specTitleVO, "specTitleVO");
        this.LIZ = specTitleVO;
        this.LIZIZ = c09at;
    }
}
