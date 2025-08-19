package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageDialogFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038740d1p {
    public static C644350P9a LIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Fragment fragmentLIZIZ = LIZIZ(context, z);
        if (fragmentLIZIZ != null) {
            return C1037980d0b.LIZ(fragmentLIZIZ).H;
        }
        return null;
    }

    public static Fragment LIZIZ(Context context, boolean z) {
        CommentListPageFragment commentListPageFragmentLIZIZ;
        Fragment commentListFragment;
        Fragment fragmentFindFragmentByTag;
        CommentListPageDialogFragment commentListPageDialogFragment;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            FragmentActivity fragmentActivityLIZLLL = CommentListPageRouter.LIZLLL(context);
            if (fragmentActivityLIZLLL != null && (supportFragmentManager = fragmentActivityLIZLLL.getSupportFragmentManager()) != null) {
                fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("comment_page_dialog");
            } else {
                fragmentFindFragmentByTag = null;
            }
            if ((fragmentFindFragmentByTag instanceof CommentListPageDialogFragment) && (commentListPageDialogFragment = (CommentListPageDialogFragment) fragmentFindFragmentByTag) != null) {
                commentListPageFragmentLIZIZ = commentListPageDialogFragment.getPageFragment();
            } else {
                commentListPageFragmentLIZIZ = null;
            }
        } else {
            commentListPageFragmentLIZIZ = CommentListPageRouter.LIZIZ(context);
        }
        InterfaceC1048380dHN interfaceC1048380dHN = (InterfaceC1048380dHN) C1056400dUJ.LIZ(InterfaceC1048380dHN.class, commentListPageFragmentLIZIZ);
        if (interfaceC1048380dHN == null || (commentListFragment = interfaceC1048380dHN.getCommentListFragment()) == null) {
            InterfaceC1048380dHN interfaceC1048380dHN2 = (InterfaceC1048380dHN) C1056400dUJ.LIZ(InterfaceC1048380dHN.class, commentListPageFragmentLIZIZ);
            if (interfaceC1048380dHN2 == null) {
                return null;
            }
            return interfaceC1048380dHN2.Cd(111);
        }
        return commentListFragment;
    }
}
