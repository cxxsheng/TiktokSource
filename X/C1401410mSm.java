package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mSm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401410mSm {
    public final View LIZ;
    public final int LIZIZ;
    public final C1402430mUQ LIZJ;
    public final FragmentActivity LIZLLL;
    public final Function2<User, Integer, Unit> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1401410mSm)) {
            return false;
        }
        C1401410mSm c1401410mSm = (C1401410mSm) obj;
        return Intrinsics.areEqual(this.LIZ, c1401410mSm.LIZ) && this.LIZIZ == c1401410mSm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1401410mSm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1401410mSm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1401410mSm.LJ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (((view == null ? 0 : view.hashCode()) * 31) + this.LIZIZ) * 31;
        C1402430mUQ c1402430mUQ = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1402430mUQ == null ? 0 : c1402430mUQ.hashCode())) * 31;
        FragmentActivity fragmentActivity = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (fragmentActivity == null ? 0 : fragmentActivity.hashCode())) * 31;
        Function2<User, Integer, Unit> function2 = this.LJ;
        return iHashCode3 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GaussianBlurIgnoreParams(view=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", momentModel=");
        sb.append(this.LIZJ);
        sb.append(", activity=");
        sb.append(this.LIZLLL);
        sb.append(", onSuccess=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1401410mSm(View view, int i, C1402430mUQ c1402430mUQ, FragmentActivity fragmentActivity, Function2<? super User, ? super Integer, Unit> function2) {
        this.LIZ = view;
        this.LIZIZ = i;
        this.LIZJ = c1402430mUQ;
        this.LIZLLL = fragmentActivity;
        this.LJ = function2;
    }
}
