package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentFeedbackStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043170d8y extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return 501;
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d04c9, parent, false);
        Fragment fragment = LJFF().getFragment();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1046850dEu(fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        CommentFeedbackStruct commentFeedbackStruct;
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1046850dEu) {
            List<ICommentItem> data = LJFF().getAdapter().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ICommentItem iCommentItem = data.get(i);
            String commentTag = null;
            if (iCommentItem instanceof CommentFeedbackStruct) {
                commentFeedbackStruct = (CommentFeedbackStruct) iCommentItem;
            } else {
                commentFeedbackStruct = null;
            }
            C1046850dEu c1046850dEu = (C1046850dEu) holder;
            CommentRoot<?> commentRootLJIIJJI = LJFF().LJIIJJI();
            if (commentRootLJIIJJI != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
            } else {
                awemeLIZIZ = null;
            }
            VideoCommentPageParam videoCommentPageParamLIZ = LJFF().LIZ();
            if (videoCommentPageParamLIZ != null) {
                commentTag = videoCommentPageParamLIZ.getCommentTag();
            }
            c1046850dEu.e = awemeLIZIZ;
            c1046850dEu.g = commentTag;
            c1046850dEu.h2(commentFeedbackStruct);
            if (commentFeedbackStruct != null) {
                commentFeedbackStruct.setNewAweme(false);
            }
        }
    }
}
