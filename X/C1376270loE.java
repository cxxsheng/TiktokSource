package X;

import android.graphics.Path;
import android.graphics.Region;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0loE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376270loE {
    public final int LIZ;
    public final Region LIZIZ;
    public int LIZJ;
    public Path LIZLLL;
    public Path LJ;
    public int LJFF;

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        Path path = this.LJ;
        return ((iHashCode + (path == null ? 0 : path.hashCode())) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChildRegion(key=");
        sb.append(this.LIZ);
        sb.append(", region=");
        sb.append(this.LIZIZ);
        sb.append(", area=");
        sb.append(this.LIZJ);
        sb.append(", path=");
        sb.append(this.LIZLLL);
        sb.append(", intersectPath=");
        sb.append(this.LJ);
        sb.append(", intersectArea=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1376270loE(int i) {
        Region region = new Region();
        Path path = new Path();
        this.LIZ = i;
        this.LIZIZ = region;
        this.LIZJ = 0;
        this.LIZLLL = path;
        this.LJ = null;
        this.LJFF = 0;
    }

    public final boolean equals(Object obj) {
        C1376270loE c1376270loE;
        if (obj instanceof C1376270loE) {
            c1376270loE = (C1376270loE) obj;
        } else {
            c1376270loE = null;
        }
        if (c1376270loE == null || this.LIZ != c1376270loE.LIZ) {
            return false;
        }
        return true;
    }
}
