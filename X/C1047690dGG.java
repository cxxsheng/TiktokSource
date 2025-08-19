package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047690dGG extends AbstractC1053660dPt {
    public VideoCommentPageParam h;
    public C1043750d9u i;
    public int j;

    @Override // X.InterfaceC1061360dcJ
    public final String getEventType() {
        VideoCommentPageParam videoCommentPageParam = this.h;
        if (videoCommentPageParam != null) {
            return videoCommentPageParam.getEventType();
        }
        return null;
    }

    @Override // X.AbstractC1053660dPt, X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA referrerTrackNode() {
        VideoCommentPageParam videoCommentPageParam = this.h;
        if (videoCommentPageParam != null) {
            return videoCommentPageParam.getCommentTrackNode();
        }
        return null;
    }

    public final void LIZIZ(VideoCommentPageParam videoCommentPageParam) {
        InterfaceC1052840dOZ commentHostAwemePlayerDelegate;
        this.h = videoCommentPageParam;
        if (videoCommentPageParam != null) {
            commentHostAwemePlayerDelegate = videoCommentPageParam.getCommentHostAwemePlayerDelegate();
        } else {
            commentHostAwemePlayerDelegate = null;
        }
        LIZ(commentHostAwemePlayerDelegate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1047690dGG(InterfaceC1048240dH9 pageOwner, FragmentActivity activity) {
        super(pageOwner, activity);
        Intrinsics.checkNotNullParameter(pageOwner, "pageOwner");
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
