package com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner;

import X.C1718006hL;
import X.InterfaceC1716706h8;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.Unit;
import kotlin.reflect.KFunction;

/* loaded from: classes34.dex */
public interface IReplayInnerProgressService {
    void addProgressChangeListener(InterfaceC1716706h8 interfaceC1716706h8);

    Long getCurrentDisplayTimeInContext();

    Long getCurrentTimeInContext();

    Long getTotalTimeInContext();

    void handleProgressListener(KFunction<Unit> kFunction);

    <T> void handleProgressListener2(KFunction<Unit> kFunction, T t2);

    <T, R> void handleProgressListener3(KFunction<Unit> kFunction, T t2, R r);

    <T, R, E> void handleProgressListener3(KFunction<Unit> kFunction, T t2, R r, E e);

    void hideThumbProcessView();

    boolean isScheduleCloseDialogShowing();

    void onProgressGestureEndTouch();

    void onProgressGestureStartTouch();

    void onProgressGestureTracking(long j, long j2);

    void pause();

    C1718006hL provideContext(DataCenter dataCenter);

    void removeProgressChangeListener(InterfaceC1716706h8 interfaceC1716706h8);

    void resume();

    void seekTo(long j);

    void setAtLatest(boolean z);

    void setHighLightList(List<? extends EpisodeHighLight> list);

    void setThumbProcessViewEnable(boolean z);

    void showThumbProcessViewDelay(long j);
}
