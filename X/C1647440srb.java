package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0srb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647440srb implements C07VH {
    public final InterfaceC1642330sjM a;
    public final C1647370srU b;
    public final C1647180srB c;
    public final C1647180srB d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final ReceiverType LIZ() {
        Object objLJFF;
        ReceiverType receiverType;
        if (this.b.LJIIIIZZ()) {
            return ReceiverType.AllMic;
        }
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1649250suW.class);
        } else {
            objLJFF = null;
        }
        C1649250suW c1649250suW = (C1649250suW) objLJFF;
        if (c1649250suW != null && (receiverType = c1649250suW.i) != null) {
            return receiverType;
        }
        IBaseUser iBaseUserLJIIIIZZ = this.d.LJIIIIZZ();
        if (iBaseUserLJIIIIZZ != null) {
            return this.c.LJII(iBaseUserLJIIIIZZ);
        }
        return ReceiverType.Anchor;
    }

    public C1647440srb(InterfaceC1642330sjM roomDataService, C1647370srU allMicService, C1647180srB selectReceiverService, C1647180srB giftSelectReceiverService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(selectReceiverService, "selectReceiverService");
        Intrinsics.checkNotNullParameter(giftSelectReceiverService, "giftSelectReceiverService");
        this.a = roomDataService;
        this.b = allMicService;
        this.c = selectReceiverService;
        this.d = giftSelectReceiverService;
    }
}
