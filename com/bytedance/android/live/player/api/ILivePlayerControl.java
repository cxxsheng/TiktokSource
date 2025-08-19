package com.bytedance.android.live.player.api;

import X.C906110ZZu;
import X.InterfaceC435260GvJ;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public interface ILivePlayerControl {
    void blur();

    boolean canShare();

    float curPlayerVolume();

    void disableShare();

    void disableVideoRender(boolean z);

    void dynamicOpenTextureRender();

    void enableRTMPauseUseStop(boolean z);

    void executeCommand(C906110ZZu c906110ZZu);

    boolean getStopBarrier();

    void handleControlMessage(String str, long j, long j2);

    boolean isMute();

    boolean isSharpenUsed();

    boolean isSrUsed();

    void mute();

    void mute(String str);

    void notifyEventForSharePlayer(Function1<? super LifecycleOwner, Unit> function1);

    void pause();

    void prePlaySwitchRes();

    boolean prePrepare(LiveRequest liveRequest);

    boolean release();

    void resetLastSwitchResolutionOperation();

    void resume();

    void seekBy(int i);

    void seekBy(int i, String str);

    void setDsharpen(boolean z);

    void setDsr(boolean z);

    void setEnablePtsRollback(boolean z);

    void setIsPrePlay(boolean z);

    void setLiveRoomState(boolean z);

    void setPlayerVolume(float f);

    void setPlayerVolumeWithAnim(float f);

    void setProcessAudioAddr(long j);

    void setPullControlMessageInfo(String str, Function1<? super Boolean, Unit> function1);

    void setStopBarrier(boolean z);

    void smoothSwitchResolution(String str, int i, boolean z);

    InterfaceC435260GvJ srControl();

    void stop();

    void stream(LiveRequest liveRequest, Function1<? super LifecycleOwner, Unit> function1);

    void switchResolution(String str);

    void switchResolution(String str, String str2, Map<String, String> map);

    void switchStreamData(String str);

    void switchStreamData(String str, Function1<? super LiveRequest, Unit> function1);

    void unblur();

    void unmute();

    void unmute(String str);

    void unmuteWithFade(boolean z, float f, float f2, int i, String str, boolean z2);

    void updateVideoStreamTransmissionStateIfPossible(boolean z);
}
