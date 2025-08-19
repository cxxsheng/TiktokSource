package X;

import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861420Xk1 extends C864590Xp8<SearchCardParams> {
    public final AObjectS159S0100000_21 b = new AObjectS159S0100000_21(this, 112);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C556050Lke> qLiveData;
        super.onUnBind();
        C861440Xk3 c861440Xk3 = (C861440Xk3) getQContext().vmOfManager(C861440Xk3.class);
        if (c861440Xk3 != null && (qLiveData = c861440Xk3.a) != null) {
            qLiveData.removeObserver(this.b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C864590Xp8
    public final void T(SearchCardParams model) {
        QLiveData<C556050Lke> qLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        C861440Xk3 c861440Xk3 = (C861440Xk3) getQContext().vmOfManager(C861440Xk3.class);
        if (c861440Xk3 != null && (qLiveData = c861440Xk3.a) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.b);
        }
    }
}
