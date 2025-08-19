package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUH {
    public final boolean LIZ;
    public final List<C925560a5H> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUH)) {
            return false;
        }
        C0UUH c0uuh = (C0UUH) obj;
        return this.LIZ == c0uuh.LIZ && Intrinsics.areEqual(this.LIZIZ, c0uuh.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C925560a5H> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSSeasonData(needShow=");
        sb.append(this.LIZ);
        sb.append(", seasonList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UUH(boolean z, List<C925560a5H> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
