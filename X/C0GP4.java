package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GP4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GP4 {
    public final boolean LIZ;
    public final List<AigcGenerationStruct> LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GP4)) {
            return false;
        }
        C0GP4 c0gp4 = (C0GP4) obj;
        return this.LIZ == c0gp4.LIZ && Intrinsics.areEqual(this.LIZIZ, c0gp4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gp4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gp4.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIRecordListModel(isInitialState=");
        sb.append(this.LIZ);
        sb.append(", recordList=");
        sb.append(this.LIZIZ);
        sb.append(", limitExceededCounts=");
        sb.append(this.LIZJ);
        sb.append(", totalCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GP4(List recordList, boolean z, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(recordList, "recordList");
        this.LIZ = z;
        this.LIZIZ = recordList;
        this.LIZJ = l;
        this.LIZLLL = l2;
    }
}
