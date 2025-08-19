package X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1049180dIf extends QAsyncPresenter {
    public boolean g;
    public CmtModel h;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public void LJJIII() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    public abstract void LJJIJ(LifecycleOwner lifecycleOwner, CmtModel cmtModel);

    public abstract void LJJIJIIJIL(CmtModel cmtModel, View view);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        if (qModel == null) {
            return;
        }
        boolean z = qModel instanceof CmtModel;
        if (z) {
            CmtModel model = (CmtModel) qModel;
            this.h = model;
            Intrinsics.checkNotNullParameter(model, "model");
        }
        if (!this.g) {
            this.g = true;
            if (z) {
                LJJIJ(getQContext().lifecycleOwner(), (CmtModel) qModel);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (qModel != null && (qModel instanceof CmtModel)) {
            getQuery().LJJ(new ALambdaS298S0300000_24(this, qModel, view, 3));
        }
    }
}
