package X;

import com.ss.android.ugc.aweme.anchor.tab.view.AnchorSelectionListFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19263110Hq implements InterfaceC19263510Hu {
    public final InterfaceC19263310Hs LIZ;
    public final C10I0 LIZIZ;

    @Override // X.InterfaceC19263510Hu
    public final void showLoadMoreLoading() {
        this.LIZ.showLoadMoreLoading();
    }

    @Override // X.InterfaceC19263510Hu
    public final void showLoadMoreError(Exception exc) {
        this.LIZ.showLoadMoreError(exc);
    }

    @Override // X.InterfaceC19263510Hu
    public final void onLoadMoreResult(List<? extends Object> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ.onLoadMoreResult(list, z);
    }

    public C19263110Hq(AnchorSelectionListFragment view, C19263210Hr parentPresenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parentPresenter, "parentPresenter");
        this.LIZ = view;
        this.LIZIZ = parentPresenter;
        parentPresenter.a = this;
    }
}
