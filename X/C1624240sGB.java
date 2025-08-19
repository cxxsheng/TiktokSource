package X;

import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.livesdk.revenue.service.ui.RevCardWindow;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sGB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624240sGB implements InterfaceC1635630sYY {
    public final RevCardWindow LIZ;

    @Override // X.InterfaceC1635630sYY
    public final void dismiss() {
        this.LIZ.dismiss();
    }

    @Override // X.InterfaceC1635630sYY
    public final void show() {
        this.LIZ.show();
    }

    public C1624240sGB(RevCardWindow card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.LIZ = card;
    }

    public final void LIZIZ(C1642440sjX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RevCardWindow revCardWindow = this.LIZ;
        revCardWindow.getClass();
        if (!((ArrayList) revCardWindow.p).contains(listener)) {
            ((ArrayList) revCardWindow.p).add(listener);
        }
    }

    @Override // X.InterfaceC1635630sYY
    public final void LIZ(C1624250sGC revCardConfig) {
        Intrinsics.checkNotNullParameter(revCardConfig, "revCardConfig");
        RevCardWindow revCardWindow = this.LIZ;
        revCardWindow.getClass();
        revCardWindow.o = revCardConfig;
        C961280b0t c961280b0t = revCardWindow.o.LIZ;
        CardConstraint cardConstraint = new CardConstraint(c961280b0t.LIZ, c961280b0t.LIZIZ);
        C1624260sGD c1624260sGD = revCardConfig.LIZIZ;
        cardConstraint.LIZLLL = c1624260sGD.LIZ;
        cardConstraint.LJ = c1624260sGD.LIZIZ;
        cardConstraint.LJFF = c1624260sGD.LIZJ;
        cardConstraint.LJI = c1624260sGD.LIZLLL;
        revCardWindow.q = cardConstraint;
        revCardWindow.LJIIIZ(cardConstraint);
    }
}
