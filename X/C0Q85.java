package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q85, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q85 {
    public boolean LIZ;
    public final List<C0CI6> LIZIZ;
    public final C0CI6 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Q85)) {
            return false;
        }
        C0Q85 c0q85 = (C0Q85) obj;
        return this.LIZ == c0q85.LIZ && Intrinsics.areEqual(this.LIZIZ, c0q85.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0q85.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        C0CI6 c0ci6 = this.LIZJ;
        return iHashCode + (c0ci6 == null ? 0 : c0ci6.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateResult(hasModified=");
        sb.append(this.LIZ);
        sb.append(", newMergeDataList=");
        sb.append(this.LIZIZ);
        sb.append(", newSelfMergeData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Q85(boolean z, List<C0CI6> newMergeDataList, C0CI6 c0ci6) {
        Intrinsics.checkNotNullParameter(newMergeDataList, "newMergeDataList");
        this.LIZ = z;
        this.LIZIZ = newMergeDataList;
        this.LIZJ = c0ci6;
    }
}
