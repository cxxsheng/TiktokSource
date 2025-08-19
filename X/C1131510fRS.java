package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager;
import com.ss.android.ugc.pendant_base.presenter.gift.NewGiftPendantPresenter;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131510fRS implements InterfaceC1131670fRi {
    public final NewGiftPendantPresenter a;
    public final String b;
    public C1131540fRV c;

    public final C1131520fRT LIZLLL() {
        NewGiftPendant topView = this.a.getTopView();
        if (topView != null) {
            return topView.getAllowanceNewGiftBlock();
        }
        return null;
    }

    public final void LJJIJL() {
        ALog.i(this.b, "hidePendantAllowance");
        this.c = null;
        C1131520fRT c1131520fRTLIZLLL = LIZLLL();
        if (c1131520fRTLIZLLL != null) {
            c1131520fRTLIZLLL.hide();
        }
    }

    @Override // X.InterfaceC1131670fRi
    public final void LJJJI() {
        C1131540fRV c1131540fRV = this.c;
        if (c1131540fRV == null || c1131540fRV.LIZ() == null) {
            C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
            if (!GiftPendantStatusManager.LJFF()) {
                C1131540fRV c1131540fRV2 = this.c;
                if (c1131540fRV2 != null) {
                    ALog.i(this.b, "syncPendantAllowanceIfNeed");
                    C1131520fRT c1131520fRTLIZLLL = LIZLLL();
                    if (c1131520fRTLIZLLL != null) {
                        c1131520fRTLIZLLL.LJ(c1131540fRV2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        C1131520fRT c1131520fRTLIZLLL2 = LIZLLL();
        if (c1131520fRTLIZLLL2 != null) {
            c1131520fRTLIZLLL2.hide();
        }
    }

    public C1131510fRS(NewGiftPendantPresenter giftPendantPresenter) {
        Intrinsics.checkNotNullParameter(giftPendantPresenter, "giftPendantPresenter");
        this.a = giftPendantPresenter;
        this.b = "NewGiftPendantAllowancePresenter";
    }
}
