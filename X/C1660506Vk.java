package X;

import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06Vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1660506Vk implements InterfaceC1628606Jd, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1628606Jd
    public final boolean LIZLLL() {
        return VrUtils.LJJI();
    }

    @Override // X.InterfaceC1628606Jd
    public final boolean LIZIZ(DataCenter dataCenter) {
        return VrUtils.LIZJ(dataCenter);
    }

    @Override // X.InterfaceC1628606Jd
    public final boolean LIZJ(DataCenter dataCenter) {
        return VrUtils.LJIIZILJ(dataCenter, true);
    }

    @Override // X.InterfaceC1628606Jd
    public final boolean LJFF(DataCenter dataCenter) {
        return VrUtils.LJIJJLI(dataCenter);
    }

    @Override // X.InterfaceC1628606Jd
    public final boolean isVrCamera(DataCenter dataCenter) {
        return VrUtils.LJIJI(dataCenter);
    }

    @Override // X.InterfaceC1628606Jd
    public final boolean LIZ(DataCenter dataCenter, boolean z) {
        return VrUtils.LJIILLIIL(dataCenter, z);
    }
}
