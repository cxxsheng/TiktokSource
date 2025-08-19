package X;

import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;

/* renamed from: X.0gZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final /* synthetic */ class RunnableC1175090gZk implements Runnable {
    public final /* synthetic */ C1175010gZc a;
    public final /* synthetic */ Fragment b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Fragment d;

    public /* synthetic */ RunnableC1175090gZk(C1175010gZc c1175010gZc, Fragment fragment, int i, Fragment fragment2) {
        this.a = c1175010gZc;
        this.b = fragment;
        this.c = i;
        this.d = fragment2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DmtTextLoadingLayout dmtTextLoadingLayout;
        C1175010gZc c1175010gZc = this.a;
        Fragment fragment = this.b;
        int i = this.c;
        Fragment fragment2 = this.d;
        c1175010gZc.getClass();
        if (fragment.isAdded()) {
            c1175010gZc.d.LJJ(fragment);
            c1175010gZc.g.setCurrentItem(i, false);
            if (fragment2 instanceof ECSearchResultFragment) {
                ECSearchResultListPresenter eCSearchResultListPresenter = ((ECSearchResultFragment) fragment2).z;
                if (eCSearchResultListPresenter != null && (dmtTextLoadingLayout = eCSearchResultListPresenter.f) != null) {
                    dmtTextLoadingLayout.setVisibility(8);
                }
                ((ECSearchResultFragment) fragment).I.removeObserver(c1175010gZc.o);
            }
        }
    }
}
