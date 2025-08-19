package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591550N1y {
    public final String LIZ;
    public final C0N20 LIZIZ;
    public final View LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C591550N1y)) {
            return false;
        }
        C591550N1y c591550N1y = (C591550N1y) obj;
        return Intrinsics.areEqual(this.LIZ, c591550N1y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c591550N1y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c591550N1y.LIZJ) && this.LIZLLL == c591550N1y.LIZLLL && this.LJ == c591550N1y.LJ && this.LJFF == c591550N1y.LJFF && Intrinsics.areEqual(this.LJI, c591550N1y.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        View view = this.LIZJ;
        int iHashCode2 = (((((((iHashCode + (view == null ? 0 : view.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Integer num = this.LJI;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorPendantExtra(schema=");
        sb.append(this.LIZ);
        sb.append(", lynxPendant=");
        sb.append(this.LIZIZ);
        sb.append(", lynxView=");
        sb.append(this.LIZJ);
        sb.append(", fixedLocation=");
        sb.append(this.LIZLLL);
        sb.append(", isSticky=");
        sb.append(this.LJ);
        sb.append(", recycleAfterDismiss=");
        sb.append(this.LJFF);
        sb.append(", sceneType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C591550N1y(String schema, C0N20 lynxPendant, View view, boolean z, boolean z2, boolean z3, Integer num) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(lynxPendant, "lynxPendant");
        this.LIZ = schema;
        this.LIZIZ = lynxPendant;
        this.LIZJ = view;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = num;
    }
}
