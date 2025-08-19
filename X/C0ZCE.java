package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.ScrollPosition;
import com.ss.android.ugc.aweme.discover.model.SearchScrollerViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCE, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZCE extends RecyclerView.OnScrollListener {
    public int a;
    public int b;
    public final /* synthetic */ C0ZCD c;

    public C0ZCE(C0ZCD c0zcd) {
        this.c = c0zcd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        FragmentActivity fragmentActivity;
        NextLiveData<ScrollPosition> nextLiveDataYk1;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a += i;
        this.b += i2;
        C0ZHL c0zhlB0 = this.c.B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            SearchScrollerViewModel.Companion.getClass();
            SearchScrollerViewModel searchScrollerViewModel = (SearchScrollerViewModel) ViewModelProviders.of(fragmentActivity).get(SearchScrollerViewModel.class);
            if (searchScrollerViewModel != null && (nextLiveDataYk1 = searchScrollerViewModel.Yk1()) != null) {
                nextLiveDataYk1.setValue(new ScrollPosition(this.a, this.b));
            }
        }
    }
}
