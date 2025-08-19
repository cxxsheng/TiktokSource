package X;

import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.live.LiveModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747240TCt {
    public static final boolean LIZIZ(CreationData source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!C704590Rde.LIZLLL()) {
            return false;
        }
        LiveModel liveModel = source.getLiveModel();
        if (liveModel != null && C748290TGu.LJ(liveModel)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(VideoPublishEditModel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!C704590Rde.LIZLLL()) {
            return false;
        }
        LiveModel liveModel = source.livePublishModel;
        if (liveModel != null) {
            Intrinsics.checkNotNull(liveModel);
            if (C748290TGu.LJ(liveModel)) {
                return false;
            }
        }
        CommentVideoModel commentVideoModel = source.commentVideoModel;
        if (commentVideoModel != null && commentVideoModel.getType() == 9) {
            return false;
        }
        return true;
    }
}
