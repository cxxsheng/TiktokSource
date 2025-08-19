package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079510e5a {
    public final Fragment LIZ;
    public final QContext LIZIZ;
    public final VideoItemParams LIZJ;
    public final CommentBottomInputPresenter LIZLLL;
    public final FeedItemFragmentVM LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1079510e5a)) {
            return false;
        }
        C1079510e5a c1079510e5a = (C1079510e5a) obj;
        return Intrinsics.areEqual(this.LIZ, c1079510e5a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1079510e5a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1079510e5a.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1079510e5a.LIZLLL) && Intrinsics.areEqual(this.LJ, c1079510e5a.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        FeedItemFragmentVM feedItemFragmentVM = this.LJ;
        return iHashCode + (feedItemFragmentVM == null ? 0 : feedItemFragmentVM.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TriggerBottomParam(fragment=");
        sb.append(this.LIZ);
        sb.append(", qContext=");
        sb.append(this.LIZIZ);
        sb.append(", videoItemParams=");
        sb.append(this.LIZJ);
        sb.append(", presenter=");
        sb.append(this.LIZLLL);
        sb.append(", feedItemFragmentVM=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1079510e5a(Fragment fragment, QContext qContext, VideoItemParams videoItemParams, CommentBottomInputPresenter presenter, FeedItemFragmentVM feedItemFragmentVM) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.LIZ = fragment;
        this.LIZIZ = qContext;
        this.LIZJ = videoItemParams;
        this.LIZLLL = presenter;
        this.LJ = feedItemFragmentVM;
    }
}
