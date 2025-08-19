package com.bytedance.android.live.player.api;

import X.C903530ZPw;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface ILivePlayerStatus {
    void callLog(String str);

    C903530ZPw context();

    Surface getActualPlayerSurface();

    long getAudioLostFocusTime();

    boolean getBufferFull();

    String getCurrentResolution();

    State getCurrentState();

    boolean getEnableBackgroundStop();

    JSONObject getFirstFrameBlockInfo();

    boolean getHasAudioFocus();

    boolean getHasFirstFrame();

    boolean getHasFirstFrameCacheForSurfaceView();

    String getLiveManagerHashCode();

    Object getLiveMode();

    String getLivePlayerState();

    LiveRequest getLiveRequest();

    Map<String, String> getLiveStreamBaseInfo();

    JSONObject getLiveStreamInfoForSlardarReport();

    long getMobileTrafficThreshold();

    long getPlayerStartPullStreamTime();

    String getPlayerState();

    Surface getPlayerSurface();

    String getPullStreamData();

    String getSessionId();

    boolean getShouldDestroy();

    JSONObject getStatsLog();

    String getStreamFormat();

    String getTTlivePlayerHashCode();

    Pair<Integer, Integer> getVideoSize();

    Surface getViewSurface();

    SurfaceTexture getViewSurfaceTexture();

    int getVoiceDB();

    String identifier();

    boolean isPlaying();

    boolean isPrePrepare();

    boolean isSupportResolutionSwitch(String str);

    boolean isTextureRender();

    boolean isVideoHorizontal();

    void logEnd();

    void setEnableBackgroundStop(boolean z);

    void setHasFirstFrameCacheForSurfaceView(boolean z);

    void setShouldDestroy(boolean z);

    void setVideoSize(Pair<Integer, Integer> pair);

    boolean supportHardwareBufferOutput();

    void updateIdentifier(String str);
}
