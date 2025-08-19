package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991020bmr {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final List<Float> LJ;
    public final boolean LJFF;
    public final int LJI;
    public final boolean LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    public C991020bmr() {
        boolean z = false;
        this(z, z, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C991020bmr)) {
            return false;
        }
        C991020bmr c991020bmr = (C991020bmr) obj;
        return this.LIZ == c991020bmr.LIZ && this.LIZIZ == c991020bmr.LIZIZ && this.LIZJ == c991020bmr.LIZJ && this.LIZLLL == c991020bmr.LIZLLL && Intrinsics.areEqual(this.LJ, c991020bmr.LJ) && this.LJFF == c991020bmr.LJFF && this.LJI == c991020bmr.LJI && this.LJII == c991020bmr.LJII;
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<Float> list = this.LJ;
        return ((((((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessLikeContainerStrategy(isUsingSmartLayout=");
        sb.append(this.LIZ);
        sb.append(", isUpdateNeedErrorView=");
        sb.append(this.LIZIZ);
        sb.append(", needSkeleton=");
        sb.append(this.LIZJ);
        sb.append(", usingSelfReq=");
        sb.append(this.LIZLLL);
        sb.append(", initBodyMargin=");
        sb.append(this.LJ);
        sb.append(", isMultiTab=");
        sb.append(this.LJFF);
        sb.append(", tabId=");
        sb.append(this.LJI);
        sb.append(", isSupportForBigWidth=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C991020bmr(boolean z, boolean z2, int i) {
        boolean z3;
        boolean z4;
        boolean z5 = z2;
        boolean z6 = z;
        if ((i & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z6 = (i & 2) != 0 ? false : z6;
        z5 = (i & 4) != 0 ? false : z5;
        if ((i & 8) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this(z3, z6, z5, z4, null, false, 0, false);
    }

    public C991020bmr(boolean z, boolean z2, boolean z3, boolean z4, List<Float> list, boolean z5, int i, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = list;
        this.LJFF = z5;
        this.LJI = i;
        this.LJII = z6;
    }
}
