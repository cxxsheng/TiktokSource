package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19C0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19C0 extends C19C4 {
    public int LIZ;
    public int LIZIZ;
    public final List<AdFeedbackTag> LIZJ;
    public final Function1<AdFeedbackTag, Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function1<List<? extends AdFeedbackTag>, Unit> LJFF;
    public final FragmentActivity LJI;
    public final int LJII;

    public C19C0() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19C0)) {
            return false;
        }
        C19C0 c19c0 = (C19C0) obj;
        return this.LIZ == c19c0.LIZ && this.LIZIZ == c19c0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19c0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19c0.LIZLLL) && Intrinsics.areEqual(this.LJ, c19c0.LJ) && Intrinsics.areEqual(this.LJFF, c19c0.LJFF) && Intrinsics.areEqual(this.LJI, c19c0.LJI) && this.LJII == c19c0.LJII;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        FragmentActivity fragmentActivity = this.LJI;
        return ((iHashCode + (fragmentActivity == null ? 0 : fragmentActivity.hashCode())) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Show(reasonHeight=");
        sb.append(this.LIZ);
        sb.append(", reasonTopMargin=");
        sb.append(this.LIZIZ);
        sb.append(", tags=");
        sb.append(this.LIZJ);
        sb.append(", onItemSelected=");
        sb.append(this.LIZLLL);
        sb.append(", hideAction=");
        sb.append(this.LJ);
        sb.append(", commitAction=");
        sb.append(this.LJFF);
        sb.append(", activity=");
        sb.append(this.LJI);
        sb.append(", isOddNumber=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19C0(List tags, Function1 onItemSelected, Function0 hideAction, Function1 commitAction, FragmentActivity fragmentActivity, int i, int i2) {
        fragmentActivity = (i2 & 64) != 0 ? null : fragmentActivity;
        i = (i2 & 128) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
        Intrinsics.checkNotNullParameter(hideAction, "hideAction");
        Intrinsics.checkNotNullParameter(commitAction, "commitAction");
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = tags;
        this.LIZLLL = onItemSelected;
        this.LJ = hideAction;
        this.LJFF = commitAction;
        this.LJI = fragmentActivity;
        this.LJII = i;
    }
}
