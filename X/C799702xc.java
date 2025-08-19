package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C799702xc {
    public final String LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C799702xc)) {
            return false;
        }
        C799702xc c799702xc = (C799702xc) obj;
        return Intrinsics.areEqual(this.LIZ, c799702xc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c799702xc.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbilityConfig(id=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C799702xc(String id, Object obj) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = obj;
    }
}
