package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006360cBb {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1006360cBb)) {
            return false;
        }
        C1006360cBb c1006360cBb = (C1006360cBb) obj;
        return Intrinsics.areEqual(this.LIZ, c1006360cBb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1006360cBb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1006360cBb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1006360cBb.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TargetViewInfo(module=");
        sb.append(this.LIZ);
        sb.append(", entranceName=");
        sb.append(this.LIZIZ);
        sb.append(", cardType=");
        sb.append(this.LIZJ);
        sb.append(", targetView=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1006360cBb(String module, String entranceName, Integer num, String str) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(entranceName, "entranceName");
        this.LIZ = module;
        this.LIZIZ = entranceName;
        this.LIZJ = num;
        this.LIZLLL = str;
    }
}
