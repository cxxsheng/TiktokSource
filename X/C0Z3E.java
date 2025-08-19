package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3E, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z3E extends C0Z3R<C410970FxE, C0Z3D> implements InterfaceC1351280l9v {
    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        ((C0Z3F) this.mPresenter).LJJJJZI(c0z31);
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        ((C0Z3F) this.mPresenter).LJJLIIIJILLIZJL(true);
    }

    public C0Z3E(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB instanceof C410970FxE ? abstractC1023460cdB : new C410970FxE();
        this.mPresenter = new C0Z3F<C410970FxE, C410980FxF>() { // from class: X.0Z3D
            @Override // X.C0Z3F
            public final List<C410980FxF> getItems() {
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
                List<Aweme> listLJIIZILJ = C410970FxE.LJIIZILJ(items);
                Intrinsics.checkNotNullExpressionValue(listLJIIZILJ, "getAwemes(...)");
                return listLJIIZILJ;
            }

            @Override // X.C0Z3F, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                super.onFailed(exc);
                K k = this.mView;
                if (k != 0) {
                    ((C0XH9) k).showLoadError(exc);
                }
            }

            @Override // X.C0Z3F
            public final String LJJJLZIJ(C410980FxF c410980FxF) {
                Aweme awemeLIZ;
                C410980FxF c410980FxF2 = c410980FxF;
                if (c410980FxF2 != null && (awemeLIZ = c410980FxF2.LIZ()) != null) {
                    String strLIZIZ = C16EO.LIZIZ(awemeLIZ);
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
        this.mPresenter.sendRequest("", "", feedParam.getCityCode(), "", feedParam.getDistrictCode(), feedParam.getBackendType());
    }
}
