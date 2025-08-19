package X;

import Y.AObjectS179S0100000_42;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.15Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20557715Po extends BaseCommentLogic<C20557915Pq> {
    public final Set<String> LJFF = new LinkedHashSet();

    @Override // X.C15PP
    public final void LIZ() {
        Fragment fragment;
        CommentViewModelV2 commentViewModelV2LJI;
        C15PQ c15pq = this.LIZJ;
        if (c15pq != null && (fragment = c15pq.LIZIZ) != null && (commentViewModelV2LJI = LJI()) != null) {
            commentViewModelV2LJI.LJJJJJ(fragment, new AObjectS179S0100000_42(this, 34));
        }
    }
}
