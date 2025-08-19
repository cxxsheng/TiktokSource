package X;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ad.comment.fragment.AdCommentFragmentAdapter;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056050dTk {
    public final Fragment LIZ;
    public final RecyclerView LIZIZ;
    public final Aweme LIZJ;
    public final String LIZLLL;
    public final CommentPublishScene LJ;
    public final InterfaceC1050040dK3 LJFF;
    public final VideoCommentPageParam LJI;
    public final InterfaceC1050100dK9 LJII;
    public BravoInputConfig LJIIIIZZ;
    public boolean LJIIIZ;
    public C1050140dKD LJIIJ;

    public C1056050dTk(Fragment fragment, RecyclerView recyclerView, Aweme aweme, CommentPublishScene sceneId, AdCommentFragmentAdapter commentEmbedAdapter, VideoCommentPageParam videoCommentPageParam, C1050180dKH commentEmbedMapper) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(commentEmbedAdapter, "commentEmbedAdapter");
        Intrinsics.checkNotNullParameter(videoCommentPageParam, "videoCommentPageParam");
        Intrinsics.checkNotNullParameter(commentEmbedMapper, "commentEmbedMapper");
        this.LIZ = fragment;
        this.LIZIZ = recyclerView;
        this.LIZJ = aweme;
        this.LIZLLL = "139";
        this.LJ = sceneId;
        this.LJFF = commentEmbedAdapter;
        this.LJI = videoCommentPageParam;
        this.LJII = commentEmbedMapper;
        this.LJIIIIZZ = C1051840dMx.LJIIJ;
    }
}
