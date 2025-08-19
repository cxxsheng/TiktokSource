package X;

import Y.AConsumerS90S0100000_2;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.log.EndLogHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04OW, reason: invalid class name */
/* loaded from: classes23.dex */
public abstract class C04OW extends C04YA implements InterfaceC275220Ajl {
    public InterfaceC1117404In c;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // X.InterfaceC275220Ajl
    public final void addDoChangePageDelayTime(long j) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void attachSurfaceView() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void detachSurfaceView() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void ensureMute(boolean z) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void enterWormhole(boolean z) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void exitWormhole() {
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public IRoom getCurRoom() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final Fragment getFragment() {
        return this;
    }

    @Override // X.InterfaceC275220Ajl
    public final InterfaceC275220Ajl getRealAction() {
        return this;
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/explore/view/AbsBaseFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsBaseFragment";
    }

    @Override // X.InterfaceC275220Ajl
    public final void goneOnPageSelected(int i) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void initLogger(Bundle bundle) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void injectOperateRecorder(C275720AkZ c275720AkZ) {
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isAllWidgetLoaded() {
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isInWormhole() {
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isP1WidgetLoaded() {
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isP2WidgetLoaded() {
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isRoomEnd() {
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final boolean isSmoothLeaveDoubleRenderSurface() {
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final void mutePlayerClient(boolean z) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void notifyToolbarWidgetClearData() {
    }

    @Override // X.InterfaceC275220Ajl, X.InterfaceC1129004Mz
    public boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC275220Ajl
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void onPageSelected(int i, InterfaceC275220Ajl interfaceC275220Ajl) {
    }

    @Override // X.InterfaceC275220Ajl
    public void onScrolling() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void onSelected(boolean z) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void onUserLeaveHint() {
    }

    @Override // X.InterfaceC275220Ajl
    public final InterfaceC282640Avj parentPage() {
        return null;
    }

    @Override // X.InterfaceC275220Ajl
    public final void preBackendRoom() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void preEnterRoom() {
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final void preFetchRoomInfo(boolean z) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void preInitLandscapeRoomUIContext() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void prePlaySwitchRes() {
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final boolean prePrepare(String resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final void prePullStream(boolean z, String triggerType) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
    }

    @Override // X.InterfaceC275220Ajl
    public final void preload() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void resetSmoothDoubleRenderSurface() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void scrollEnd(boolean z) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void setLinkShareInviteId(String str, String str2, long j) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void setRefreshStatusObservable(PublishSubject<Boolean> publishSubject) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void setScrollStatusObservable(PublishSubject<Boolean> publishSubject) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void showPlayerBackground(String str) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void stopInteractionLoad() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void stopPlayerForNextRoomPrePullStream() {
    }

    @Override // X.InterfaceC275220Ajl
    public void stopRoomWithoutReleasePlayer() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void tryPauseStream(String str) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateCurrentController() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateEnterRoomMonitor() {
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateRoomSession(long j) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void updateStartTimeForLog(long j) {
    }

    @Override // X.InterfaceC275220Ajl
    public final void wormholeNoStreamCheck() {
    }

    @Override // X.InterfaceC275220Ajl
    public final LiveRoomState getCurState() {
        return LiveRoomState.INITIALIZED;
    }

    @Override // X.InterfaceC275220Ajl
    public void startRoom() {
        this.d.add(RxBus.LIZJ().LIZIZ(C285720B1r.class).subscribe(new AConsumerS90S0100000_2(this, 105)));
    }

    @Override // X.C04YA
    public final void register(Disposable disposable) {
        super.register(disposable);
    }

    @Override // X.InterfaceC275220Ajl
    public final void setLiveRoomListener(InterfaceC1117404In interfaceC1117404In) {
        this.c = interfaceC1117404In;
    }

    @Override // X.InterfaceC275220Ajl
    public void stopRoom(String str) {
        this.d.clear();
    }

    public final void onEvent(C285720B1r c285720B1r) {
        if (c285720B1r == null) {
            return;
        }
        if (!getUserVisibleHint() && C278500Ap3.LIZ.getValue().LIZ()) {
            EndLogHelper.markEndMicAsync(4, this);
            return;
        }
        if (C1713006gX.LIZLLL().LJ().isRecording()) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad1f);
            EndLogHelper.markEndMicAsync(5, this);
            return;
        }
        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService != null && iMicRoomService.isMicRoom(getCurRoom())) {
            c285720B1r.LIZLLL.putString("mic_room_jump_type", iMicRoomService.getChangeTypeForLog());
        }
        InterfaceC1117404In interfaceC1117404In = this.c;
        if (interfaceC1117404In != null) {
            interfaceC1117404In.Y6(c285720B1r);
        }
    }
}
