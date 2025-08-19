package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041300d5x {
    @JvmStatic
    public static CommentOrientationViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C2396821IlR.LIZIZ.LJIIJJI(activity)) {
            return (CommentOrientationViewModel) ViewModelProviders.of(activity).get("PadSplitCommentOrientationViewModel", C1057600dWF.class);
        }
        return (CommentOrientationViewModel) ViewModelProviders.of(activity).get("CommentOrientationViewModel", CommentOrientationViewModel.class);
    }
}
