package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vuD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764380vuD extends AbstractC1764420vuH {
    public final int LIZ;
    public final int LIZIZ;
    public final Double LIZJ;
    public final String LIZLLL;
    public final Object LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1764380vuD)) {
            return false;
        }
        C1764380vuD c1764380vuD = (C1764380vuD) obj;
        return this.LIZ == c1764380vuD.LIZ && this.LIZIZ == c1764380vuD.LIZIZ && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1764380vuD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1764380vuD.LIZLLL) && Intrinsics.areEqual(this.LJ, c1764380vuD.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Double d = this.LIZJ;
        int iHashCode = (i + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.LJ;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoState(type=");
        sb.append(this.LIZ);
        sb.append(", ext=");
        sb.append(this.LIZIZ);
        sb.append(", f=");
        sb.append(this.LIZJ);
        sb.append(", msg=");
        sb.append(this.LIZLLL);
        sb.append(", obj=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1764380vuD(int i, int i2, Double d, String str, Object obj) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = d;
        this.LIZLLL = str;
        this.LJ = obj;
    }
}
