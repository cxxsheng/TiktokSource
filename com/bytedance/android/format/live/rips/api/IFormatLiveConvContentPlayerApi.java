package com.bytedance.android.format.live.rips.api;

import X.C2277641Dyh;
import com.bytedance.android.format.model.SingleSong;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes46.dex */
public interface IFormatLiveConvContentPlayerApi extends ExposeApi {
    void changeBGMVolPercentage(float f);

    void changeBGMVolume(float f);

    void dismissVolatileComponent();

    void mute();

    void setPlayBackground(C2277641Dyh c2277641Dyh);

    void setPlayMusic(SingleSong singleSong);

    void switchChapter(int i);

    void switchToFeed();

    void unMute();
}
