package androidx.navigation;

import X.C2211251BZo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class NavOptions {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;

    public static final class Builder {
        public boolean LIZ;
        public String LIZJ;
        public boolean LIZLLL;
        public boolean LJ;
        public int LIZIZ = -1;
        public int LJFF = -1;
        public int LJI = -1;
        public int LJII = -1;
        public int LJIIIIZZ = -1;

        public final NavOptions build() {
            String str = this.LIZJ;
            if (str != null) {
                return new NavOptions(this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, str, this.LIZ, false, this.LIZLLL, this.LJ);
            }
            return new NavOptions(this.LIZ, false, this.LIZIZ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ);
        }

        public final Builder setEnterAnim(int i) {
            this.LJFF = i;
            return this;
        }

        public final Builder setExitAnim(int i) {
            this.LJI = i;
            return this;
        }

        public final Builder setLaunchSingleTop(boolean z) {
            this.LIZ = z;
            return this;
        }

        public final Builder setPopEnterAnim(int i) {
            this.LJII = i;
            return this;
        }

        public final Builder setPopExitAnim(int i) {
            this.LJIIIIZZ = i;
            return this;
        }

        public final Builder setPopUpTo(int i, boolean z) {
            this.LIZIZ = i;
            this.LIZJ = null;
            this.LIZLLL = z;
            this.LJ = false;
            return this;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i = (((((this.LIZ ? 1 : 0) * 31) + (this.LIZIZ ? 1 : 0)) * 31) + this.LIZJ) * 31;
        String str = this.LJIIIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return ((((((((((((i + iHashCode) * 31) + (this.LIZLLL ? 1 : 0)) * 31) + (this.LJ ? 1 : 0)) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavOptions(");
        if (this.LIZ) {
            sb.append("launchSingleTop ");
        }
        if (this.LIZIZ) {
            sb.append("restoreState ");
        }
        if (this.LJIIIZ == null) {
            int i = this.LIZJ;
        } else {
            sb.append("popUpTo(");
            String str = this.LJIIIZ;
            if (str != null) {
                sb.append(str);
            } else {
                sb.append("0x");
                sb.append(Integer.toHexString(this.LIZJ));
            }
            if (this.LIZLLL) {
                sb.append(" inclusive");
            }
            if (this.LJ) {
                sb.append(" saveState");
            }
            sb.append(")");
        }
        if (this.LJFF != -1 || this.LJI != -1 || this.LJII != -1 || this.LJIIIIZZ != -1) {
            sb.append("anim(enterAnim=0x");
            sb.append(Integer.toHexString(this.LJFF));
            sb.append(" exitAnim=0x");
            sb.append(Integer.toHexString(this.LJI));
            sb.append(" popEnterAnim=0x");
            sb.append(Integer.toHexString(this.LJII));
            sb.append(" popExitAnim=0x");
            sb.append(Integer.toHexString(this.LJIIIIZZ));
            sb.append(")");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NavOptions)) {
            return false;
        }
        NavOptions navOptions = (NavOptions) obj;
        if (this.LIZ == navOptions.LIZ && this.LIZIZ == navOptions.LIZIZ && this.LIZJ == navOptions.LIZJ && Intrinsics.areEqual(this.LJIIIZ, navOptions.LJIIIZ) && this.LIZLLL == navOptions.LIZLLL && this.LJ == navOptions.LJ && this.LJFF == navOptions.LJFF && this.LJI == navOptions.LJI && this.LJII == navOptions.LJII && this.LJIIIIZZ == navOptions.LJIIIIZZ) {
            return true;
        }
        return false;
    }

    public NavOptions(boolean z, boolean z2, int i, boolean z3, boolean z4, int i2, int i3, int i4, int i5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
    }

    public NavOptions(int i, int i2, int i3, int i4, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this(z, z2, C2211251BZo.LIZ(str).hashCode(), z3, z4, i, i2, i3, i4);
        this.LJIIIZ = str;
    }
}
