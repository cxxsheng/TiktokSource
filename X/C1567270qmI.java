package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567270qmI {
    public int LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;
    public final boolean LJI;
    public boolean LJII;
    public float LJIIIIZZ;

    public C1567270qmI() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1567270qmI)) {
            return false;
        }
        C1567270qmI c1567270qmI = (C1567270qmI) obj;
        return this.LIZ == c1567270qmI.LIZ && this.LIZIZ == c1567270qmI.LIZIZ && this.LIZJ == c1567270qmI.LIZJ && this.LIZLLL == c1567270qmI.LIZLLL && this.LJ == c1567270qmI.LJ && Intrinsics.areEqual(this.LJFF, c1567270qmI.LJFF) && this.LJI == c1567270qmI.LJI && this.LJII == c1567270qmI.LJII && Float.compare(this.LJIIIIZZ, c1567270qmI.LJIIIIZZ) == 0;
    }

    public final int hashCode() {
        int i = ((((((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        return ((((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJIIIIZZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UiParams(mode=");
        sb.append(this.LIZ);
        sb.append(", useMask=");
        sb.append(this.LIZIZ);
        sb.append(", peekHeight=");
        sb.append(this.LIZJ);
        sb.append(", distanceFromTop=");
        sb.append(this.LIZLLL);
        sb.append(", titleBarType=");
        sb.append(this.LJ);
        sb.append(", titleBarContentDescription=");
        sb.append(this.LJFF);
        sb.append(", adaptionBottomNavigationBar=");
        sb.append(this.LJI);
        sb.append(", hideable=");
        sb.append(this.LJII);
        sb.append(", dragOverRate=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1567270qmI(int i) {
        this.LIZ = 2;
        this.LIZIZ = true;
        this.LIZJ = 600;
        this.LIZLLL = 0;
        this.LJ = 2;
        this.LJFF = null;
        this.LJI = true;
        this.LJII = true;
        this.LJIIIIZZ = 1.0f;
    }
}
