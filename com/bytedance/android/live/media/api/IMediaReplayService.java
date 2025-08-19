package com.bytedance.android.live.media.api;

import X.C04RV;
import X.C04RW;
import X.C04RZ;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes23.dex */
public interface IMediaReplayService extends IService {
    void checkReplay(long j, LifecycleOwner lifecycleOwner, C04RZ c04rz);

    int getCurrentTime();

    int getDuration();

    LiveWidget getVideoControlWidget(boolean z);

    boolean isPlaying();

    boolean isReplaySync(long j);

    boolean isShowGenerating();

    void pause();

    void play();

    void seekTo(long j);

    void setInteractionVisibility(View view, boolean z);

    boolean shouldStartReplay(Room room);

    void startReplay(ViewGroup viewGroup, float f, DataCenter dataCenter, C04RV c04rv, C04RW c04rw);

    void stopReplay();

    void updatePlaying(boolean z);

    void updateReplayState(long j, boolean z);
}
