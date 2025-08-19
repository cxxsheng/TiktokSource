package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06O4, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06O4 {
    public final int LIZ;
    public final Float LIZIZ;
    public final Float LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    public C06O4() {
        this(0, 0, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C06O4)) {
            return false;
        }
        C06O4 c06o4 = (C06O4) obj;
        return this.LIZ == c06o4.LIZ && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c06o4.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c06o4.LIZJ) && this.LIZLLL == c06o4.LIZLLL && this.LJ == c06o4.LJ && this.LJFF == c06o4.LJFF && this.LJI == c06o4.LJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Float f = this.LIZIZ;
        int iHashCode = (i + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZJ;
        return ((((((((iHashCode + (f2 != null ? f2.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitLocationConfig(initGravity=");
        sb.append(this.LIZ);
        sb.append(", initX=");
        sb.append(this.LIZIZ);
        sb.append(", initY=");
        sb.append(this.LIZJ);
        sb.append(", leftX=");
        sb.append(this.LIZLLL);
        sb.append(", topY=");
        sb.append(this.LJ);
        sb.append(", rightX=");
        sb.append(this.LJFF);
        sb.append(", bottomY=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C06O4(int i, int i2, int i3) {
        int i4;
        int i5;
        i = (i3 & 1) != 0 ? 3 : i;
        if ((i3 & 8) != 0) {
            i4 = -1;
        } else {
            i4 = 0;
        }
        if ((i3 & 16) != 0) {
            i5 = -1;
        } else {
            i5 = 0;
        }
        int i6 = (i3 & 32) != 0 ? -1 : 0;
        i2 = (i3 & 64) != 0 ? -1 : i2;
        this.LIZ = i;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i2;
    }
}
