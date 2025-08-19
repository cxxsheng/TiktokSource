package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragmentConstant;
import com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import io.reactivex.subjects.PublishSubject;

/* renamed from: X.0Ajl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC275220Ajl extends IMiddlewareLiveRoomPlayFragment, InterfaceC1130204Nl, ILiveRoomPlayFragmentConstant {
    void addDoChangePageDelayTime(long j);

    void attachSurfaceView();

    void detachSurfaceView();

    void ensureMute(boolean z);

    void enterWormhole(boolean z);

    void exitWormhole();

    void forceSmoothExit();

    LiveRoomState getCurState();

    InterfaceC275220Ajl getRealAction();

    LiveMode getStreamType();

    void goneOnPageSelected(int i);

    void initLogger(Bundle bundle);

    void injectOperateRecorder(C275720AkZ c275720AkZ);

    boolean isAllWidgetLoaded();

    boolean isInWormhole();

    boolean isP1WidgetLoaded();

    boolean isP2WidgetLoaded();

    boolean isRoomEnd();

    boolean isSmoothLeaveDoubleRenderSurface();

    void mutePlayerClient(boolean z);

    void notifyToolbarWidgetClearData();

    boolean onBackPressed();

    void onPageScrollStateChanged(int i);

    void onPageSelected(int i, InterfaceC275220Ajl interfaceC275220Ajl);

    void onScrolling();

    void onSelected(boolean z);

    void onSlide();

    void onUserLeaveHint();

    InterfaceC282640Avj parentPage();

    void preBackendRoom();

    void preEnterRoom();

    void preInitLandscapeRoomUIContext();

    void prePlaySwitchRes();

    void preload();

    void resetSmoothDoubleRenderSurface();

    void scrollEnd(boolean z);

    void setLinkShareInviteId(String str, String str2, long j);

    void setLiveRoomListener(InterfaceC1117404In interfaceC1117404In);

    void setRefreshStatusObservable(PublishSubject<Boolean> publishSubject);

    void setScrollStatusObservable(PublishSubject<Boolean> publishSubject);

    void setUserVisibleHint(boolean z);

    void showPlayerBackground(String str);

    void startRoom();

    void stopInteractionLoad();

    void stopPlayerForNextRoomPrePullStream();

    void stopRoom(String str);

    void stopRoomWithoutReleasePlayer();

    void tryPauseStream(String str);

    void updateCurrentController();

    void updateEnterRoomMonitor();

    void updateRoomSession(long j);

    void updateStartTimeForLog(long j);

    void wormholeNoStreamCheck();
}
