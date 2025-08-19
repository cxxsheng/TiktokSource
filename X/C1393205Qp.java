package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS144S0100000_4;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1393205Qp extends QPresenter {
    public C342950DPu a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.a = (C342950DPu) getQContext().vmOfActivity(C342950DPu.class);
        getQuery().find(R.id.h5t).clickListener(new ACListenerS40S0100000_2(this, 850));
        C342950DPu c342950DPu = this.a;
        if (c342950DPu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c342950DPu = null;
        }
        c342950DPu.b.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS144S0100000_4(this, 11), true);
    }
}
