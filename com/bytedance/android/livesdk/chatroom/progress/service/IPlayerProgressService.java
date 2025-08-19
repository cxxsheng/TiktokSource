package com.bytedance.android.livesdk.chatroom.progress.service;

import X.C1718006hL;
import X.InterfaceC1716506h6;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeOnlyTaSegmentScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeOnlyTaSegments;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.Unit;
import kotlin.reflect.KFunction;

/* loaded from: classes34.dex */
public interface IPlayerProgressService {
    void addProgressChangeListener(InterfaceC1716506h6 interfaceC1716506h6);

    Long getCurrentDisplayTimeInContext();

    Long getCurrentTimeInContext();

    boolean getHighLightDisplayStatus();

    boolean getOnlyTaDisplayStatus();

    Long getTotalTimeInContext();

    void handleProgressListener(KFunction<Unit> kFunction);

    <T> void handleProgressListener2(KFunction<Unit> kFunction, T t2);

    <T, R> void handleProgressListener3(KFunction<Unit> kFunction, T t2, R r);

    void hideThumbProcessView();

    boolean isAtLatest();

    void onProgressGestureEndTouch();

    void onProgressGestureStartTouch();

    void onProgressGestureTracking(long j, long j2);

    void pause();

    C1718006hL provideContext(DataCenter dataCenter);

    void removeHighLightList();

    void removeOnlyTaSegment();

    void removeProgressChangeListener(InterfaceC1716506h6 interfaceC1716506h6);

    void resume();

    void seekTo(long j);

    void seekToFirstHighLight();

    void seekToFirstOnlyTaSegment();

    void seekToHighLight(Context context, EpisodeHighLight episodeHighLight);

    boolean seekToNearestOnlyTaSegment();

    boolean seekToNextOnlyTaSegment(Long l);

    void seekToOnlyTaByScope(Context context, EpisodeOnlyTaSegmentScope episodeOnlyTaSegmentScope);

    void seekToRandomHighLight();

    IQuality seekWithForceResolution();

    void setAtLatest(boolean z);

    void setHighLightList(List<? extends EpisodeHighLight> list);

    void setOnlyTaSegment(EpisodeOnlyTaSegments episodeOnlyTaSegments);

    void setThumbProcessViewEnable(boolean z);

    void showThumbProcessViewDelay(long j);

    void updateHighLightTotalTime();
}
