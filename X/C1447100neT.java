package X;

import com.bytedance.android.live.broadcast.minigame.MiniGameStartLiveViewModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.minigame.CanStartLiveStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0neT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447100neT extends AbstractC1446310ndC {
    public MiniGameStartLiveViewModel LIZ;

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL chain) {
        InterfaceC1162204Zt<CanStartLiveStatus> interfaceC1162204ZtBl1;
        InterfaceC1162204Zt<CanStartLiveStatus> interfaceC1162204ZtBl12;
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            MiniGameStartLiveViewModel miniGameStartLiveViewModel = this.LIZ;
            if (miniGameStartLiveViewModel != null && (interfaceC1162204ZtBl12 = miniGameStartLiveViewModel.bl1()) != null) {
                interfaceC1162204ZtBl12.setValue(CanStartLiveStatus.USER_NOT_LOGIN);
                return;
            }
            return;
        }
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().childrenManagerForbidCreateLiveRoom()) {
            MiniGameStartLiveViewModel miniGameStartLiveViewModel2 = this.LIZ;
            if (miniGameStartLiveViewModel2 != null && (interfaceC1162204ZtBl1 = miniGameStartLiveViewModel2.bl1()) != null) {
                interfaceC1162204ZtBl1.setValue(CanStartLiveStatus.USER_IS_CHILDREN);
                return;
            }
            return;
        }
        chain.process();
    }
}
