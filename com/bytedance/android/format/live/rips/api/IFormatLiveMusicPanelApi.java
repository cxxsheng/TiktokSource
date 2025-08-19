package com.bytedance.android.format.live.rips.api;

import com.bytedance.android.format.model.SingleSong;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes46.dex */
public interface IFormatLiveMusicPanelApi extends ExposeApi {
    void changeVolume(float f);

    void closeMusicPanel();

    SingleSong getCurSelectMusic();

    void openMusicPanel();

    void selectMusic(SingleSong singleSong);
}
