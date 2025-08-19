package X;

import android.content.Context;
import androidx.core.util.Consumer;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041820d6n extends C1038850d20 {
    public final InterfaceC1041790d6k g;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void Yk1() {
        C1059710dZe.LIZ(this.g.getAdapter(), C1041750d6g.class, new Consumer() { // from class: X.0d6m
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                ICommentItem iCommentItemLIZ;
                FragmentActivity fragmentActivity;
                RecyclerView.ViewHolder viewHolder = ((C1041750d6g) obj).LIZIZ;
                if (viewHolder != null && (iCommentItemLIZ = C1041680d6Z.LIZ(viewHolder)) != null && (iCommentItemLIZ instanceof InterfaceC1040120d43)) {
                    Context context = this.LIZ.g.getContext();
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                        CommentService.LIZ.getClass();
                        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                        AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, ((InterfaceC1040120d43) iCommentItemLIZ).getComment(), null);
                        audioCommentPlayStateModel.LJIIIZ("detach_from_screen");
                        commentServiceLLLL.LLJJIJIL(fragmentActivity, audioCommentPlayStateModel);
                    }
                }
            }
        });
    }

    public C1041820d6n(InterfaceC1041790d6k adapterContext) {
        Intrinsics.checkNotNullParameter(adapterContext, "adapterContext");
        this.g = adapterContext;
    }
}
