package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16CZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16CZ extends C0Z3R<C20778116Ci, C0Z3Y> implements InterfaceC1351280l9v {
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

    public C16CZ(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB instanceof C20778116Ci ? abstractC1023460cdB : new C20778116Ci();
        this.mPresenter = new C0Z3F<C20778116Ci, BaseFlowFeed>() { // from class: X.0Z3Y
            @Override // X.C0Z3F
            public final List<BaseFlowFeed> getItems() {
                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB2 != null) {
                    return abstractC1023460cdB2.getItems();
                }
                return null;
            }

            @Override // X.C0Z3F
            public final List<Aweme> getAwemeList() {
                List items;
                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB2 != null) {
                    items = abstractC1023460cdB2.getItems();
                } else {
                    items = null;
                }
                List<Aweme> listLJIL = C20778116Ci.LJIL(items);
                Intrinsics.checkNotNullExpressionValue(listLJIL, "getAwemes(...)");
                return listLJIL;
            }

            @Override // X.C0Z3F
            public final String LJJJLZIJ(BaseFlowFeed baseFlowFeed) {
                Aweme aweme;
                BaseFlowFeed baseFlowFeed2 = baseFlowFeed;
                if (baseFlowFeed2 != null && (aweme = baseFlowFeed2.getAweme()) != null) {
                    String strLIZIZ = C16EO.LIZIZ(aweme);
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
                    return strLIZIZ;
                }
                return "";
            }
        };
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C16CI c16ci = new C16CI();
        c16ci.LIZ = feedParam.getPoiId();
        c16ci.LIZIZ = feedParam.getRelatedId();
        c16ci.LIZJ = 0;
        Object objLIZ = c16ci.LIZ();
        if (i == 1) {
            this.mPresenter.sendRequest(Integer.valueOf(i), objLIZ);
        } else {
            this.mPresenter.sendRequest(Integer.valueOf(i), objLIZ);
        }
    }
}
