package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;

/* renamed from: X.0BLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290930BLs extends RecyclerView.ItemDecoration {
    public final int a = 8;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (view instanceof InterfaceC290920BLr) {
            return;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
        if (layoutParams.getSpanIndex() % 2 == 0) {
            rect.left = UnitUtils.dp2px(this.a);
            rect.right = UnitUtils.dp2px(2.0d);
        } else {
            rect.left = UnitUtils.dp2px(2.0d);
            rect.right = UnitUtils.dp2px(this.a);
        }
        if (layoutParams.getSpanIndex() != 0 && layoutParams.getSpanIndex() != 1) {
            rect.top = 0;
        } else {
            rect.top = 0;
        }
    }
}
