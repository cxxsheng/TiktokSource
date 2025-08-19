package X;

import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondGuideTipCardPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986630bfm extends AbstractC986660bfp implements InterfaceC985860beX {
    public GrouponDiamondGuideTipCardPresenter d;

    @Override // X.InterfaceC985860beX
    public final View LLLLZ() {
        return null;
    }

    @Override // X.InterfaceC985860beX
    public final View d0() {
        return null;
    }

    @Override // X.InterfaceC985860beX
    public final String getLynxSchema() {
        return null;
    }

    @Override // X.InterfaceC985860beX
    public final int getCardType() {
        GrouponDiamondGuideTipCardPresenter grouponDiamondGuideTipCardPresenter = this.d;
        if (grouponDiamondGuideTipCardPresenter != null) {
            return grouponDiamondGuideTipCardPresenter.getCardType();
        }
        return -1;
    }

    @Override // X.AbstractC986660bfp
    public final void i2(C986510bfa group) {
        Intrinsics.checkNotNullParameter(group, "group");
        GrouponDiamondGuideTipCardPresenter grouponDiamondGuideTipCardPresenter = new GrouponDiamondGuideTipCardPresenter(this.a);
        group.LIZLLL(grouponDiamondGuideTipCardPresenter);
        this.d = grouponDiamondGuideTipCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C986630bfm(C986730bfw vhContext, View itemView, int i) {
        super(vhContext, itemView, i);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
