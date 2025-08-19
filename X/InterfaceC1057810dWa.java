package X;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;

/* renamed from: X.0dWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1057810dWa {
    String getTabDisplayTitle();

    void onCommentPageDismiss(Activity activity, String str);

    void onCommentPageScreenStateChange(boolean z);

    void onCommentPageShow(Activity activity, Integer num);

    void onCommentRootChange(CommentRoot<?> commentRoot);

    void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z);

    void onTabSelected(String str);

    RecyclerView provideScrollView();

    void setCommentListPageContainer(ICommentListPageContainer iCommentListPageContainer);
}
