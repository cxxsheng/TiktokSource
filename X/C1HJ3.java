package X;

import com.ss.android.ugc.aweme.discover.presenter.viewmodel.SearchHotSpotPublishViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HJ3, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HJ3 extends C1HJ4<SearchHotSpotPublishViewModel> implements InterfaceC2359831HJa {
    public final SearchHotSpotPublishViewModel LIZIZ;

    @Override // X.InterfaceC2359831HJa
    public final void LIZJ() {
        this.LIZIZ.a = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HJ3(SearchHotSpotPublishViewModel vm) {
        super(vm);
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LIZIZ = vm;
    }
}
