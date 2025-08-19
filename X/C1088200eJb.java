package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088200eJb {
    public final int LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1088200eJb)) {
            return false;
        }
        C1088200eJb c1088200eJb = (C1088200eJb) obj;
        return this.LIZ == c1088200eJb.LIZ && Intrinsics.areEqual(this.LIZIZ, c1088200eJb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1088200eJb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1088200eJb.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaShareIconConfig(iconResLight=");
        sb.append(this.LIZ);
        sb.append(", iconResDark=");
        sb.append(this.LIZIZ);
        sb.append(", tintResLight=");
        sb.append(this.LIZJ);
        sb.append(", tintResDark=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1088200eJb(int i, Integer num, Integer num2, int i2) {
        num = (i2 & 2) != 0 ? null : num;
        num2 = (i2 & 4) != 0 ? null : num2;
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = null;
    }
}
