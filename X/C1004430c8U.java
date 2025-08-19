package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.Lazy;

/* renamed from: X.0c8U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004430c8U extends C0Z3R<C1008340cEn, C1004220c89> implements InterfaceC1351280l9v {
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 7;
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        ((C1004220c89) this.mPresenter).b = c0z31;
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        ((C1004220c89) this.mPresenter).d = true;
    }

    public C1004430c8U(AbstractC1023460cdB abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB instanceof C1008340cEn ? abstractC1023460cdB : new C1008340cEn(6);
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean init(Fragment fragment) {
        this.mPresenter = new C1004220c89("nearby_secondary", 0);
        return true;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        C1004280c8F c1004280c8F = new C1004280c8F();
        c1004280c8F.LIZ = i;
        c1004280c8F.LIZIZ = 7;
        c1004280c8F.LIZJ = 2;
        c1004280c8F.LIZLLL = 0;
        Lazy lazy = NearbyUtils.LIZ;
        c1004280c8F.LJ = 0;
        c1004280c8F.LJI = 7;
        c1004280c8F.LJIIIZ = feedParam.getExtra().get("to_secondary_video_id");
        c1004280c8F.LJIILIIL = feedParam.getExtra().get("from_nearby_trans_extra");
        this.mPresenter.sendRequest(Integer.valueOf(i), c1004280c8F);
    }
}
