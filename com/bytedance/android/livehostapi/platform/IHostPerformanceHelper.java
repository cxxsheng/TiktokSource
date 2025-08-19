package com.bytedance.android.livehostapi.platform;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: classes52.dex */
public interface IHostPerformanceHelper extends IService {
    void closeAnimDelay();

    void closePeriodAnimDelay(long j);

    void doSetExtraGraphicBuffer(Context context, int i);

    void dropFrameByKita(int i, Activity activity);

    Map<String, String> getHostSettings();

    void onEnterFullScreenClean();

    void onEnterPlay();

    void onEnterRoom(Map<String, Object> map);

    void onExitPlay();

    void onLeaveFullScreenClean();

    void onLeaveRoom();

    Boolean onLevelChange(String str, int i);

    void onLiveCommonPerformanceDataUpdate();

    void onLiveDegrade(int i);

    void onLiveFpsPerformanceDataUpdate();

    void openAnimDelay();

    void releaseVideoPlayer();

    void setProperty(String str, Map<String, Object> map);
}
