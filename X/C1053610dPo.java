package X;

import androidx.core.util.Consumer;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053610dPo {
    public final CommentListFragment LIZ;

    public C1053610dPo(CommentListFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    public final void LIZ(C1038950d2A c1038950d2A) {
        if (c1038950d2A == null) {
            return;
        }
        Lifecycle lifecycle = this.LIZ.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C1058670dXy.LIZ(lifecycle, c1038950d2A);
        C1059960da3.LIZLLL(this.LIZ, C1057280dVj.class, new ALambdaS908S0100000_24(c1038950d2A, (AbstractC1038750d1q<?, ?>) 262));
        InterfaceC1043530d9Y interfaceC1043530d9YZV = this.LIZ.zV();
        if (interfaceC1043530d9YZV != null) {
            CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV, C1053940dQL.class, this.LIZ, new Consumer() { // from class: X.0dPp
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    CommentListFragment commentListFragment = this.LIZ.LIZ;
                    VideoCommentPageParam videoCommentPageParam = commentListFragment.j;
                    C1047950dGg c1047950dGg = new C1047950dGg(((C1053940dQL) obj).LIZ, !Intrinsics.areEqual(r2.getGroupId(), videoCommentPageParam.getGroupId()));
                    C1038950d2A c1038950d2A2 = commentListFragment.h;
                    if (c1038950d2A2 != null) {
                        c1038950d2A2.LJFF(c1047950dGg);
                    }
                }
            });
        }
        InterfaceC1043530d9Y interfaceC1043530d9YZV2 = this.LIZ.zV();
        if (interfaceC1043530d9YZV2 != null) {
            CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV2, C1054050dQW.class, this.LIZ, new Consumer() { // from class: X.0dPz
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    CommentListFragment commentListFragment = this.LIZ.LIZ;
                    C1047940dGf c1047940dGf = new C1047940dGf(commentListFragment.k);
                    C1038950d2A c1038950d2A2 = commentListFragment.h;
                    if (c1038950d2A2 != null) {
                        c1038950d2A2.LJFF(c1047940dGf);
                    }
                }
            });
        }
    }
}
