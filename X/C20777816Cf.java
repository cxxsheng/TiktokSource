package X;

import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20777816Cf extends C0Z3R<C20779816Cz, C20226013yJ> implements InterfaceC1351280l9v {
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

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam param, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.mPresenter.sendRequest(Integer.valueOf(i));
    }

    public C20777816Cf(String poiId, String awemeId, int i, String cityCode, String rankCode, String extra, String transExtra, AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        AbstractC1023460cdB<?, ?> abstractC1023460cdB2 = abstractC1023460cdB;
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        Intrinsics.checkNotNullParameter(rankCode, "rankCode");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(transExtra, "transExtra");
        this.mModel = abstractC1023460cdB2 instanceof C20779816Cz ? abstractC1023460cdB2 : new C20779816Cz(i, poiId, awemeId, cityCode, rankCode, extra, transExtra);
        this.mPresenter = new C20226013yJ();
    }
}
