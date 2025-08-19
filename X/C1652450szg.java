package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652450szg {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final C1651860syj LIZLLL;
    public final int LJ;
    public final int LJFF;

    public C1652450szg() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1652450szg)) {
            return false;
        }
        C1652450szg c1652450szg = (C1652450szg) obj;
        return this.LIZ == c1652450szg.LIZ && this.LIZIZ == c1652450szg.LIZIZ && this.LIZJ == c1652450szg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1652450szg.LIZLLL) && this.LJ == c1652450szg.LJ && this.LJFF == c1652450szg.LJFF;
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        C1651860syj c1651860syj = this.LIZLLL;
        return ((((i + (c1651860syj == null ? 0 : c1651860syj.hashCode())) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveSelectedStatus(needSelect=");
        sb.append(this.LIZ);
        sb.append(", pagePos=");
        sb.append(this.LIZIZ);
        sb.append(", pos=");
        sb.append(this.LIZJ);
        sb.append(", dialogIconModel=");
        sb.append(this.LIZLLL);
        sb.append(", pageType=");
        sb.append(this.LJ);
        sb.append(", counterPosition=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1652450szg(int i) {
        this(false, -1, -1, null, 0, -1);
    }

    public C1652450szg(boolean z, int i, int i2, C1651860syj c1651860syj, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = c1651860syj;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
