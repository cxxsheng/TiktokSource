package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatContentListFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563850LxE extends RecyclerView.ItemDecoration {
    public static final int a = UnitUtils.dp2px(1.5d);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition < 0) {
            return;
        }
        List<Integer> list = ChatContentListFragment.l;
        if (childAdapterPosition < 3) {
            outRect.top = UExKt.LIZIZ(1);
        }
        if ((childAdapterPosition + 1) % 3 != 0) {
            outRect.right = a;
        }
        outRect.bottom = a;
    }
}
