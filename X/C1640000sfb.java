package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640000sfb {
    public final List<Integer> LIZ;
    public int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1640000sfb)) {
            return false;
        }
        C1640000sfb c1640000sfb = (C1640000sfb) obj;
        return Intrinsics.areEqual(this.LIZ, c1640000sfb.LIZ) && this.LIZIZ == c1640000sfb.LIZIZ;
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("count is ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1640000sfb(List<Integer> assetIdList, int i) {
        Intrinsics.checkNotNullParameter(assetIdList, "assetIdList");
        this.LIZ = assetIdList;
        this.LIZIZ = i;
    }
}
