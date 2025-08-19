package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.DetailPoiFEFeedsSyncListModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20777516Cc extends C0Z3R<DetailPoiFEFeedsSyncListModel, C20225313yC> implements InterfaceC1351280l9v {
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 10;
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        ((C0Z3F) this.mPresenter).LJJJJZI(c0z31);
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        ((C0Z3F) this.mPresenter).LJJLIIIJILLIZJL(true);
    }

    public C20777516Cc(FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.mModel = new DetailPoiFEFeedsSyncListModel(param);
        this.mPresenter = new C0Z3F<DetailPoiFEFeedsSyncListModel, Aweme>() { // from class: X.13yC
            @Override // X.C0Z3F
            public final List<Aweme> getAwemeList() {
                AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB != null) {
                    return abstractC1023460cdB.getItems();
                }
                return null;
            }

            @Override // X.C0Z3F
            public final List<Aweme> getItems() {
                AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB != null) {
                    return abstractC1023460cdB.getItems();
                }
                return null;
            }

            @Override // X.C0Z3F
            public final String LJJJLZIJ(Aweme aweme) {
                String strLIZIZ = C16EO.LIZIZ(aweme);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
                return strLIZIZ;
            }
        };
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.mPresenter.sendRequest(Integer.valueOf(i));
    }
}
