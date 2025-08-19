package com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.roomtype.gamelive;

import X.C061G;
import X.C1480730oWi;
import X.C1563605xX;
import X.C1592720rRL;
import X.C1593310rSI;
import X.C1593380rSP;
import X.C1593460rSX;
import X.C1593530rSe;
import X.C1593810rT6;
import X.C1593850rTA;
import X.C1593860rTB;
import X.C1598090ra0;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1593360rSN;
import X.InterfaceC1593430rSU;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.interactivity.common.adjuster.logical.CommentLpHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PadGameAudienceHeightPublicScreenAdjustStrategy implements InterfaceC1593360rSN {
    public static final PadGameAudienceHeightPublicScreenAdjustStrategy LIZIZ = new PadGameAudienceHeightPublicScreenAdjustStrategy();
    public static final int LIZJ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b9e);
    public static final int LIZLLL = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070ba5);
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(317));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(316));
    public static final C1592720rRL LJI = C1592720rRL.LJ;

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "PadGameAudienceHeightPublicScreenAdjustStrategy";
    }

    @Override // X.InterfaceC1593360rSN
    public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
        boolean z;
        int iLJIJJLI;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtDl1;
        ILivePlayerClient iLivePlayerClientPlayer;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtDl12;
        IInteractService iInteractService;
        ILivePlayerClient iLivePlayerClientPlayer2;
        int screenHeight;
        C1593310rSI c1593310rSILIZLLL;
        ILivePlayerClient iLivePlayerClientPlayer3;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController2;
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        boolean z2 = true;
        if (PublicScreenABHelper.LJII().LIZ && (c1593310rSILIZLLL = CommentLpHelper.LIZLLL(i2, uiContext, roomStatus)) != null) {
            ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
            if (iLivePlatformPlayerCurRoomPlayer != null && (iLivePlayerClientPlayer3 = iLivePlatformPlayerCurRoomPlayer.player()) != null && (iLivePlayerExtraRenderControllerExtraRenderController2 = iLivePlayerClientPlayer3.extraRenderController()) != null) {
                Integer numValueOf = Integer.valueOf(iLivePlayerExtraRenderControllerExtraRenderController2.LJIJJLI());
                if (numValueOf.intValue() != 0) {
                    return new C1593310rSI(c1593310rSILIZLLL.LIZ - numValueOf.intValue(), 0, 14);
                }
            }
            return c1593310rSILIZLLL;
        }
        if (uiContext.getVideoBottom() < C1563605xX.LIZ) {
            if (C1593460rSX.LIZ(roomStatus, uiContext)) {
                screenHeight = C1593460rSX.LIZJ(i2, uiContext, roomStatus, LJI);
            } else {
                screenHeight = (int) (ScreenUtils.getScreenHeight() * 0.28f);
            }
            return new C1593310rSI(screenHeight, 0, 14);
        }
        if (uiContext.getInteractLayerHeight() == 0) {
            return new C1593310rSI(0, 0, 15);
        }
        int videoBottom = ((int) (((((r1 - uiContext.getVideoBottom()) - ((Number) LJ.getValue()).intValue()) - (LIZJ * 0.5d)) - LIZLLL) - ((Number) LJFF.getValue()).intValue())) - i2;
        int iLIZ = C1480730oWi.LIZ();
        LivePlatformPlayerManager livePlatformPlayerManager = LivePlatformPlayerManager.INSTANCE;
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer2 = livePlatformPlayerManager.curRoomPlayer();
        if (iLivePlatformPlayerCurRoomPlayer2 != null && (iLivePlayerClientPlayer2 = iLivePlatformPlayerCurRoomPlayer2.player()) != null && (iLivePlayerClientPlayer2.extraRenderController().isEnable() || iLivePlayerClientPlayer2.gameExtraRenderController().isEnable())) {
            z = true;
        } else {
            z = false;
        }
        if (!C1593850rTA.LIZ.getValue().booleanValue() || !C1593810rT6.LIZ(uiContext) || z || (C1593860rTB.LIZ.getValue().booleanValue() && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && iInteractService.getCurrentScene() == 1)) {
            z2 = false;
        } else {
            videoBottom = ((uiContext.getInteractLayerHeight() - uiContext.getVideoBottom()) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd2)) - i2;
            if (!C1593460rSX.LIZIZ()) {
                C1593530rSe.A.getClass();
                C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                if (c1593530rSeLIZ != null && (interfaceC1162204ZtDl12 = c1593530rSeLIZ.dl1()) != null) {
                    interfaceC1162204ZtDl12.setValue(new C1598090ra0(videoBottom - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd4), 2));
                }
            }
        }
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer3 = livePlatformPlayerManager.curRoomPlayer();
        if (iLivePlatformPlayerCurRoomPlayer3 != null && (iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer3.player()) != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClientPlayer.extraRenderController()) != null) {
            iLJIJJLI = iLivePlayerExtraRenderControllerExtraRenderController.LJIJJLI();
        } else {
            iLJIJJLI = 0;
        }
        int iMax = Math.max(videoBottom - iLJIJJLI, iLIZ);
        if (z2 && C1593380rSP.LIZ.getValue().LIZIZ) {
            C1593530rSe.A.getClass();
            C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
            if (c1593530rSeLIZ2 != null && (interfaceC1162204ZtDl1 = c1593530rSeLIZ2.dl1()) != null) {
                interfaceC1162204ZtDl1.setValue(new C1598090ra0(iMax - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd4), 2));
            }
        }
        return new C1593310rSI(iMax, 0, 14);
    }
}
