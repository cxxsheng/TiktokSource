package X;

import com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;

/* renamed from: X.0tFA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662050tFA implements InterfaceC1662100tFF {
    public final /* synthetic */ DefaultPlayController LIZ;

    @Override // X.InterfaceC1662100tFF
    public final boolean checkTaskEnable() {
        IHorizonProgressEnable horizonProgressEnable;
        DefaultPlayController defaultPlayController = this.LIZ;
        if (defaultPlayController.d.f) {
            InterfaceC1660950tDO interfaceC1660950tDO = defaultPlayController.v.LJIIJ;
            if (interfaceC1660950tDO == null || (horizonProgressEnable = interfaceC1660950tDO.getHorizonProgressEnable()) == null || horizonProgressEnable.checkTaskEnable()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1662050tFA(DefaultPlayController defaultPlayController) {
        this.LIZ = defaultPlayController;
    }

    @Override // X.InterfaceC1662100tFF
    public final void LIZIZ(float f) {
        DefaultPlayController defaultPlayController = this.LIZ;
        defaultPlayController.LJ().mQ(f, defaultPlayController.getCurrentPosition());
    }

    @Override // X.InterfaceC1662100tFF
    public final void LIZ(float f, long j, float f2, long j2) {
        this.LIZ.LJIIJ(f, j, f2);
    }
}
