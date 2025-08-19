package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3K, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z3K extends C0Z3R<C414680G7r, C0Z3J> implements InterfaceC1351280l9v, InterfaceC1351320l9z {
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 14000;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return true;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return !this.mModel.LJIILIIL();
    }

    @Override // X.InterfaceC1351320l9z
    public final boolean shouldSetRefreshListener() {
        return this.mModel.LJIILIIL();
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void unInit() {
        super.unInit();
        C414630G7m.LIZJ.clear();
        C414630G7m.LJ.clear();
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        ((C0Z3F) this.mPresenter).LJJJJZI(c0z31);
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        ((C0Z3F) this.mPresenter).LJJLIIIJILLIZJL(true);
    }

    public C0Z3K(AbstractC1023460cdB abstractC1023460cdB, FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!(abstractC1023460cdB instanceof C414680G7r)) {
            List<String> userList = param.getUserList();
            Intrinsics.checkNotNullExpressionValue(userList, "getUserList(...)");
            abstractC1023460cdB = new C414680G7r(userList, param.getUserList().indexOf(param.getUid()));
        }
        this.mModel = abstractC1023460cdB;
        this.mPresenter = new C0Z3F<C414680G7r, Aweme>() { // from class: X.0Z3J
            @Override // X.C0Z3F
            public final boolean LJJLI() {
                return LJJLIIIIJ();
            }

            @Override // X.C0Z3F
            public final List<Aweme> getAwemeList() {
                return ((AbstractC1023460cdB) this.mModel).getItems();
            }

            @Override // X.C0Z3F
            public final List<Aweme> getItems() {
                return ((AbstractC1023460cdB) this.mModel).getItems();
            }

            @Override // X.C0Z3F
            public final String LJJJLZIJ(Aweme aweme) {
                return C16EO.LIZIZ(aweme);
            }
        };
        List<String> userList2 = param.getUserList();
        Intrinsics.checkNotNullExpressionValue(userList2, "getUserList(...)");
        C414630G7m.LJ = CollectionsKt___CollectionsKt.toMutableList((Collection) userList2);
    }
}
