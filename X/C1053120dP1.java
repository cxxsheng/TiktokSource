package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dP1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053120dP1 extends CommentListPageFragment {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f2860t = 0;
    public final boolean s = true;

    @Override // com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment, X.C1058840dYF, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/ui/PadSplitCommentListPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment, X.C1058840dYF, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadSplitCommentListPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment
    public final boolean BV() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment
    public final void show() {
        this.f.setInSplitContainer(this.s);
        super.show();
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment, X.C1058840dYF, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f.setInSplitContainer(this.s);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment
    public final CommentOrientationViewModel zV(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (CommentOrientationViewModel) ViewModelProviders.of(activity).get("PadSplitCommentListPageFragment", C1057600dWF.class);
    }
}
