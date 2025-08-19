package X;

import android.view.ViewGroup;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem;
import com.ss.android.ugc.aweme.comment.model.ToolTipInfoStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044260dAj extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return 508;
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final C1044270dAk c1044270dAk = new C1044270dAk(parent, new C1044280dAl(LJFF().LJFF(), LJFF().getFragment(), LJFF().LIZ()));
        C1059710dZe.LIZ(LJFF().getAdapter(), AbstractC1042870d8U.class, new Consumer() { // from class: X.0dAn
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                c1044270dAk.getClass();
            }
        });
        return c1044270dAk;
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        CommentPublishTipsItem commentPublishTipsItem;
        String strLIZIZ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1044270dAk) {
            ICommentItem iCommentItem = LJFF().getAdapter().getData().get(i);
            String enterFrom = null;
            if ((iCommentItem instanceof CommentPublishTipsItem) && (commentPublishTipsItem = (CommentPublishTipsItem) iCommentItem) != null) {
                C1044270dAk c1044270dAk = (C1044270dAk) holder;
                c1044270dAk.b = commentPublishTipsItem;
                DuxTextView duxTextView = c1044270dAk.e;
                if (duxTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tipsText");
                    duxTextView = null;
                }
                ToolTipInfoStruct toolTipInfoStructLJFF = commentPublishTipsItem.LJFF();
                String str = "";
                if (toolTipInfoStructLJFF == null || (strLIZIZ = toolTipInfoStructLJFF.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                duxTextView.setText(strLIZIZ);
                DuxTextView duxTextView2 = c1044270dAk.f;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkDetail");
                    duxTextView2 = null;
                }
                ToolTipInfoStruct toolTipInfoStructLJFF2 = commentPublishTipsItem.LJFF();
                if (toolTipInfoStructLJFF2 != null && (strLIZ = toolTipInfoStructLJFF2.LIZ()) != null) {
                    str = strLIZ;
                }
                duxTextView2.setText(str);
                VideoCommentPageParam videoCommentPageParam = c1044270dAk.d.LIZJ;
                CommentRoot<?> commentRootLIZIZ = commentPublishTipsItem.LIZIZ();
                Comment commentLIZ = commentPublishTipsItem.LIZ();
                Integer numLJ = commentPublishTipsItem.LJ();
                Integer numLIZJ = commentPublishTipsItem.LIZJ();
                if (videoCommentPageParam != null) {
                    enterFrom = videoCommentPageParam.getEnterFrom();
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_health_toast_appear", C1032360crX.LIZ(enterFrom, commentRootLIZIZ, commentLIZ, numLJ, numLIZJ).builder(), "com.ss.android.ugc.aweme.comment.util.CommentPublishTipsMober", "com.ss.android.ugc.aweme.comment.util.CommentPublishTipsMober", "mobTipsShow", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/Integer;Ljava/lang/Integer;)V", "0");
            }
        }
    }
}
