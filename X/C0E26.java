package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E26, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E26 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final Map<String, Object> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0E26)) {
            return false;
        }
        C0E26 c0e26 = (C0E26) obj;
        return Intrinsics.areEqual(this.LIZ, c0e26.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0e26.LIZIZ) && this.LIZJ == c0e26.LIZJ && this.LIZLLL == c0e26.LIZLLL && this.LJ == c0e26.LJ && this.LJFF == c0e26.LJFF && this.LJI == c0e26.LJI && this.LJII == c0e26.LJII && this.LJIIIIZZ == c0e26.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c0e26.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderListTabItemInfo(tabName=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", leftTabId=");
        sb.append(this.LIZJ);
        sb.append(", tabId=");
        sb.append(this.LIZLLL);
        sb.append(", rightTabId=");
        sb.append(this.LJ);
        sb.append(", isSelected=");
        sb.append(this.LJFF);
        sb.append(", isFirst=");
        sb.append(this.LJI);
        sb.append(", isLast=");
        sb.append(this.LJII);
        sb.append(", isFixed=");
        sb.append(this.LJIIIIZZ);
        sb.append(", originProps=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0E26(String tabName, String str, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, Map<String, ? extends Object> originProps) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(originProps, "originProps");
        this.LIZ = tabName;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = originProps;
    }
}
