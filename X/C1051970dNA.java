package X;

import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dNA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051970dNA {
    public final FragmentActivity LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final FragmentManager LIZLLL;
    public final Boolean LJ;
    public final ImageView LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1051970dNA)) {
            return false;
        }
        C1051970dNA c1051970dNA = (C1051970dNA) obj;
        return Intrinsics.areEqual(this.LIZ, c1051970dNA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1051970dNA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1051970dNA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1051970dNA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1051970dNA.LJ) && Intrinsics.areEqual(this.LJFF, c1051970dNA.LJFF) && this.LJI == c1051970dNA.LJI && this.LJII == c1051970dNA.LJII;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        FragmentManager fragmentManager = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (fragmentManager == null ? 0 : fragmentManager.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ImageView imageView = this.LJFF;
        return ((((iHashCode5 + (imageView != null ? imageView.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenCommentFeedParams(activity=");
        sb.append(this.LIZ);
        sb.append(", containerId=");
        sb.append(this.LIZIZ);
        sb.append(", toActivity=");
        sb.append(this.LIZJ);
        sb.append(", fragmentManager=");
        sb.append(this.LIZLLL);
        sb.append(", needToBackStack=");
        sb.append(this.LJ);
        sb.append(", imageView=");
        sb.append(this.LJFF);
        sb.append(", activityNormalAnimate=");
        sb.append(this.LJI);
        sb.append(", showInDialog=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1051970dNA(FragmentActivity activity, Integer num, Boolean bool, FragmentManager fragmentManager, Boolean bool2, ImageView imageView, boolean z, int i) {
        boolean z2;
        num = (i & 2) != 0 ? null : num;
        bool = (i & 4) != 0 ? Boolean.FALSE : bool;
        fragmentManager = (i & 8) != 0 ? null : fragmentManager;
        bool2 = (i & 16) != 0 ? Boolean.FALSE : bool2;
        imageView = (i & 32) != 0 ? null : imageView;
        if ((i & 64) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i & 128) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = num;
        this.LIZJ = bool;
        this.LIZLLL = fragmentManager;
        this.LJ = bool2;
        this.LJFF = imageView;
        this.LJI = z2;
        this.LJII = z;
    }
}
