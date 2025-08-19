package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateView;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164480gId {
    public final int LIZ;
    public final WeakReference<FragmentActivity> LIZIZ;
    public final WeakReference<SearchResultFragment> LIZJ;
    public final WeakReference<C1175810gau> LIZLLL;
    public final WeakReference<C1165660gKX> LJ;
    public final WeakReference<ContainerIntermediateFragment> LJFF;
    public final WeakReference<SearchIntermediateView> LJI;

    public final boolean LIZ() {
        FrameLayout frameLayout;
        View view;
        SearchResultFragment searchResultFragment = this.LIZJ.get();
        if (searchResultFragment != null && (view = (View) searchResultFragment.b1.getValue()) != null && view.getVisibility() == 0) {
            return true;
        }
        SearchResultFragment searchResultFragment2 = this.LIZJ.get();
        if (searchResultFragment2 != null && (frameLayout = searchResultFragment2.V0) != null && frameLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public C1164480gId(int i, WeakReference<FragmentActivity> activityRef, WeakReference<SearchResultFragment> resultFragment, WeakReference<C1175810gau> containerFragment, WeakReference<C1165660gKX> intermediateFragment, WeakReference<ContainerIntermediateFragment> rnFragment, WeakReference<SearchIntermediateView> intermediateView) {
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        Intrinsics.checkNotNullParameter(resultFragment, "resultFragment");
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        Intrinsics.checkNotNullParameter(intermediateFragment, "intermediateFragment");
        Intrinsics.checkNotNullParameter(rnFragment, "rnFragment");
        Intrinsics.checkNotNullParameter(intermediateView, "intermediateView");
        this.LIZ = i;
        this.LIZIZ = activityRef;
        this.LIZJ = resultFragment;
        this.LIZLLL = containerFragment;
        this.LJ = intermediateFragment;
        this.LJFF = rnFragment;
        this.LJI = intermediateView;
    }
}
