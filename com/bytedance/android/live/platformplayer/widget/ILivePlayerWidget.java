package com.bytedance.android.live.platformplayer.widget;

import X.C1120104Jo;
import X.C902140ZKn;
import com.bytedance.android.live.platformplayer.IPlayerWidgetContainerFragment;
import com.bytedance.android.live.platformplayer.event.LiveBackgroundVideoQualityEvent;
import com.bytedance.android.live.platformplayer.event.LiveSwitchVideoQualityEvent;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.eventbus.ChangeCameraStreamEvent;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import kotlin.jvm.functions.Function0;

/* loaded from: classes23.dex */
public interface ILivePlayerWidget extends IRoomLifecycleObserver {
    boolean FI();

    void LJJIII(LivePlayScope livePlayScope);

    void TP(boolean z);

    void cancelNetworkToast();

    void changeCameraStream(VSCameraInfo vSCameraInfo, boolean z);

    void changeCameraStreamWithAnim(VSCameraInfo vSCameraInfo, boolean z, boolean z2, boolean z3);

    void changeStream(ChangeCameraStreamEvent changeCameraStreamEvent);

    void ed();

    Function0<IPlayerWidgetContainerFragment> getGetFragment();

    boolean getHasPkFinish();

    boolean getInKtvVideoMode();

    boolean getInPkMode();

    SeiCallback getInteractionFragment();

    ILivePlayerPosition getPlayerPosition();

    AbsLivePlayerView getPlayerView();

    IInteractPreloadManager getPreloadManager();

    Function0<IRoomEngine> getRoomEngine();

    void hideBackground(String str, boolean z);

    boolean isCustomizeAudioRoom();

    boolean isInteracting();

    boolean isNestedOutside();

    void onPrepare(C1120104Jo c1120104Jo);

    void onScrollStateChange(boolean z);

    void pauseStream(String str);

    void resetFirstSeiRecord();

    void resetSizeAndPositionFromPkMode();

    void resizeVideoView(int i, String str);

    void resumeStream(boolean z);

    void setCustomizeAudioRoom(boolean z);

    void setFirstSei(String str);

    void setGetFragment(Function0<? extends IPlayerWidgetContainerFragment> function0);

    void setHasPkFinish(boolean z);

    void setInKtvVideoMode(boolean z);

    void setInPkMode(boolean z);

    void setInteracting(boolean z);

    void setInteractionFragment(SeiCallback seiCallback);

    void setNestedOutside(boolean z);

    void setPlayerView(AbsLivePlayerView absLivePlayerView);

    void setPreloadManager(IInteractPreloadManager iInteractPreloadManager);

    void setPreviewPlayerPosition(ILivePlayerPosition iLivePlayerPosition);

    void setRoomEngine(Function0<? extends IRoomEngine> function0);

    void showBackground(String str);

    void showChangeResolutionAnim();

    void stopRoomWithoutReleasePlayer();

    void switchQuality(C902140ZKn c902140ZKn);

    void switchQuality(LiveBackgroundVideoQualityEvent liveBackgroundVideoQualityEvent);

    void switchQuality(LiveSwitchVideoQualityEvent liveSwitchVideoQualityEvent);

    void updatePlayerView(AbsLivePlayerView absLivePlayerView, String str);

    void wK(boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ void resumeStream$default(ILivePlayerWidget iLivePlayerWidget, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                iLivePlayerWidget.resumeStream(z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeStream");
        }
    }
}
