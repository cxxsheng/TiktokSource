package com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame;

/* loaded from: classes49.dex */
public interface ILiveCloudGameStatusListener {
    void onGameClose(LiveCloudGameCloseReason liveCloudGameCloseReason);

    void onGameHide();

    void onGameOpenFail(LiveCloudGameCloseReason liveCloudGameCloseReason);

    void onGameOpenSuc();

    void onGameShow();
}
