package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1035220cw9 implements InterfaceC1035130cw0 {
    @Override // X.InterfaceC1035130cw0
    public boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1035130cw0
    public void LIZJ(FragmentActivity activity, C1058840dYF containerFragment) {
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.InterfaceC1035130cw0
    public boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
        String str;
        if (videoCommentPageParam == null || !videoCommentPageParam.getUseSingleTab()) {
            if (commentRoot != null) {
                str = commentRoot.LIZIZ;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "8478")) {
                return C1052020dNF.LJIILL(commentRoot);
            }
        }
        return false;
    }
}
