package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.comment.view.CommentFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15PX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PX {
    public final /* synthetic */ CommentFragment LIZ;

    public C15PX(CommentFragment commentFragment) {
        this.LIZ = commentFragment;
    }

    public final void LIZ(StatTagItem tagItem) {
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        C15Q7 value = this.LIZ.u.g.getValue();
        if (value != null) {
            CommentFragment commentFragment = this.LIZ;
            if (value.LIZIZ.getId() == tagItem.getId() && Intrinsics.areEqual(value.LIZIZ.getName(), tagItem.getName())) {
                return;
            }
            value.LIZIZ = tagItem;
            commentFragment.u.g.postValue(value);
        }
        RecyclerView recyclerView = this.LIZ.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
        CommentViewModel.LJJJJJ(this.LIZ.u, tagItem);
        this.LIZ.vV();
    }
}
