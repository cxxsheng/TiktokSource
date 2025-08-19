package X;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i4W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1232610i4W extends C21538219Ar {
    public final FragmentActivity LIZIZ;
    public final C1232510i4M LIZJ;

    @Override // X.C21538219Ar
    public final boolean LIZJ(int i) {
        if (!this.LIZJ.LIZJ(i)) {
            return false;
        }
        if (i == -1) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity fragmentActivity = this.LIZIZ;
            c565630M0g.getClass();
            return C565630M0g.LIZ(fragmentActivity).isCurrentPager("page_discover");
        }
        return true;
    }

    public C1232610i4W(FragmentActivity activity, C1232510i4M scrollBasicChecker) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scrollBasicChecker, "scrollBasicChecker");
        this.LIZIZ = activity;
        this.LIZJ = scrollBasicChecker;
    }
}
