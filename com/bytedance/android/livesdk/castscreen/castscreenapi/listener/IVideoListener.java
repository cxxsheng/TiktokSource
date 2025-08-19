package com.bytedance.android.livesdk.castscreen.castscreenapi.listener;

/* loaded from: classes50.dex */
public interface IVideoListener {
    void onError(String str);

    void onLoading();

    void onPositionChange(long j, long j2);

    void onVideoComplete();

    void onVideoExit();

    void onVideoPause();

    void onVideoPlay(boolean z);
}
