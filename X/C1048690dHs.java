package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048690dHs {
    public static CommentNestedLayout LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        InterfaceC1049030dIQ interfaceC1049030dIQ = (InterfaceC1049030dIQ) C1056400dUJ.LIZ(InterfaceC1049030dIQ.class, fragmentActivity.getSupportFragmentManager().findFragmentByTag("comment_page"));
        if (interfaceC1049030dIQ != null) {
            return interfaceC1049030dIQ.gh0();
        }
        return null;
    }

    public static CommentListFragment LIZIZ(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("id", videoCommentPageParam);
        bundle.putBoolean("key_show_title", z);
        CommentListFragment commentListFragment = new CommentListFragment();
        commentListFragment.setArguments(bundle);
        commentListFragment.f = commentRoot;
        commentListFragment.A1(commentRoot);
        return commentListFragment;
    }
}
