package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FDT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FDT extends C0FDV {
    public final List<IMContact> LIZ;
    public final List<IMContact> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FDT)) {
            return false;
        }
        C0FDT c0fdt = (C0FDT) obj;
        return Intrinsics.areEqual(this.LIZ, c0fdt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fdt.LIZIZ) && this.LIZJ == c0fdt.LIZJ && this.LIZLLL == c0fdt.LIZLLL;
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactLoadSuccess(fullDataList.size = ");
        sb.append(this.LIZ.size());
        sb.append(", isLoadMore: ");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FDT(boolean z, List fullDataList, List newDataList, boolean z2) {
        Intrinsics.checkNotNullParameter(fullDataList, "fullDataList");
        Intrinsics.checkNotNullParameter(newDataList, "newDataList");
        this.LIZ = fullDataList;
        this.LIZIZ = newDataList;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
