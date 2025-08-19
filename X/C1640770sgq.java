package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.scope.ScopeManager;

/* renamed from: X.0sgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640770sgq implements InterfaceC1640760sgp, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1640760sgp
    public final IBaseUser lZ0() {
        Object objLJFF;
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1649250suW.class);
        } else {
            objLJFF = null;
        }
        C1649250suW c1649250suW = (C1649250suW) objLJFF;
        if (c1649250suW == null) {
            return null;
        }
        return c1649250suW.h;
    }
}
