package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SoS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736770SoS {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C736770SoS)) {
            return false;
        }
        C736770SoS c736770SoS = (C736770SoS) obj;
        return Intrinsics.areEqual(this.LIZ, c736770SoS.LIZ) && this.LIZIZ == c736770SoS.LIZIZ && this.LIZJ == c736770SoS.LIZJ && this.LIZLLL == c736770SoS.LIZLLL && this.LJ == c736770SoS.LJ && Intrinsics.areEqual(this.LJFF, c736770SoS.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Integer num = this.LJFF;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(styleName=");
        sb.append(this.LIZ);
        sb.append(", frameTopMargin=");
        sb.append(this.LIZIZ);
        sb.append(", frameBottomMargin=");
        sb.append(this.LIZJ);
        sb.append(", buzTopMargin=");
        sb.append(this.LIZLLL);
        sb.append(", widthChanged=");
        sb.append(this.LJ);
        sb.append(", newScreenWidth=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C736770SoS(String styleName, int i, int i2, int i3, boolean z, Integer num) {
        Intrinsics.checkNotNullParameter(styleName, "styleName");
        this.LIZ = styleName;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = z;
        this.LJFF = num;
    }
}
