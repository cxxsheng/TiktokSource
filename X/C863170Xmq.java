package X;

import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xmq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863170Xmq<S> extends AbstractC870630Xys<S, C865660Xqr> {
    public final AObjectS159S0100000_21 d;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C863190Xms> qLiveData;
        super.onUnBind();
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null && (qLiveData = c861500Xk9.c) != null) {
            qLiveData.removeObserver(this.d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C863170Xmq(InterfaceC864550Xp4<S, C865660Xqr> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = new AObjectS159S0100000_21(this, 171);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C865660Xqr moduleModel) {
        QLiveData<C863190Xms> qLiveData;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null && (qLiveData = c861500Xk9.c) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.d);
        }
    }
}
