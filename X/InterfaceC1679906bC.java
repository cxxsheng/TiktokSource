package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.Observable;
import java.util.List;

/* renamed from: X.06bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1679906bC {
    List<EpisodeGroup> getAllEpisodeList();

    NextLiveData<List<EpisodeGroup>> getMoreReplayList();

    Observable<List<EpisodeGroup>> getPlayList();

    boolean hasMoreData();

    boolean isLoadingMore();

    Episode nextReplayItem();

    void onStartRoom(Episode episode, Context context, ReplayDataContext replayDataContext, C071I c071i);

    void playNext(boolean z);

    void refreshItem(Episode episode);

    void refreshReplayList();

    void registerReplayListListener(InterfaceC18373071k interfaceC18373071k, boolean z);

    void registerReplaySwitchListener(InterfaceC18375071m interfaceC18375071m, boolean z);

    void release();

    void switchPlayVideo(Episode episode);

    void tryLoadingMoreReplay(Episode episode);

    void unregisterReplayListListener(InterfaceC18373071k interfaceC18373071k);

    void unregisterReplaySwitchListener(InterfaceC18375071m interfaceC18375071m);
}
