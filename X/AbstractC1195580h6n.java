package X;

import Y.AObjectS164S0100000_26;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1195580h6n implements InterfaceC1195320h6N {
    public VisualSearchResultViewModel LIZ;
    public Fragment LIZIZ;
    public RecyclerView LIZJ;
    public TextView LIZLLL;
    public boolean LJI;
    public final int LJ = (int) C850710XIs.LIZIZ(8);
    public final String LJFF = "vision_general";
    public final C1195600h6p LJII = new RecyclerView.ItemDecoration() { // from class: X.0h6p
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            if (parent.getChildAdapterPosition(view) != 0) {
                outRect.left = this.a.LIZJ();
            }
        }
    };
    public final AObjectS164S0100000_26 LJIIIIZZ = new AObjectS164S0100000_26(this, 220);
    public final AObjectS164S0100000_26 LJIIIZ = new AObjectS164S0100000_26(this, 219);

    public int LIZLLL() {
        return 1;
    }

    public abstract void LJFF(List<RectF> list);

    public void LJI(int i) {
    }

    public int LIZJ() {
        return this.LJ;
    }

    public String LJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1195320h6N
    public void detach() {
        MutableLiveData mutableLiveDataDl1;
        MutableLiveData<List<C1195150h66>> mutableLiveDataHl1;
        RecyclerView recyclerView = this.LIZJ;
        if (recyclerView != null) {
            recyclerView.removeItemDecoration(this.LJII);
        }
        VisualSearchResultViewModel visualSearchResultViewModel = this.LIZ;
        if (visualSearchResultViewModel != null && (mutableLiveDataHl1 = visualSearchResultViewModel.hl1(LJ())) != null) {
            mutableLiveDataHl1.removeObserver(this.LJIIIIZZ);
        }
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.LIZ;
        if (visualSearchResultViewModel2 != null && (mutableLiveDataDl1 = visualSearchResultViewModel2.dl1(LJ())) != null) {
            mutableLiveDataDl1.removeObserver(this.LJIIIZ);
        }
    }

    public void LIZIZ(Fragment fragment) {
        List<RectF> arrayList;
        RecyclerView.Adapter adapter;
        C1195570h6m c1195570h6m;
        MutableLiveData mutableLiveDataDl1;
        MutableLiveData<List<C1195150h66>> mutableLiveDataHl1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        RecyclerView recyclerView = this.LIZJ;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(this.LJII);
        }
        VisualSearchResultViewModel visualSearchResultViewModel = this.LIZ;
        if (visualSearchResultViewModel != null && (mutableLiveDataHl1 = visualSearchResultViewModel.hl1(LJ())) != null) {
            mutableLiveDataHl1.observe(fragment, this.LJIIIIZZ);
        }
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.LIZ;
        if (visualSearchResultViewModel2 != null && (mutableLiveDataDl1 = visualSearchResultViewModel2.dl1(LJ())) != null) {
            mutableLiveDataDl1.observe(fragment, this.LJIIIZ);
        }
        VisualSearchResultViewModel visualSearchResultViewModel3 = this.LIZ;
        if (visualSearchResultViewModel3 == null || (arrayList = visualSearchResultViewModel3.gl1(LJ())) == null) {
            arrayList = new ArrayList<>();
        }
        RecyclerView recyclerView2 = this.LIZJ;
        if (recyclerView2 != null) {
            adapter = recyclerView2.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C1195570h6m) && (c1195570h6m = (C1195570h6m) adapter) != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new C837910WnC((RectF) it.next(), null, 2));
            }
            c1195570h6m.LLLLJI(new C969920bEp(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2), LIZLLL()));
        }
        LJFF(arrayList);
    }

    @Override // X.InterfaceC1195320h6N
    public final void LIZ(Fragment fragment, RecyclerView recyclerView, TextView textView) {
        FragmentActivity activity;
        List<RectF> arrayList;
        if (recyclerView == null || fragment == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        if (!this.LJI) {
            this.LIZIZ = fragment;
            this.LIZLLL = textView;
            this.LIZ = C837900WnB.LIZ(activity);
            this.LIZJ = recyclerView;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity);
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            RecyclerView recyclerView2 = this.LIZJ;
            if (recyclerView2 != null) {
                VisualSearchResultViewModel visualSearchResultViewModel = this.LIZ;
                if (visualSearchResultViewModel == null || (arrayList = visualSearchResultViewModel.gl1(LJ())) == null) {
                    arrayList = new ArrayList<>();
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C837910WnC((RectF) it.next(), null, 2));
                }
                recyclerView2.setAdapter(new C1195570h6m(new C969920bEp(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2), LIZLLL())));
            }
            LIZIZ(fragment);
            this.LJI = true;
            return;
        }
        LIZIZ(fragment);
    }
}
