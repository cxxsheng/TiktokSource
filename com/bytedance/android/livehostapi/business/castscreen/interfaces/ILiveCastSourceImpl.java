package com.bytedance.android.livehostapi.business.castscreen.interfaces;

import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastDanmakuSetting;

/* loaded from: classes34.dex */
public interface ILiveCastSourceImpl {
    void addVolume(int i);

    void pause();

    void resume();

    void seekTo(long j, boolean z);

    void subVolume(int i);

    void updateDanmakuSetting(LiveCastDanmakuSetting liveCastDanmakuSetting);
}
