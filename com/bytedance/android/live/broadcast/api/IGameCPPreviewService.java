package com.bytedance.android.live.broadcast.api;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* loaded from: classes25.dex */
public interface IGameCPPreviewService {
    Long getCategoryId();

    LiveMode getPreviewLiveMode();

    void setGameDetailCameraOperation(boolean z);
}
