package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dVO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057070dVO extends C1057090dVQ {
    public final ImmerseFullWrapper LJFF;
    public CommentOrientationViewModel LJI;

    public final boolean LIZ() {
        CommentOrientationViewModel commentOrientationViewModel = this.LJI;
        if (commentOrientationViewModel == null || !commentOrientationViewModel.dl1()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1057070dVO(CommentRoot<?> commentRoot, VideoCommentPageParam pageParam, ImmerseFullWrapper immerseFullWrapper, FragmentActivity fragmentActivity, C1058840dYF fragment, boolean z) {
        super(commentRoot, pageParam, fragmentActivity, fragment, z);
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        Intrinsics.checkNotNullParameter(immerseFullWrapper, "immerseFullWrapper");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LJFF = immerseFullWrapper;
    }
}
