package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780220UcL {
    public final int LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final Aweme LIZLLL;
    public final Aweme LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780220UcL)) {
            return false;
        }
        C780220UcL c780220UcL = (C780220UcL) obj;
        return this.LIZ == c780220UcL.LIZ && Float.compare(this.LIZIZ, c780220UcL.LIZIZ) == 0 && this.LIZJ == c780220UcL.LIZJ && Intrinsics.areEqual(this.LIZLLL, c780220UcL.LIZLLL) && Intrinsics.areEqual(this.LJ, c780220UcL.LJ) && this.LJFF == c780220UcL.LJFF && this.LJI == c780220UcL.LJI;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((this.LIZ * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31;
        Aweme aweme = this.LIZLLL;
        int iHashCode = (iFloatToIntBits + (aweme == null ? 0 : aweme.hashCode())) * 31;
        Aweme aweme2 = this.LJ;
        return ((((iHashCode + (aweme2 != null ? aweme2.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageScrolledData(position=");
        sb.append(this.LIZ);
        sb.append(", positionOffset=");
        sb.append(this.LIZIZ);
        sb.append(", positionOffsetPixels=");
        sb.append(this.LIZJ);
        sb.append(", curAweme=");
        sb.append(this.LIZLLL);
        sb.append(", nextAweme=");
        sb.append(this.LJ);
        sb.append(", scrollToNext=");
        sb.append(this.LJFF);
        sb.append(", spotChange=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780220UcL(int i, float f, int i2, Aweme aweme, Aweme aweme2, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = i2;
        this.LIZLLL = aweme;
        this.LJ = aweme2;
        this.LJFF = z;
        this.LJI = z2;
    }
}
