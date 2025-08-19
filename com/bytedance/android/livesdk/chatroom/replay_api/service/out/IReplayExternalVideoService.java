package com.bytedance.android.livesdk.chatroom.replay_api.service.out;

import android.widget.FrameLayout;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayVideoPlayerHelper;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.ReplayVideoPlayerView;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes34.dex */
public interface IReplayExternalVideoService {
    ReplayVideoPlayerHelper LIZ(FrameLayout frameLayout);

    Observable<List<EpisodeGroup>> getPlayList(DataCenter dataCenter);

    ReplayVideoPlayerView getVideoPlayerView();

    Object provideVSPlayTipsContext(DataCenter dataCenter);

    void refreshItem(DataCenter dataCenter, Episode episode);
}
