package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1319510kKg extends QPresenter {
    public void U(C1319820kLB hotSpotDetailPageContext) {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (qModel == null) {
            return;
        }
        C1319820kLB c1319820kLB = (C1319820kLB) qModel;
        if (!c1319820kLB.a.isAdded()) {
            return;
        }
        U(c1319820kLB);
    }

    public final void T(MutableLiveData data, Observer observer) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(observer, "observer");
        data.observe(getQContext().lifecycleOwner(), observer);
    }
}
