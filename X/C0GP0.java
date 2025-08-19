package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GP0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GP0 {
    public final List<AigcGenerationStruct> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final Long LIZLLL;
    public final Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GP0)) {
            return false;
        }
        C0GP0 c0gp0 = (C0GP0) obj;
        return Intrinsics.areEqual(this.LIZ, c0gp0.LIZ) && this.LIZIZ == c0gp0.LIZIZ && this.LIZJ == c0gp0.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0gp0.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gp0.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Long l = this.LIZLLL;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJ;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoraRecordFetcherModel(recordList=");
        sb.append(this.LIZ);
        sb.append(", localCursor=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", limitExceededCounts=");
        sb.append(this.LIZLLL);
        sb.append(", totalCounts=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0GP0(List list, int i, boolean z) {
        this(list, i, z, null, null);
    }

    public C0GP0(List<AigcGenerationStruct> recordList, int i, boolean z, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(recordList, "recordList");
        this.LIZ = recordList;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = l;
        this.LJ = l2;
    }
}
