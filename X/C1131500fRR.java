package X;

import com.ss.android.ugc.pendant_base.presenter.gift.NewGiftPendantPresenter;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131500fRR implements InterfaceC1131680fRj {
    public final NewGiftPendantPresenter a;
    public boolean b;
    public final Map<String, String> c;

    @Override // X.InterfaceC1131680fRj
    public final boolean LLZLI() {
        return false;
    }

    public C1131500fRR(NewGiftPendantPresenter giftPendantPresenter) {
        Intrinsics.checkNotNullParameter(giftPendantPresenter, "giftPendantPresenter");
        this.a = giftPendantPresenter;
        this.c = new LinkedHashMap();
    }

    @Override // X.InterfaceC1131680fRj
    public final void LJLLI(Function0 function0) {
        C288640BCx shoppingNormalRightExtendBlock;
        ((LinkedHashMap) this.c).clear();
        NewGiftPendant topView = this.a.getTopView();
        if (topView != null && (shoppingNormalRightExtendBlock = topView.getShoppingNormalRightExtendBlock()) != null) {
            shoppingNormalRightExtendBlock.LIZJ(new ALambdaS550S0200000_25(this, (C1131500fRR) function0, (Function0<Unit>) 94), false);
        }
    }
}
