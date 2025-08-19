package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import kotlin.jvm.internal.ALambdaS926S0100000_42;

/* renamed from: X.15PW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PW extends BaseCommentLogic<C15PU> {
    @Override // X.C15PP
    public final void LIZ() {
        Fragment fragment;
        CommentViewModelV2 commentViewModelV2LJI;
        MutableLiveData adapterData;
        C15PQ c15pq = this.LIZJ;
        if (c15pq != null && (fragment = c15pq.LIZIZ) != null && (commentViewModelV2LJI = LJI()) != null && (adapterData = commentViewModelV2LJI.getAdapterData()) != null) {
            adapterData.observe(fragment, new C03KU(new ALambdaS926S0100000_42(this, 23)));
        }
    }
}
