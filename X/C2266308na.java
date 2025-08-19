package X;

import Y.AObjectS144S0100000_4;
import Y.AObjectS66S0200000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2266308na extends LandscapeFragmentBasePresenter implements InterfaceC2238708j8<C21629419e5> {
    public final int u;
    public LandscapeFeedItem v;
    public C2266508nc w;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        FragmentActivity activity;
        super.onUnBind();
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Fragment fragment = getQContext().getFragment();
        FragmentActivity activity2 = null;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        if (commentServiceLLLL.LLJZ(activity)) {
            CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
            Fragment fragment2 = getQContext().getFragment();
            if (fragment2 != null) {
                activity2 = fragment2.getActivity();
            }
            commentServiceLLLL2.LJJLL(activity2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2266308na(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = 0;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        if (!z && Intrinsics.areEqual(LLJZIJLIL().h.getValue(), Boolean.TRUE)) {
            LLJZIJLIL().g.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        if (c21629419e5 != null && c21629419e5.LIZ == 57) {
            LLJZIJLIL().h.postValue(Boolean.FALSE);
        }
    }

    public final String LLLIILIL(long j) {
        if (j > 0) {
            LandscapeFeedItem landscapeFeedItem = this.v;
            if (landscapeFeedItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem = null;
            }
            if (C1695730u7U.LIZJ(landscapeFeedItem.getAweme())) {
                String strLIZIZ = C1HGI.LIZIZ(j);
                Intrinsics.checkNotNull(strLIZIZ);
                return strLIZIZ;
            }
        }
        String string = getQContext().context().getString(R.string.__res_0x7f11552d);
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        long commentCount;
        AwemeStatistics statistics;
        AwemeStatistics statistics2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        this.v = landscapeFeedItem;
        C2266508nc c2266508nc = (C2266508nc) view;
        this.w = c2266508nc;
        C2266508nc c2266508nc2 = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        long commentCount2 = 0;
        if (aweme != null && (statistics2 = aweme.getStatistics()) != null) {
            commentCount = statistics2.getCommentCount();
        } else {
            commentCount = 0;
        }
        c2266508nc.setText(LLLIILIL(commentCount));
        C2266508nc c2266508nc3 = this.w;
        if (c2266508nc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentView");
            c2266508nc3 = null;
        }
        c2266508nc3.setOnClick(new ALambdaS835S0100000_4(this, 375));
        LLJZIJLIL().g.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 109));
        LLJZ().f11116X.observe(getQContext().lifecycleOwner(), new AObjectS66S0200000_4(qModel, this, 12));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("评论");
        LandscapeFeedItem landscapeFeedItem2 = this.v;
        if (landscapeFeedItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem2 = null;
        }
        Aweme aweme2 = landscapeFeedItem2.getAweme();
        if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
            commentCount2 = statistics.getCommentCount();
        }
        sb.append(LLLIILIL(commentCount2));
        String strRelease = StringBuilderCache.release(sb);
        C2266508nc c2266508nc4 = this.w;
        if (c2266508nc4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentView");
        } else {
            c2266508nc2 = c2266508nc4;
        }
        C0HHR.LIZ(c2266508nc2, strRelease);
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LIZJ(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 110));
        if (LandscapeLayoutUIOpt.LIZ()) {
            Query query = getQuery();
            int i = C2297808sf.LJIIJ;
            query.expandTouchSize(0, i, 0, i);
        } else {
            Query query2 = getQuery();
            int i2 = C2297808sf.LJIIIIZZ;
            query2.expandTouchSize(0, i2, 0, i2);
        }
    }
}
