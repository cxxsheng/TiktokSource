package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2382709Fe extends C09FV implements QIMust {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        if (qModel instanceof C2383509Fm) {
            C2383509Fm data = (C2383509Fm) qModel;
            this.b = data;
            HolderRootVM holderRootVMU = U();
            if (holderRootVMU != null) {
                Intrinsics.checkNotNullParameter(data, "data");
                holderRootVMU.a.setValue(data);
                MutableLiveData<Boolean> mutableLiveData = holderRootVMU.c;
                Boolean bool = Boolean.FALSE;
                mutableLiveData.setValue(bool);
                holderRootVMU.d.setValue(data.f);
                holderRootVMU.g.setValue(data.e);
                holderRootVMU.j.setValue(0L);
                holderRootVMU.k.setValue(bool);
                holderRootVMU.l.setValue(bool);
                holderRootVMU.f11152m.setValue(bool);
                holderRootVMU.f11153t.setValue(bool);
            }
        }
    }
}
