package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LUK extends C0FDV {
    public final String LIZ;
    public final boolean LIZIZ;
    public final List<C1842120xvb> LIZJ;
    public final List<C1842120xvb> LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LUK)) {
            return false;
        }
        C0LUK c0luk = (C0LUK) obj;
        return Intrinsics.areEqual(this.LIZ, c0luk.LIZ) && this.LIZIZ == c0luk.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0luk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0luk.LIZLLL) && this.LJ == c0luk.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactLoadSuccessNew(fullDataList.size = ");
        sb.append(this.LIZJ.size());
        sb.append(", (newDataList.size = ");
        sb.append(this.LIZLLL.size());
        sb.append(" isLoadMore: ");
        sb.append(this.LIZIZ);
        sb.append(" hasMore: ");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LUK(String str, boolean z, boolean z2, List fullDataList, List newDataList) {
        super(0);
        Intrinsics.checkNotNullParameter(fullDataList, "fullDataList");
        Intrinsics.checkNotNullParameter(newDataList, "newDataList");
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = fullDataList;
        this.LIZLLL = newDataList;
        this.LJ = z2;
    }
}
