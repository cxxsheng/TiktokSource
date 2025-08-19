package X;

import com.bytedance.android.live.commonui.VS_PRIVILEGE;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.paid.PrivilegeClarityEventHub;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;

/* renamed from: X.072p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18404072p extends AbstractC1711206gF {
    public final boolean LJIILLIIL() {
        if (LJI() && LJ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIILL(DataCenter dataCenter) {
        IMainEpisode iMainEpisodeLIZ;
        InterfaceC1702406ep<InterfaceC1739106kk> interfaceC1702406epGl1;
        InterfaceC1739106kk value;
        PrivilegeClarityEventHub eventHub;
        NextLiveData<PrivilegeClarityEventHub.State> nextLiveData;
        PrivilegeClarityEventHub.State value2;
        InterfaceC1819206xf interfaceC1819206xfLIZJ;
        C1819006xd c1819006xdLIZ;
        IMainEpisode iMainEpisodeLIZ2;
        ReplayPaidInfo replayPaidInfo;
        Episode episodeLIZ;
        IMainEpisode iMainEpisode = null;
        if (dataCenter != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null) {
            iMainEpisode = (IMainEpisode) episodeLIZ.castToOrNull(IMainEpisode.class);
        }
        if (LJI() && LJIIIZ() && iMainEpisode != null && (replayPaidInfo = iMainEpisode.getReplayPaidInfo()) != null && replayPaidInfo.getPaidType() == 3) {
            return false;
        }
        if (LJI() && LJIIIZ() && (c1819006xdLIZ = C06JH.LIZ()) != null && (iMainEpisodeLIZ2 = c1819006xdLIZ.LIZ()) != null && iMainEpisodeLIZ2.isPrivilegeCameraReplay()) {
            return false;
        }
        InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ2 != null && interfaceC1819206xfLIZJ2.LJJII(dataCenter, Boolean.FALSE) && (interfaceC1819206xfLIZJ = C1704906fE.LIZJ()) != null && interfaceC1819206xfLIZJ.LJJIIJ(dataCenter, PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY)) {
            if (LJI() && LJIIIZ()) {
                return false;
            }
            return VS_PRIVILEGE.INSTANCE.getValue().LIZ();
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epGl1 = replayDataContextLIZIZ.gl1()) != null && (value = interfaceC1702406epGl1.getValue()) != null && (eventHub = value.getEventHub()) != null && (nextLiveData = eventHub.LIZ) != null && (value2 = nextLiveData.getValue()) != null && value2.showPlayerCard()) {
            if (LJI() && LJIIIZ()) {
                return false;
            }
            return VS_PRIVILEGE.INSTANCE.getValue().LIZ();
        }
        C1819006xd c1819006xdLIZ2 = C06JH.LIZ();
        if (c1819006xdLIZ2 != null && (iMainEpisodeLIZ = c1819006xdLIZ2.LIZ()) != null && iMainEpisodeLIZ.isPaidReplay()) {
            return true;
        }
        return false;
    }
}
