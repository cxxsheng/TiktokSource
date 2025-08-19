package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nZP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443960nZP {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final List<C1443960nZP> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1443960nZP)) {
            return false;
        }
        C1443960nZP c1443960nZP = (C1443960nZP) obj;
        return Intrinsics.areEqual(this.LIZ, c1443960nZP.LIZ) && this.LIZIZ == c1443960nZP.LIZIZ && this.LIZJ == c1443960nZP.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1443960nZP.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        List<C1443960nZP> list = this.LIZLLL;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Dot(keva_key=");
        sb.append(this.LIZ);
        sb.append(", appear_mode=");
        sb.append(this.LIZIZ);
        sb.append(", disappear_mode=");
        sb.append(this.LIZJ);
        sb.append(", subitems=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1443960nZP(int i, int i2, String keva_key, int i3) {
        i = (i3 & 2) != 0 ? 0 : i;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        Intrinsics.checkNotNullParameter(keva_key, "keva_key");
        this.LIZ = keva_key;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = null;
    }
}
