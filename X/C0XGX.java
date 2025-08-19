package X;

import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XGX, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XGX<Key, Value> extends ViewPager2.OnPageChangeCallback {
    public final EzListViewModel<Key, Value> a;
    public final int b;
    public final int c;
    public ViewPager2 d;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        LIZIZ(i);
    }

    public final void LIZIZ(int i) {
        if (!this.a.isLoading() && !this.a.isError() && this.a.hasNext() && (this.a.getData().size() - i) - 1 <= this.b) {
            this.a.loadMore(true, this.c);
        }
    }

    public C0XGX(EzListViewModel<Key, Value> viewModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = i;
        this.c = i2;
    }
}
