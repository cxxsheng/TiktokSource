package X;

import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.13uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20203613uh implements InterfaceC1319850kLE, C14C6, InterfaceC1666690tMe {
    public final /* synthetic */ C20140813kZ LIZ;

    @Override // X.InterfaceC2178708Ys
    public final String getEnterFrom() {
        return "listen_video";
    }

    @Override // X.InterfaceC2178708Ys
    public final int getPageType() {
        return 0;
    }

    @Override // X.C14C6
    public final CommentListScene LIZ() {
        return CommentListScene.LISTEN_AWEME;
    }

    @Override // X.InterfaceC2178708Ys
    public final Aweme getAweme() {
        return this.LIZ.getAweme();
    }

    public C20203613uh(C20140813kZ c20140813kZ) {
        this.LIZ = c20140813kZ;
    }
}
