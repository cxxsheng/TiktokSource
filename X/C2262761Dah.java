package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262761Dah {
    public C10UV LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public Integer LJFF;

    public C2262761Dah() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2262761Dah)) {
            return false;
        }
        C2262761Dah c2262761Dah = (C2262761Dah) obj;
        return Intrinsics.areEqual(this.LIZ, c2262761Dah.LIZ) && this.LIZIZ == c2262761Dah.LIZIZ && this.LIZJ == c2262761Dah.LIZJ && this.LIZLLL == c2262761Dah.LIZLLL && this.LJ == c2262761Dah.LJ && Intrinsics.areEqual(this.LJFF, c2262761Dah.LJFF);
    }

    public final int hashCode() {
        C10UV c10uv = this.LIZ;
        int iHashCode = (((((((((c10uv == null ? 0 : c10uv.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Integer num = this.LJFF;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageData(dampScrollableLayout=");
        sb.append(this.LIZ);
        sb.append(", bottomBarHeight=");
        sb.append(this.LIZIZ);
        sb.append(", isCurVisible=");
        sb.append(this.LIZJ);
        sb.append(", isCurRealVisible=");
        sb.append(this.LIZLLL);
        sb.append(", mIsAsProfileSubTab=");
        sb.append(this.LJ);
        sb.append(", activityCode=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2262761Dah(int i) {
        this.LIZ = null;
        this.LIZIZ = 0;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = null;
    }
}
