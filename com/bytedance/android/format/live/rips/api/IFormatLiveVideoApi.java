package com.bytedance.android.format.live.rips.api;

import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes46.dex */
public interface IFormatLiveVideoApi extends ExposeApi {
    String getCurrentPlayerKey();

    boolean isSwitched();

    void mute();

    void onPause();

    void unMute();
}
