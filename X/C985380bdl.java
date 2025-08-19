package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985380bdl extends RecyclerView.OnScrollListener {
    public final C984690bce a;
    public int b;
    public int c;

    public C985380bdl(C984690bce poiBackTopBtnVM) {
        Intrinsics.checkNotNullParameter(poiBackTopBtnVM, "poiBackTopBtnVM");
        this.a = poiBackTopBtnVM;
        this.b = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i == 1 && this.b == -1) {
                int top = 0;
                this.b = UtilsKt.LIZLLL(recyclerView)[0];
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(this.b)) != null) {
                    top = viewFindViewByPosition.getTop();
                }
                this.c = top;
                return;
            }
            return;
        }
        this.b = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Direction state;
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int top = 0;
        int i3 = UtilsKt.LIZLLL(recyclerView)[0];
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(this.b)) != null) {
            top = viewFindViewByPosition.getTop();
        }
        int i4 = this.b;
        if (i3 > i4 || (i3 == i4 && top <= this.c)) {
            state = Direction.DOWN;
        } else {
            state = Direction.UP;
        }
        C984690bce c984690bce = this.a;
        c984690bce.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        c984690bce.d.setValue(state);
    }
}
