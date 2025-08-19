package X;

import Y.AObjectS179S0100000_42;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;

/* renamed from: X.15PN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PN extends BaseCommentLogic<C15PB> {
    @Override // X.C15PP
    public final void LIZ() {
        Fragment fragment;
        CommentViewModelV2 commentViewModelV2LJI;
        C15PQ c15pq = this.LIZJ;
        if (c15pq != null && (fragment = c15pq.LIZIZ) != null && (commentViewModelV2LJI = LJI()) != null) {
            commentViewModelV2LJI.w.observe(fragment, new AObjectS179S0100000_42(this, 31));
        }
    }
}
