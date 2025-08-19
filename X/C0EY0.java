package X;

import android.graphics.Shader;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EY0, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EY0 extends C0F4T {
    public final List<C0FBA> LIZLLL;
    public final List<Float> LJ = null;
    public final long LJFF;
    public final long LJI;
    public final int LJII;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZLLL.hashCode() * 31;
        List<Float> list = this.LJ;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        return ((((((iHashCode2 + iHashCode) * 31) + C0EYM.LJFF(this.LJFF)) * 31) + C0EYM.LJFF(this.LJI)) * 31) + this.LJII;
    }

    public final String toString() {
        String strRelease;
        String strRelease2 = "";
        if (!C0EX3.LIZIZ(this.LJFF)) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start=");
            sb.append((Object) C0EYM.LJIIIZ(this.LJFF));
            sb.append(", ");
            strRelease = StringBuilderCache.release(sb);
        }
        if (C0EX3.LIZIZ(this.LJI)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("end=");
            sb2.append((Object) C0EYM.LJIIIZ(this.LJI));
            sb2.append(", ");
            strRelease2 = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("LinearGradient(colors=");
        sb3.append(this.LIZLLL);
        sb3.append(", stops=");
        sb3.append(this.LJ);
        sb3.append(", ");
        sb3.append(strRelease);
        sb3.append(strRelease2);
        sb3.append("tileMode=");
        sb3.append((Object) C0EY2.LIZ(this.LJII));
        sb3.append(')');
        return StringBuilderCache.release(sb3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0EY0)) {
            return false;
        }
        C0EY0 c0ey0 = (C0EY0) obj;
        if (Intrinsics.areEqual(this.LIZLLL, c0ey0.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ey0.LJ) && C0EYM.LIZIZ(this.LJFF, c0ey0.LJFF) && C0EYM.LIZIZ(this.LJI, c0ey0.LJI) && this.LJII == c0ey0.LJII) {
            return true;
        }
        return false;
    }

    @Override // X.C0F4T
    public final Shader LIZIZ(long j) {
        float fLIZLLL;
        float fLJ;
        float fLIZLLL2;
        float fLJ2;
        if (C0EYM.LIZLLL(this.LJFF) == Float.POSITIVE_INFINITY) {
            fLIZLLL = C387000Ezf.LIZLLL(j);
        } else {
            fLIZLLL = C0EYM.LIZLLL(this.LJFF);
        }
        if (C0EYM.LJ(this.LJFF) == Float.POSITIVE_INFINITY) {
            fLJ = C387000Ezf.LIZIZ(j);
        } else {
            fLJ = C0EYM.LJ(this.LJFF);
        }
        if (C0EYM.LIZLLL(this.LJI) == Float.POSITIVE_INFINITY) {
            fLIZLLL2 = C387000Ezf.LIZLLL(j);
        } else {
            fLIZLLL2 = C0EYM.LIZLLL(this.LJI);
        }
        if (C0EYM.LJ(this.LJI) == Float.POSITIVE_INFINITY) {
            fLJ2 = C387000Ezf.LIZIZ(j);
        } else {
            fLJ2 = C0EYM.LJ(this.LJI);
        }
        return C0EV0.LIZ(this.LJII, this.LIZLLL, this.LJ, C0EX3.LIZ(fLIZLLL, fLJ), C0EX3.LIZ(fLIZLLL2, fLJ2));
    }

    public C0EY0(List list, long j, long j2, int i) {
        this.LIZLLL = list;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = i;
    }
}
