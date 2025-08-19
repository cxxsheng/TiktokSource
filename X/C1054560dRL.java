package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054560dRL {
    public static final void LIZ(VideoCommentPageParam videoCommentPageParam, final InterfaceC1051350dMA trackNode) {
        Intrinsics.checkNotNullParameter(videoCommentPageParam, "<this>");
        Intrinsics.checkNotNullParameter(trackNode, "trackNode");
        final InterfaceC1051350dMA commentTrackNode = videoCommentPageParam.getCommentTrackNode();
        videoCommentPageParam.setCommentTrackNode(new AbstractC1054570dRM() { // from class: X.0dRK
            @Override // X.AbstractC1054570dRM, X.InterfaceC1051350dMA
            public final InterfaceC1051350dMA referrerTrackNode() {
                return commentTrackNode;
            }

            @Override // X.AbstractC1054570dRM, X.InterfaceC1051350dMA
            public final ITrackContext mh() {
                return trackNode.mh();
            }

            @Override // X.InterfaceC1051350dMA
            public final void nh(C03B7 params, String eventName) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                trackNode.nh(params, eventName);
            }
        });
    }
}
