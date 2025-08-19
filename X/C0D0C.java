package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0C, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0C {
    public final FragmentActivity LIZ;
    public final FragmentManager LIZIZ;
    public final View LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D0C)) {
            return false;
        }
        C0D0C c0d0c = (C0D0C) obj;
        return Intrinsics.areEqual(this.LIZ, c0d0c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d0c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d0c.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d0c.LIZLLL) && this.LJ == c0d0c.LJ && this.LJFF == c0d0c.LJFF && this.LJI == c0d0c.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        View view = this.LIZJ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        String str = this.LIZLLL;
        return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyNativeParam(activity=");
        sb.append(this.LIZ);
        sb.append(", fragmentManager=");
        sb.append(this.LIZIZ);
        sb.append(", btmView=");
        sb.append(this.LIZJ);
        sb.append(", promotionLogId=");
        sb.append(this.LIZLLL);
        sb.append(", isFromFeedProductGuessULike=");
        sb.append(this.LJ);
        sb.append(", isGroupBuying=");
        sb.append(this.LJFF);
        sb.append(", isCustomBuying=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0D0C(FragmentActivity activity, FragmentManager fragmentManager, C325330CiO c325330CiO, String str, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.LIZ = activity;
        this.LIZIZ = fragmentManager;
        this.LIZJ = c325330CiO;
        this.LIZLLL = str;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
    }
}
