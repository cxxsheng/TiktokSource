package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972310bIg {
    public final String LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C972310bIg)) {
            return false;
        }
        C972310bIg c972310bIg = (C972310bIg) obj;
        return Intrinsics.areEqual(this.LIZ, c972310bIg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c972310bIg.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshResult(tag=");
        sb.append(this.LIZ);
        sb.append(", isSuc=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C972310bIg(String tag, Boolean bool) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = bool;
    }
}
