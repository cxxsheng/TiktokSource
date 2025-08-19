package com.bytedance.android.ec.host.api.player;

/* loaded from: classes53.dex */
public interface IVideoPlayStateUpdateService {
    void addListener(IVideoPlayStateUpdateListener iVideoPlayStateUpdateListener);

    void removeListener(IVideoPlayStateUpdateListener iVideoPlayStateUpdateListener);

    void updateVideoPlayState(ECVideoPlayState eCVideoPlayState);
}
