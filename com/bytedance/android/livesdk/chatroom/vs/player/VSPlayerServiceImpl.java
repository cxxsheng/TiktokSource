package com.bytedance.android.livesdk.chatroom.vs.player;

import X.C06XK;
import X.C1767306pI;
import X.C1772806qB;
import X.InterfaceC1665506Xi;
import X.InterfaceC1772606q9;
import X.InterfaceC1772706qA;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes34.dex */
public class VSPlayerServiceImpl implements IVSPlayerService {
    public static final C1772806qB Companion = new Object() { // from class: X.06qB
    };

    @Override // com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService
    public InterfaceC1665506Xi provideVSPlayerTipService(DataCenter dataCenter) {
        InterfaceC1772606q9 interfaceC1772606q9LIZ = C1767306pI.LIZ();
        if (interfaceC1772606q9LIZ != null) {
            return interfaceC1772606q9LIZ.provideVSPlayerTipService(dataCenter);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService
    public C06XK provideVSPlayerViewControlService(DataCenter dataCenter) {
        InterfaceC1772606q9 interfaceC1772606q9LIZ = C1767306pI.LIZ();
        if (interfaceC1772606q9LIZ != null) {
            return interfaceC1772606q9LIZ.provideVSPlayerViewControlService(dataCenter);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService
    public IPlayerProgressService provideVSProgressService(DataCenter dataCenter) {
        InterfaceC1772706qA interfaceC1772706qA = (InterfaceC1772706qA) VSScopeUtil.INSTANCE.provideService(InterfaceC1772706qA.class);
        if (interfaceC1772706qA != null) {
            return interfaceC1772706qA.LIZ(dataCenter);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService
    public void releaseService(DataCenter dataCenter) {
        if (dataCenter == null) {
            return;
        }
        InterfaceC1772706qA interfaceC1772706qA = (InterfaceC1772706qA) VSScopeUtil.INSTANCE.provideService(InterfaceC1772706qA.class);
        if (interfaceC1772706qA != null) {
            interfaceC1772706qA.releaseService(dataCenter);
        }
        InterfaceC1772606q9 interfaceC1772606q9LIZ = C1767306pI.LIZ();
        if (interfaceC1772606q9LIZ != null) {
            interfaceC1772606q9LIZ.releaseService(dataCenter);
        }
    }
}
