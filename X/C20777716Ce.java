package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20777716Ce extends C0Z3R<C20780016Db, C20225913yI> implements InterfaceC1351280l9v {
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

    public C20777716Ce(FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.mModel = new C20780016Db(param);
        this.mPresenter = new C0Z3F<C20780016Db, Aweme>() { // from class: X.13yI
            @Override // X.C0Z3F
            public final List<Aweme> getAwemeList() {
                C20780016Db c20780016Db = (C20780016Db) this.mModel;
                if (c20780016Db != null) {
                    return c20780016Db.j;
                }
                return null;
            }

            @Override // X.C0Z3F
            public final List<Aweme> getItems() {
                C20780016Db c20780016Db = (C20780016Db) this.mModel;
                if (c20780016Db != null) {
                    return c20780016Db.j;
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
