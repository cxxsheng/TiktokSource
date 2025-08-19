package com.bytedance.android.live.platformplayer.extrarender;

import X.AbstractC904960ZVj;
import X.C04YG;
import X.C0ZOB;
import X.C0ZQN;
import X.InterfaceC1702406ep;
import Y.AObjectS160S0100000_22;
import com.bytedance.android.live.platformplayer.depend.ILivePlatformPlayerRoomDepend;
import com.bytedance.android.live.platformplayer.extrarender.PlayerExtraRenderObserver;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayerExtraRenderObserver {
    public final AbstractC904960ZVj LIZ;
    public final AObjectS160S0100000_22 LIZIZ;
    public final AObjectS160S0100000_22 LIZJ;
    public final AObjectS160S0100000_22 LIZLLL;
    public final C0ZOB LJ;
    public final Lazy LJFF;

    public final void LIZ() {
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        ILivePlayerClient playerClient = RoomBaseSessionExtKt.getPlayerClient(this.LIZ);
        if (playerClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = playerClient.extraRenderController()) != null) {
            iLivePlayerExtraRenderControllerExtraRenderController.LJJ("register extra render event observer", false);
            if (iLivePlayerExtraRenderControllerExtraRenderController.LJIJJ()) {
                iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL().LIZLLL().observeForever(this.LIZIZ);
                iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL().LIZIZ().observeForever(this.LIZLLL);
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ.LJI, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
                    interfaceC1702406epLJIIL.LIZ(new ALambdaS495S0200000_22(iLivePlayerExtraRenderControllerExtraRenderController, this, 21));
                }
                iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL().LJ().observeForever(this.LIZJ);
            }
            iLivePlayerExtraRenderControllerExtraRenderController.LJIILLIIL(this.LJ);
        }
    }

    public final void LIZIZ() {
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        ILivePlayerClient playerClient = RoomBaseSessionExtKt.getPlayerClient(this.LIZ);
        if (playerClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = playerClient.extraRenderController()) != null) {
            if (iLivePlayerExtraRenderControllerExtraRenderController.LJIJJ()) {
                iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL().LIZLLL().removeObserver(this.LIZIZ);
                iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL().LIZIZ().removeObserver(this.LIZLLL);
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ.LJI, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
                    interfaceC1702406epLJIIL.LIZ(new ALambdaS495S0200000_22(iLivePlayerExtraRenderControllerExtraRenderController, this, 22));
                }
                iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL().LJ().removeObserver(this.LIZJ);
            }
            iLivePlayerExtraRenderControllerExtraRenderController.LJIILLIIL(null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ZOB] */
    public PlayerExtraRenderObserver(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ = session;
        this.LIZIZ = new AObjectS160S0100000_22(this, 7);
        this.LIZJ = new AObjectS160S0100000_22(this, 6);
        this.LIZLLL = new AObjectS160S0100000_22(this, 8);
        this.LJ = new C0ZQN() { // from class: X.0ZOB
            @Override // X.C0ZQN
            public final boolean LIZ() {
                if (this.LIZ.LIZ.LIZ.getResources().getConfiguration().orientation == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C0ZQN
            public final boolean LIZIZ() {
                ILiveByteCastService.Companion companion = ILiveByteCastService.LLLLII;
                companion.getClass();
                ILiveByteCastService value = ILiveByteCastService.Companion.LIZJ.getValue(companion, ILiveByteCastService.Companion.LIZIZ[0]);
                if (value == null || !value.isCasting()) {
                    return false;
                }
                return true;
            }

            @Override // X.C0ZQN
            public final int statusBarHeight() {
                InterfaceC1702506eq interfaceC1702506eq;
                ILivePlatformPlayerRoomDepend iLivePlatformPlayerRoomDepend;
                PlayerExtraRenderObserver playerExtraRenderObserver = this.LIZ;
                playerExtraRenderObserver.getClass();
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, playerExtraRenderObserver.LIZ.LJI, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.m8.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[293])) != null && (iLivePlatformPlayerRoomDepend = (ILivePlatformPlayerRoomDepend) interfaceC1702506eq.getValue()) != null) {
                    return iLivePlatformPlayerRoomDepend.statusBarHeight();
                }
                return 0;
            }
        };
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 282));
    }
}
