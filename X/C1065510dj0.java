package X;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065510dj0 {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final VideoCommentPageParam LIZLLL;

    public C1065510dj0(Context ctx, VideoCommentPageParam videoCommentPageParam, Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = ctx;
        this.LIZIZ = aweme;
        this.LIZJ = enterFrom;
        this.LIZLLL = videoCommentPageParam;
    }
}
