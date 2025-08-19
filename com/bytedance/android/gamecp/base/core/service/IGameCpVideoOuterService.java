package com.bytedance.android.gamecp.base.core.service;

import X.C0PEI;

/* loaded from: classes35.dex */
public interface IGameCpVideoOuterService extends C0PEI {
    OnGameDetailPageHeightChangeListener getGameDetailPageHeightChangeListener();

    Object getVideoItemParams();

    void setGameDetailPageHeightChangeListener(OnGameDetailPageHeightChangeListener onGameDetailPageHeightChangeListener);

    void setVideoItemParams(String str, Object obj);
}
