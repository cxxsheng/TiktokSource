package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315210CHc {
    public boolean LIZ;
    public final List<C0CI6> LIZIZ;
    public final C0CI6 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C315210CHc)) {
            return false;
        }
        C315210CHc c315210CHc = (C315210CHc) obj;
        return this.LIZ == c315210CHc.LIZ && Intrinsics.areEqual(this.LIZIZ, c315210CHc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c315210CHc.LIZJ);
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

    public C315210CHc(boolean z, List<C0CI6> newMergeDataList, C0CI6 c0ci6) {
        Intrinsics.checkNotNullParameter(newMergeDataList, "newMergeDataList");
        this.LIZ = z;
        this.LIZIZ = newMergeDataList;
        this.LIZJ = c0ci6;
    }
}
