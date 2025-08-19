package com.bytedance.android.livesdk.chatroom.vs_base.player;

import X.AnonymousClass0710;
import X.C06YM;
import X.C07VH;
import X.C18444074d;
import X.InterfaceC1667106Xy;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679906bC;
import X.InterfaceC1734406jz;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class ReplayPlayerServiceImpl implements InterfaceC1669606Yx, C07VH {
    public final Lazy a = C18444074d.LIZ(AFLambdaS299S0000000_3.get$arr$(243));
    public final Lazy b = C18444074d.LIZ(AFLambdaS299S0000000_3.get$arr$(242));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1669606Yx
    public final InterfaceC1679906bC LIZ(DataCenter dataCenter) {
        InterfaceC1667106Xy interfaceC1667106Xy = (InterfaceC1667106Xy) this.a.getValue();
        if (interfaceC1667106Xy != null) {
            return interfaceC1667106Xy.LIZ(dataCenter);
        }
        return null;
    }

    @Override // X.InterfaceC1669606Yx
    public final InterfaceC1734406jz provideVSPlayerTipService(DataCenter dataCenter) {
        InterfaceC1667106Xy interfaceC1667106Xy = (InterfaceC1667106Xy) this.a.getValue();
        if (interfaceC1667106Xy != null) {
            return interfaceC1667106Xy.provideVSPlayerTipService(dataCenter);
        }
        return null;
    }

    @Override // X.InterfaceC1669606Yx
    public final C06YM provideVSPlayerViewControlService(DataCenter dataCenter) {
        InterfaceC1667106Xy interfaceC1667106Xy = (InterfaceC1667106Xy) this.a.getValue();
        if (interfaceC1667106Xy != null) {
            return interfaceC1667106Xy.provideVSPlayerViewControlService(dataCenter);
        }
        return null;
    }

    @Override // X.InterfaceC1669606Yx
    public final IReplayInnerProgressService provideVSProgressService(DataCenter dataCenter) {
        AnonymousClass0710 anonymousClass0710 = (AnonymousClass0710) this.b.getValue();
        if (anonymousClass0710 != null) {
            return anonymousClass0710.LIZ(dataCenter);
        }
        return null;
    }

    @Override // X.InterfaceC1669606Yx
    public final void releaseService(DataCenter dataCenter) {
        if (dataCenter == null) {
            return;
        }
        AnonymousClass0710 anonymousClass0710 = (AnonymousClass0710) this.b.getValue();
        if (anonymousClass0710 != null) {
            anonymousClass0710.releaseService(dataCenter);
        }
        InterfaceC1667106Xy interfaceC1667106Xy = (InterfaceC1667106Xy) this.a.getValue();
        if (interfaceC1667106Xy != null) {
            interfaceC1667106Xy.releaseService(dataCenter);
        }
    }
}
