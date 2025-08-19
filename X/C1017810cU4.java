package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017810cU4 extends GridSpacingItemDecoration {
    public final int d;

    public C1017810cU4(int i) {
        super(2, i, false);
        this.d = i;
    }

    @Override // com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        parent.getChildAdapterPosition(view);
        parent.getAdapter();
        if (view instanceof InterfaceC290920BLr) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
        if (((GridLayoutManager.LayoutParams) layoutParams).getSpanIndex() % 2 == 0) {
            outRect.left = UnitUtils.dp2px(this.d);
            outRect.right = UnitUtils.dp2px(this.d / 2);
        } else {
            outRect.left = UnitUtils.dp2px(this.d / 2);
            outRect.right = UnitUtils.dp2px(this.d);
        }
        outRect.bottom = UnitUtils.dp2px(this.d);
    }
}
