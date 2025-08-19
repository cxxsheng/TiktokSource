package X;

import X.C0Z3F;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.detail.presenter.d;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z33, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0Z33<MODEL extends d<?, ?>, PRESENTER extends C0Z3F<MODEL, Aweme>> extends C0Z3R<MODEL, PRESENTER> implements InterfaceC1351280l9v {
    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        ((C0Z3F) this.mPresenter).LJJJJZI(c0z31);
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.mModel != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        ((C0Z3F) this.mPresenter).LJJLIIIJILLIZJL(true);
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.mPresenter.sendRequest(Integer.valueOf(i));
    }
}
