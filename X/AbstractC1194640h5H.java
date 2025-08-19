package X;

import Y.ACListenerS63S0100000_26;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.visualsearch.SearchButtonStyle;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h5H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1194640h5H implements InterfaceC1190330gyK {
    public final String LIZ;
    public boolean LIZIZ;
    public View LIZJ;
    public RecyclerView LIZLLL;
    public VisualSearchBehavior<?> LJ;
    public VisualSearchResultViewModel LJFF;
    public Fragment LJI;

    public abstract void LIZJ(VisualSearchResultMainFragment visualSearchResultMainFragment);

    @Override // X.InterfaceC1190330gyK
    public SearchButtonStyle LIZIZ() {
        return SearchButtonStyle.ICON;
    }

    public AbstractC1194640h5H(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = tabType;
    }

    @Override // X.InterfaceC1190330gyK
    public final void LIZ(VisualSearchResultMainFragment fragment, View view, RecyclerView recyclerView, VisualSearchBehavior visualSearchBehavior, ACListenerS63S0100000_26 searchBtnClickListener, ACListenerS63S0100000_26 searchTextBtnClickListener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(searchBtnClickListener, "searchBtnClickListener");
        Intrinsics.checkNotNullParameter(searchTextBtnClickListener, "searchTextBtnClickListener");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        if (!this.LIZIZ) {
            LIZLLL(fragment, view, recyclerView, visualSearchBehavior, activity, searchBtnClickListener, searchTextBtnClickListener);
            this.LIZIZ = true;
        }
        LIZJ(fragment);
    }

    public void LIZLLL(VisualSearchResultMainFragment fragment, View view, RecyclerView recyclerView, VisualSearchBehavior visualSearchBehavior, FragmentActivity activity, ACListenerS63S0100000_26 searchBtnClickListener, ACListenerS63S0100000_26 searchTextBtnClickListener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchBtnClickListener, "searchBtnClickListener");
        Intrinsics.checkNotNullParameter(searchTextBtnClickListener, "searchTextBtnClickListener");
        this.LIZJ = view;
        this.LIZLLL = recyclerView;
        this.LJ = visualSearchBehavior;
        this.LJI = fragment;
        this.LJFF = C837900WnB.LIZ(activity);
    }
}
