package X;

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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593700rSv implements InterfaceC1593360rSN {
    public static final C1593700rSv LIZIZ = new C1593700rSv();
    public static final float LIZJ = C1621630sBy.LIZIZ(64.0f);
    public static final C1592730rRM LIZLLL = C1592730rRM.LJ;

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "PadCommonAudienceHeightAdjust";
    }

    @Override // X.InterfaceC1593360rSN
    public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
        boolean z;
        int iLJIJJLI;
        ILivePlayerClient iLivePlayerClientPlayer;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtDl1;
        IInteractService iInteractService;
        ILivePlayerClient iLivePlayerClientPlayer2;
        int screenHeight;
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        if (!roomStatus.LJIIJJI() && PublicScreenABHelper.LJII().LIZ) {
            C1593310rSI c1593310rSILIZLLL = CommentLpHelper.LIZLLL(i2, uiContext, roomStatus);
            if (c1593310rSILIZLLL != null) {
                return c1593310rSILIZLLL;
            }
        } else {
            int screenHeight2 = (int) (ScreenUtils.getScreenHeight() * 0.28f);
            LivePlatformPlayerManager livePlatformPlayerManager = LivePlatformPlayerManager.INSTANCE;
            ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = livePlatformPlayerManager.curRoomPlayer();
            if (iLivePlatformPlayerCurRoomPlayer != null && (iLivePlayerClientPlayer2 = iLivePlatformPlayerCurRoomPlayer.player()) != null && (iLivePlayerClientPlayer2.gameExtraRenderController().isEnable() || iLivePlayerClientPlayer2.extraRenderController().isEnable())) {
                z = true;
            } else {
                z = false;
            }
            if (C1593850rTA.LIZ.getValue().booleanValue() && C1593810rT6.LIZ(uiContext) && !z && (!C1593860rTB.LIZ.getValue().booleanValue() || (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || iInteractService.getCurrentScene() != 1)) {
                int interactLayerHeight = ((uiContext.getInteractLayerHeight() - uiContext.getVideoBottom()) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd2)) - i2;
                C1593530rSe.A.getClass();
                C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                if (c1593530rSeLIZ != null && (interfaceC1162204ZtDl1 = c1593530rSeLIZ.dl1()) != null) {
                    interfaceC1162204ZtDl1.setValue(new C1598090ra0(interactLayerHeight - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd4), 2));
                }
                ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer2 = livePlatformPlayerManager.curRoomPlayer();
                if (iLivePlatformPlayerCurRoomPlayer2 != null && (iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer2.player()) != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClientPlayer.extraRenderController()) != null) {
                    iLJIJJLI = iLivePlayerExtraRenderControllerExtraRenderController.LJIJJLI();
                } else {
                    iLJIJJLI = 0;
                }
                return new C1593310rSI(Math.max(interactLayerHeight - iLJIJJLI, screenHeight2), 0, 14);
            }
        }
        if (C1593460rSX.LIZ(roomStatus, uiContext)) {
            screenHeight = C1593460rSX.LIZJ(i2, uiContext, roomStatus, LIZLLL);
        } else {
            screenHeight = (int) (ScreenUtils.getScreenHeight() * 0.28f);
        }
        return new C1593310rSI(screenHeight, (int) LIZJ, 12);
    }
}
