package com.bytedance.android.livesdk.ktvimpl.base.controlnode;

import X.C0C3I;
import X.C0CBI;
import X.C0PRG;
import X.C0PS0;
import X.C0PWP;
import X.C268710AYg;
import X.C269790Ab0;
import X.C269920AbD;
import X.C270760AcZ;
import X.C313870CBy;
import X.C648360POl;
import X.C648950PQs;
import X.C652360Pbb;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC314030CCo;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.KtvCommonModel;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS36S0210000_5;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CutMusicControlNode extends C652360Pbb {
    @Override // X.C652360Pbb
    public final void LJIIIIZZ() {
        boolean z;
        InterfaceC314030CCo interfaceC314030CCoLIZ;
        C0CBI c0cbiRtcManger;
        InterfaceC314030CCo interfaceC314030CCoLIZ2;
        C0CBI c0cbiRtcManger2;
        boolean zX = true;
        if (KtvUtilsKt.LJII()) {
            Lazy lazy = KtvSettingHelper.LIZ;
            z = true;
        } else {
            z = false;
        }
        C0C3I audioTalkService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService();
        if (z) {
            if (InterfaceC314030CCo.LJIIIZ == null || (interfaceC314030CCoLIZ2 = C313870CBy.LIZ()) == null || (c0cbiRtcManger2 = interfaceC314030CCoLIZ2.rtcManger()) == null || !c0cbiRtcManger2.LJJIL()) {
                zX = false;
            }
        } else {
            zX = audioTalkService.X();
        }
        if (!C270760AcZ.LJIIIIZZ() && zX && this.LJIIIIZZ) {
            if (z) {
                if (InterfaceC314030CCo.LJIIIZ != null && (interfaceC314030CCoLIZ = C313870CBy.LIZ()) != null && (c0cbiRtcManger = interfaceC314030CCoLIZ.rtcManger()) != null) {
                    c0cbiRtcManger.LJJJJLL("singer cut music", false);
                }
            } else {
                audioTalkService.LJIIL(false);
            }
            this.LJIIIIZZ = false;
        }
    }

    public /* synthetic */ CutMusicControlNode(MusicPanel musicPanel) {
        this(musicPanel, true, ModeType.KTV_MODE);
    }

    public static C0PS0 LJIIIZ(CutMusicControlNode cutMusicControlNode) {
        KtvContext.L1.getClass();
        boolean zGl1 = C0PWP.LJI().Gl1();
        cutMusicControlNode.getClass();
        if (zGl1) {
            int i = C648950PQs.g;
            return C269920AbD.LIZ();
        }
        int i2 = C648360POl.g;
        return C269790Ab0.LIZ();
    }

    public static boolean LJIIJ(KtvMusic ktvMusic) {
        String idString;
        OrderInfo orderInfoLJJ;
        InteractiveSongUserInfo interactiveSongUserInfo;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        if (ktvMusic == null || (orderInfoLJJ = ktvMusic.LJJ()) == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            idString = "";
        }
        return Intrinsics.areEqual(currentUserIdStr, idString);
    }

    @Override // X.C652360Pbb
    public final void LJII(MusicPanel musicPanel) {
        boolean zLJIL;
        long id;
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        MusicPanel musicPanelCl1;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        if (this.LJII == null) {
            LJFF(musicPanel);
            return;
        }
        C0PRG.LJJIJIIJI(musicPanel.getMusic().LJIILIIL(), "start_cut");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0PS0 c0ps0LJIIIZ = LJIIIZ(this);
        if (c0ps0LJIIIZ != null && (musicPanelCl1 = c0ps0LJIIIZ.cl1()) != null) {
            zLJIL = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIL(musicPanelCl1, musicPanel);
        } else {
            zLJIL = false;
        }
        KtvCommonModel ktvCommonModel = C268710AYg.LIZ;
        InterfaceC1591810rPs interfaceC1591810rPs = this.LJII;
        long id2 = 0;
        if (interfaceC1591810rPs != null && (room2 = interfaceC1591810rPs.getRoom()) != null && (value2 = room2.getValue()) != null) {
            id = value2.getId();
        } else {
            id = 0;
        }
        InterfaceC1591810rPs interfaceC1591810rPs2 = this.LJII;
        if (interfaceC1591810rPs2 != null && (room = interfaceC1591810rPs2.getRoom()) != null && (value = room.getValue()) != null) {
            id2 = value.getId();
        }
        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
        OrderInfo orderInfoLJJ = musicPanel.getMusic().LJJ();
        if (orderInfoLJJ == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            idString = "";
        }
        Disposable disposableLJIIIZ = ktvCommonModel.LJIIIZ(jCurrentTimeMillis, id, id2, jLJIILIIL, idString, false, musicPanel.getMusic().LJJIIJZLJL(), com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIIIIZZ(musicPanel), new ALambdaS36S0210000_5(musicPanel, this, zLJIL, 1), new ALambdaS478S0200000_5(musicPanel, this, 20));
        if (disposableLJIIIZ != null) {
            RxUtilKt.LIZIZ(disposableLJIIIZ, this.LIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0140  */
    @Override // X.C652360Pbb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.android.livesdk.message.model.MusicPanel r21) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.controlnode.CutMusicControlNode.LJ(com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutMusicControlNode(MusicPanel musicPanel, boolean z, ModeType modeType) {
        super(musicPanel, z, modeType);
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(modeType, "modeType");
    }
}
