package X;

import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986640bfn extends AbstractC986660bfp implements InterfaceC985860beX {
    public GrouponDiamondCardPresenter d;

    @Override // X.InterfaceC985860beX
    public final View LLLLZ() {
        return null;
    }

    @Override // X.InterfaceC985860beX
    public final String getLynxSchema() {
        return null;
    }

    @Override // X.InterfaceC985860beX
    public final View d0() {
        GrouponDiamondCardPresenter grouponDiamondCardPresenter = this.d;
        if (grouponDiamondCardPresenter != null) {
            return grouponDiamondCardPresenter.d0();
        }
        return null;
    }

    @Override // X.InterfaceC985860beX
    public final int getCardType() {
        GrouponDiamondCardPresenter grouponDiamondCardPresenter = this.d;
        if (grouponDiamondCardPresenter != null) {
            return grouponDiamondCardPresenter.getCardType();
        }
        return -1;
    }

    @Override // X.AbstractC986660bfp
    public final void i2(C986510bfa group) {
        Intrinsics.checkNotNullParameter(group, "group");
        GrouponDiamondCardPresenter grouponDiamondCardPresenter = new GrouponDiamondCardPresenter(this.a);
        group.LIZLLL(grouponDiamondCardPresenter);
        this.d = grouponDiamondCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C986640bfn(C986730bfw vhContext, View itemView, int i) {
        super(vhContext, itemView, i);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
