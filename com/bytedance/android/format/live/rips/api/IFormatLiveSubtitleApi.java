package com.bytedance.android.format.live.rips.api;

import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes46.dex */
public interface IFormatLiveSubtitleApi extends ExposeApi {
    void pause();

    void resume();

    void updateSubtitle(String str);
}
