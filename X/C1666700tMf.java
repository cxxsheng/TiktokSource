package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666700tMf implements InterfaceC1666690tMe, C14C6, InterfaceC1319840kLD, InterfaceC1319850kLE {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final CommentListScene LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1666700tMf)) {
            return false;
        }
        C1666700tMf c1666700tMf = (C1666700tMf) obj;
        return Intrinsics.areEqual(this.LIZ, c1666700tMf.LIZ) && this.LIZIZ == c1666700tMf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1666700tMf.LIZJ) && this.LIZLLL == c1666700tMf.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        CommentListScene commentListScene = this.LIZLLL;
        return iHashCode + (commentListScene == null ? 0 : commentListScene.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggCommentOComponentParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", pageType=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", commentListScene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C14C6
    public final CommentListScene LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2178708Ys
    public final Aweme getAweme() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2178708Ys
    public final String getEnterFrom() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2178708Ys
    public final int getPageType() {
        return this.LIZIZ;
    }

    public C1666700tMf(Aweme aweme, int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = enterFrom;
        this.LIZLLL = null;
    }
}
