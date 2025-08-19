package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710590uVS {
    public final boolean LIZ;
    public final C1710650uVY LIZIZ;
    public final List<InterfaceC1710670uVa<? extends C05I4>> LIZJ;
    public final List<InterfaceC1710680uVb> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1710590uVS)) {
            return false;
        }
        C1710590uVS c1710590uVS = (C1710590uVS) obj;
        return this.LIZ == c1710590uVS.LIZ && Intrinsics.areEqual(this.LIZIZ, c1710590uVS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1710590uVS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1710590uVS.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C1710650uVY c1710650uVY = this.LIZIZ;
        return ((((i + (c1710650uVY == null ? 0 : c1710650uVY.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DelegateCellHolder(useHolderCache=");
        sb.append(this.LIZ);
        sb.append(", rootViewProvider=");
        sb.append(this.LIZIZ);
        sb.append(", cellHoldersList=");
        sb.append(this.LIZJ);
        sb.append(", containersList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1710590uVS(boolean z, C1710650uVY c1710650uVY, List<InterfaceC1710670uVa<? extends C05I4>> cellHoldersList, List<InterfaceC1710680uVb> containersList) {
        Intrinsics.checkNotNullParameter(cellHoldersList, "cellHoldersList");
        Intrinsics.checkNotNullParameter(containersList, "containersList");
        this.LIZ = z;
        this.LIZIZ = c1710650uVY;
        this.LIZJ = cellHoldersList;
        this.LIZLLL = containersList;
    }
}
