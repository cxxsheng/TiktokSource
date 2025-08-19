package X;

import android.widget.FrameLayout;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayVideoPlayerHelper;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.ReplayVideoPlayerView;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06mf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1751006mf implements IReplayExternalVideoService, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService
    public final ReplayVideoPlayerView getVideoPlayerView() {
        return new ReplayVideoPlayerView();
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService
    public final ReplayVideoPlayerHelper LIZ(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return new ReplayVideoPlayerHelper(container);
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService
    public final Observable<List<EpisodeGroup>> getPlayList(DataCenter dataCenter) {
        InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(dataCenter);
        if (interfaceC1679906bCLIZ != null) {
            return interfaceC1679906bCLIZ.getPlayList();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService
    public final Object provideVSPlayTipsContext(DataCenter dataCenter) {
        InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService = C1704906fE.LJ().provideVSPlayerTipService(dataCenter);
        if (interfaceC1734406jzProvideVSPlayerTipService != null) {
            return interfaceC1734406jzProvideVSPlayerTipService.provideVSPlayTipsContext();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService
    public final void refreshItem(DataCenter dataCenter, Episode episode) {
        InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(dataCenter);
        if (interfaceC1679906bCLIZ != null) {
            interfaceC1679906bCLIZ.refreshItem(episode);
        }
    }
}
