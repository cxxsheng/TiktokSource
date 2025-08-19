package X;

import Y.AObjectS162S0100000_24;
import Y.AObjectS66S0200000_4;
import android.app.Activity;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059430dZC implements InterfaceC1060330dae {
    public final Activity LIZ;
    public final Aweme LIZIZ;
    public final View LIZJ;
    public final VideoCommentPageParam LIZLLL;
    public final CommentService LJ;

    @Override // X.InterfaceC1060330dae
    public final void LIZJ() {
        this.LJ.LJJJJ(this.LIZ, this.LIZIZ, this.LIZLLL);
    }

    public final void LIZLLL(InterfaceC1059440dZD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.LIZ(this.LIZLLL);
    }

    @Override // X.InterfaceC1060330dae
    public final void LIZ(LifecycleOwner lifecycleOwner, AObjectS66S0200000_4 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1048150dH0.LIZ.LIZJ(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC1060330dae
    public final void LIZIZ(LifecycleOwner lifecycleOwner, AObjectS162S0100000_24 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner != null) {
            C1057130dVU.LIZ.observe(lifecycleOwner, observer);
        }
    }

    public C1059430dZC(Activity activity, Aweme aweme, String str, CommentListScene commentListScene) {
        String aid;
        Intrinsics.checkNotNullParameter(commentListScene, "commentListScene");
        this.LIZ = activity;
        this.LIZIZ = aweme;
        this.LIZJ = null;
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam((aweme == null || (aid = aweme.getAid()) == null) ? "" : aid, str, 0, commentListScene);
        this.LIZLLL = videoCommentPageParam;
        CommentService.LIZ.getClass();
        this.LJ = CommentServiceImpl.LLLL();
        if (aweme != null) {
            CommentListPanelConfig.Companion.getClass();
            videoCommentPageParam.setCommentListPanelConfig(new C1052170dNU().LIZ());
            FeedCommentDialogParam.LJI(aweme, videoCommentPageParam);
        }
    }
}
