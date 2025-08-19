package X;

import X.C03B7;
import X.C1060860dbV;
import X.C1060870dbW;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054540dRJ {
    public static final /* synthetic */ int LIZ = 0;

    public static CommentInputManager LIZ(Activity activity, Fragment fragment, final AbstractC1055390dSg service, final CommentPublishScene publishScene, VideoCommentPageParam videoCommentPageParam) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(publishScene, "publishScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("comment input manager refactor ");
        sb.append(publishScene);
        sb.append(' ');
        sb.append(service.LJ());
        CrashlyticsWrapper.log("commentlog", StringBuilderCache.release(sb));
        InterfaceC1051350dMA commentTrackNode = null;
        if (activity == null) {
            if (fragment != null && fragment.getHost() != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
        }
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        Intrinsics.checkNotNull(fragmentActivity);
        CommentInputParam commentInputParam = new CommentInputParam(fragmentActivity, fragment, service, publishScene);
        C1054510dRG c1054510dRG = commentInputParam.LJFF;
        if (videoCommentPageParam != null) {
            commentTrackNode = videoCommentPageParam.getCommentTrackNode();
        }
        c1054510dRG.LIZ(commentTrackNode);
        commentInputParam.LJFF.LIZ(new AbstractC1054570dRM() { // from class: com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerProxyFactory$getCommentInputManagerProxy$1
            @Override // X.InterfaceC1051350dMA
            public final void nh(C03B7 params, String eventName) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS298S0300000_24(params, service, publishScene, 8));
                c1060860dbVLIZ.LIZIZ = "post_comment";
                c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.POST_COMMENT);
            }
        });
        if (videoCommentPageParam != null && videoCommentPageParam.getShowInDialog()) {
            commentInputParam.setCustomKeyBoardTag("Comment_List_Dialog");
        }
        return new CommentInputManager(commentInputParam);
    }
}
