package com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.roomtype.common;

import X.C1587380rIj;
import X.C1593350rSM;
import X.C1593450rSW;
import X.C1621630sBy;
import X.C1683206bj;
import X.C1802206uv;
import X.InterfaceC1593370rSO;
import X.InterfaceC1593430rSU;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.condition.base.ConditionConstant$ConditionType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CommonAudienceWidthAdjustStrategy implements InterfaceC1593370rSO {
    public static final CommonAudienceWidthAdjustStrategy LIZIZ = new CommonAudienceWidthAdjustStrategy();
    public static final int LIZJ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c97);
    public static final int LIZLLL = C1621630sBy.LIZJ(8.0f);
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(315));

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "CommonAudienceWidthAdjust";
    }

    public static int LJ() {
        return ((Number) LJ.getValue()).intValue();
    }

    @Override // X.InterfaceC1593370rSO
    public final C1593350rSM LIZIZ(InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
        ILivePlayerClient iLivePlayerClientPlayer;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        int iIntValue;
        boolean z;
        MutableLiveData<Integer> mutableLiveDataLIZLLL;
        Integer value;
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        if (!uiContext.isPortraitView()) {
            return new C1593350rSM(0, 0, 7);
        }
        int iLJ = LJ();
        if (roomStatus.f || roomStatus.LJJJLZIJ() || roomStatus.LJJJZ() || roomStatus.LJIJ() || roomStatus.LJIIJ() || roomStatus.LJJIII()) {
            int iLJJLIIIJILLIZJL = roomStatus.LJJLIIIJILLIZJL();
            if (VideoRoomPreApplyLinkUtils.INSTANCE.getAudienceTalkRoomCommentAreaMatchScreen()) {
                iLJ = LJ();
            } else if (iLJJLIIIJILLIZJL > 0) {
                iLJ = C1621630sBy.LIZJ(iLJJLIIIJILLIZJL * 1.0f);
            } else if (roomStatus.LJJIIZ()) {
                iLJ = LJ();
            } else {
                int iLIZJ = roomStatus.g;
                if (iLIZJ <= 0) {
                    iLIZJ = C1621630sBy.LIZJ(100.0f) + LJ();
                }
                if (roomStatus.u) {
                    iLIZJ = 0;
                }
                C1587380rIj c1587380rIj = C1587380rIj.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("adjust width by linkin view : ");
                sb.append(iLIZJ);
                c1587380rIj.LIZJ(StringBuilderCache.release(sb));
                iLJ = Math.max(iLJ, LIZLLL + iLIZJ);
            }
        }
        if (roomStatus.LJJIFFI()) {
            C1587380rIj.LIZ.LIZJ("adjust width by common cast");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(100.0f) + LJ());
        }
        if (roomStatus.LJIJJLI()) {
            C1587380rIj.LIZ.LIZJ("adjust width by banner");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(112.0f) + LJ());
        }
        if (roomStatus.LJIIL()) {
            C1587380rIj.LIZ.LIZJ("adjust width by anchor play video");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(129.0f) + LJ());
        }
        if (roomStatus.h) {
            C1587380rIj.LIZ.LIZJ("adjust width by shop shown");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(112.0f) + LJ());
            RxBus.LIZJ().LIZ(new C1683206bj(ConditionConstant$ConditionType.SHOW_CARD));
        }
        if (roomStatus.i) {
            C1587380rIj.LIZ.LIZJ("adjust width by ticket card shown");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(112.0f) + LJ());
            RxBus.LIZJ().LIZ(new C1683206bj(ConditionConstant$ConditionType.SHOW_CARD));
        }
        if (roomStatus.j) {
            C1587380rIj.LIZ.LIZJ("adjust width by activity interactive shown");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(130.0f) + LJ());
        }
        if (roomStatus.LJJLIIIIJ() > 0) {
            int iLJJLIIIIJ = roomStatus.LJJLIIIIJ() + LIZLLL + LJ();
            C1587380rIj.LIZ.LIZJ("adjust width by mini app : " + iLJJLIIIIJ);
            iLJ = Math.max(iLJ, iLJJLIIIIJ);
            RxBus.LIZJ().LIZ(new C1683206bj(ConditionConstant$ConditionType.SHOW_CARD));
        }
        if (roomStatus.LJJIJIIJIL() || roomStatus.LJJJJ()) {
            C1587380rIj.LIZ.LIZJ("adjust width by ktv");
            iLJ = Math.max(iLJ, roomStatus.LJJLI() + LIZLLL + LJ());
        }
        if (iLJ == LJ()) {
            C1587380rIj.LIZ.LIZJ("adjust width by follow move down");
            iLJ += C1621630sBy.LIZJ(48.0f);
        }
        if (roomStatus.l) {
            C1587380rIj.LIZ.LIZJ("adjust width by bottomRightCardShown");
            iLJ = Math.max(iLJ, LIZLLL + roomStatus.f6613m + LJ());
        }
        Integer numLIZ = C1802206uv.LIZ();
        if (numLIZ != null) {
            int iIntValue2 = numLIZ.intValue();
            C1587380rIj.LIZ.LIZJ("adjust width by handleAudioRoomShortVideoCase");
            iLJ = Math.max(iLJ, iIntValue2);
        }
        if (roomStatus.LJJJJIZL()) {
            C1587380rIj.LIZ.LIZJ("adjust width by payPerformTicketForTempWatch");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(112.0f) + LJ());
        }
        if (roomStatus.k) {
            C1587380rIj.LIZ.LIZJ("adjust width by bottomRightWelfareCard");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(112.0f) + LJ());
        }
        if (roomStatus.LJIILLIIL()) {
            C1587380rIj.LIZ.LIZJ("adjust width by bottomRightAppWidgetGuide");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(130.0f) + LJ());
        }
        if (roomStatus.LJIL()) {
            C1587380rIj.LIZ.LIZJ("adjust width by feedback card shown");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(112.0f) + LJ());
        }
        if (roomStatus.LJJJJI()) {
            C1587380rIj.LIZ.LIZJ("adjust width by paid share ticket card");
            iLJ = Math.max(iLJ, LIZLLL + C1621630sBy.LIZJ(112.0f) + LJ());
        }
        if (roomStatus.LJJJJLL()) {
            C1587380rIj.LIZ.LIZJ("adjust width by scoreboard");
            iLJ = Math.max(iLJ, LIZLLL + roomStatus.LJIIIZ() + LJ());
        }
        if (roomStatus.LJJIJ()) {
            C1587380rIj.LIZ.LIZJ("adjust width by group_container");
            iLJ = Math.max(iLJ, LIZLLL + roomStatus.LJI() + LJ());
        }
        if (roomStatus.p && roomStatus.LJJIL()) {
            iLJ = Math.max(iLJ, roomStatus.f6614t);
        }
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
        if (iLivePlatformPlayerCurRoomPlayer != null && (iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer.player()) != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClientPlayer.extraRenderController()) != null) {
            ILivePlayerExtraRenderController.EventHub eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL();
            if (eventHubLIZLLL != null && (mutableLiveDataLIZLLL = eventHubLIZLLL.LIZLLL()) != null && (value = mutableLiveDataLIZLLL.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            if (iLivePlayerExtraRenderControllerExtraRenderController != null) {
                PlayerExtraRenderInfo playerExtraRenderInfoLIZIZ = iLivePlayerExtraRenderControllerExtraRenderController.LIZIZ();
                if (playerExtraRenderInfoLIZIZ != null && playerExtraRenderInfoLIZIZ.LIZLLL()) {
                    z = true;
                } else {
                    z = false;
                    if (iLivePlayerExtraRenderControllerExtraRenderController != null) {
                    }
                }
                if (iLivePlayerExtraRenderControllerExtraRenderController.LJIJJ() && iIntValue != 0 && z) {
                    C1587380rIj.LIZ.LIZJ("adjust width by player extra render view");
                    iLJ = Math.max(iLJ, LIZLLL + iIntValue + LJ());
                }
            }
        }
        return C1593450rSW.LIZ(iLJ);
    }
}
