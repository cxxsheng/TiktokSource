package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.profile.model.UserStateFeedModel;
import java.util.List;

/* renamed from: X.16Cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20777616Cd extends C0Z3R<C0Z3G<FollowFeed, FollowFeedList>, C20225213yB> implements InterfaceC1351280l9v {
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 1;
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        ((C0Z3F) this.mPresenter).LJJJJZI(c0z31);
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        ((C0Z3F) this.mPresenter).LJJLIIIJILLIZJL(true);
    }

    public C20777616Cd(AbstractC1023460cdB abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB instanceof UserStateFeedModel ? abstractC1023460cdB : new UserStateFeedModel();
        this.mPresenter = new C0Z3F<C0Z3G<FollowFeed, FollowFeedList>, FollowFeed>() { // from class: X.13yB
            @Override // X.C0Z3F
            public final List<FollowFeed> getItems() {
                T t2 = this.mModel;
                if (t2 == 0) {
                    return null;
                }
                return ((AbstractC1023460cdB) t2).getItems();
            }

            @Override // X.C0Z3F
            public final List<Aweme> getAwemeList() {
                if (((AbstractC1023460cdB) this.mModel).getItems() == null) {
                    return null;
                }
                return C2397141Ilx.LIZIZ.LJJLIIIJJI(((AbstractC1023460cdB) this.mModel).getItems());
            }

            @Override // X.C0Z3F
            public final String LJJJLZIJ(FollowFeed followFeed) {
                FollowFeed followFeed2 = followFeed;
                if (followFeed2 == null) {
                    return "";
                }
                return C16EO.LIZIZ(followFeed2.getAweme());
            }
        };
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        this.mPresenter.sendRequest(Integer.valueOf(i), feedParam.getUid(), feedParam.getSecUid());
    }
}
