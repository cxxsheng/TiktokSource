package X;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.ui.framework.NewAudienceInteractionFragment;
import com.bytedance.android.livesdk.room.api.IRoomInteractionLifecycleObserver;
import com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05yP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1569005yP implements C04QX, InterfaceC1129004Mz, IMultiCameraView {
    public final NewAudienceInteractionFragment a;

    @Override // X.C04QX
    public final /* synthetic */ void loadLiveStreamData() {
    }

    @Override // X.C04QX
    public final /* synthetic */ void onOuterPageScrollStateChanged(int i) {
    }

    @Override // X.C04QX
    public final void registerInteractionListener(IRoomInteractionLifecycleObserver iRoomInteractionLifecycleObserver) {
        throw null;
    }

    @Override // X.C04QX
    public final void setData(DataCenter dataCenter, boolean z, AbstractC1554105w0 abstractC1554105w0, EnterRoomExtra enterRoomExtra) {
        throw null;
    }

    @Override // X.C04QX
    public final void setDataContext(RoomContext roomContext) {
        throw null;
    }

    @Override // X.C04QX
    public final void setNestedOutside(boolean z) {
        throw null;
    }

    @Override // X.C04QX
    public final void setRoomLogger(C04R9 c04r9) {
        throw null;
    }

    @Override // X.C04QX
    public final FrameLayout getAnchorStickerContainerView() {
        throw new RuntimeException("[getAnchorStickerContainerView] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void hideFloatFragment() {
        this.a.hideFloatFragment();
    }

    @Override // X.C04QX
    public final void hideInteractionView() {
        this.a.stopInteractionLoad();
    }

    @Override // X.C04QX
    public final boolean isAudiencePortrait() {
        return this.a.isPortraitView();
    }

    @Override // X.C04QX
    public final boolean isPortraitView() {
        return this.a.isPortraitView();
    }

    @Override // X.C04QX
    public final boolean isScreenPortrait() {
        return this.a.isPortraitView();
    }

    @Override // X.InterfaceC1129004Mz
    public final boolean onBackPressed() {
        return this.a.onBackPressed();
    }

    @Override // X.C04QX
    public final void onScreenRotation() {
        this.a.onScreenRotation();
    }

    @Override // X.C04QX
    public final void onSurfaceRenderReady() {
        throw new RuntimeException("[onSurfaceRenderReady] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void stopInteractionLoad() {
        this.a.stopInteractionLoad();
    }

    @Override // X.C04QX
    public final void stopLive() {
        throw new RuntimeException("[stopLive] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void unloadWidgetIfNecessary() {
        throw new RuntimeException("[unloadWidgetIfNecessary] method not support, audience not support");
    }

    @Override // com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView
    public final Lifecycle cameraViewLifeCycle() {
        return this.a.getMultiCamera().cameraViewLifeCycle();
    }

    @Override // X.C04QX
    public final void disposePlayControlTimer() {
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            action.disposePlayControlTimer();
        }
    }

    @Override // X.C04QX
    public final FragmentManager getChildFragmentManager() {
        NewAudienceInteractionFragment newAudienceInteractionFragment = this.a;
        newAudienceInteractionFragment.getFragment();
        return newAudienceInteractionFragment.getChildFragmentManager();
    }

    @Override // X.C04QX
    public final View getOrientationSwitch() {
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            action.getOrientationSwitch();
            return null;
        }
        return null;
    }

    @Override // X.C04QX
    public final View getToolbarCloseView() {
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            return action.getToolbarCloseView();
        }
        return null;
    }

    @Override // X.C04QX
    public final boolean isAdded() {
        NewAudienceInteractionFragment newAudienceInteractionFragment = this.a;
        newAudienceInteractionFragment.getFragment();
        return newAudienceInteractionFragment.isAdded();
    }

    @Override // X.C04QX
    public final boolean isAudienceLandscape() {
        return !this.a.isPortraitView();
    }

    @Override // X.C04QX
    public final boolean isHideInteractLayout() {
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            return action.isHideInteractLayout();
        }
        return false;
    }

    @Override // X.C04QX
    public final Fragment self() {
        NewAudienceInteractionFragment newAudienceInteractionFragment = this.a;
        newAudienceInteractionFragment.getFragment();
        return newAudienceInteractionFragment.self();
    }

    @Override // X.C04QX
    public final void setInteractionVisibility() {
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            action.setInteractionVisibility();
        }
    }

    @Override // X.C04QX
    public final void addOnKeyEventListener(DialogInterface.OnKeyListener onKeyListener) {
        throw new RuntimeException("[addOnKeyEventListener] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void addOnTouchEventListener(View.OnTouchListener onTouchListener) {
        throw new RuntimeException("[addOnTouchEventListener] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void addRadioStateCallback(RadioStateCallback radioStateCallback) {
        throw new RuntimeException("[addRadioStateCallback] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void adjustMatchRoomForPad(PadOrientation padOrientation) {
        if (padOrientation != null) {
            this.a.notifyOrientationChange(padOrientation);
        }
    }

    @Override // X.C04QX
    public final void removeOnKeyEventListener(DialogInterface.OnKeyListener onKeyListener) {
        throw new RuntimeException("[removeOnKeyEventListener] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void removeOnTouchEventListener(View.OnTouchListener onTouchListener) {
        throw new RuntimeException("[removeOnTouchEventListener] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void setAnchorFlingCallback(C061O c061o) {
        throw new RuntimeException("[setAnchorFlingCallback] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void setLiveBroadcastFragment(C061U c061u) {
        throw new RuntimeException("[setLiveBroadcastFragment] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs) {
        throw new RuntimeException("[setLiveStream] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void setLiveVideoClientFactory(InterfaceC316240CLb interfaceC316240CLb) {
        throw new RuntimeException("[setLiveVideoClientFactory] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void switchRecordEnable(boolean z) {
        throw new RuntimeException("[switchRecordEnable] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void notifySeiForMonitor(String str) {
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            action.notifySeiForMonitor(str);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.SeiCallback
    public final void onBinarySei(ByteBuffer byteBuffer) {
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            action.onBinarySei(byteBuffer);
        }
    }

    @Override // X.C04QX
    public final void onPageScrollStateChanged(int i) {
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            action.onPageScrollStateChanged(i);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.SeiCallback
    public final void onSei(String str) {
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            action.onSei(str);
        }
    }

    @Override // X.C04QX
    public final void postOnViewModulePrepared(Runnable runnable) {
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            action.postOnViewModulePrepared(runnable);
        }
    }

    @Override // X.C04QX
    public final void setArguments(Bundle bundle) {
        NewAudienceInteractionFragment newAudienceInteractionFragment = this.a;
        newAudienceInteractionFragment.getFragment();
        newAudienceInteractionFragment.setArguments(bundle);
    }

    @Override // X.C04QX
    public final void setLiveMode(LiveMode liveMode) {
        InterfaceC1569705yW action;
        if (liveMode != null && (action = this.a.getAction()) != null) {
            action.updateLiveMode(liveMode);
        }
    }

    public C1569005yP(C1568805yN createParams) {
        Intrinsics.checkNotNullParameter(createParams, "createParams");
        NewAudienceInteractionFragment newAudienceInteractionFragment = new NewAudienceInteractionFragment();
        newAudienceInteractionFragment.setInitParams(createParams);
        this.a = newAudienceInteractionFragment;
    }

    @Override // X.C04QX
    public final void onUpdateEnterRoomInfo(EnterRoomInfoResult roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            action.onUpdateEnterRoomInfo(roomInfo);
        }
    }

    @Override // X.C04QX
    public final void show(FragmentManager fragmentManager, String str) {
        NewAudienceInteractionFragment newAudienceInteractionFragment = this.a;
        newAudienceInteractionFragment.getFragment();
        newAudienceInteractionFragment.show(fragmentManager, str);
    }

    @Override // X.C04QX
    public final void showNow(FragmentManager fragmentManager, String str) {
        NewAudienceInteractionFragment newAudienceInteractionFragment = this.a;
        newAudienceInteractionFragment.getFragment();
        newAudienceInteractionFragment.showNow(fragmentManager, str);
    }

    @Override // X.C04QX
    public final boolean interceptCloseRoom(Runnable runnable, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        InterfaceC1569705yW action = this.a.getAction();
        if (action != null) {
            return action.interceptCloseRoom(runnable, z);
        }
        return false;
    }

    @Override // X.C04QX
    public final void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2) {
        throw new RuntimeException("[updateSmallIllegalDialog] method not support, audience not support");
    }

    @Override // X.C04QX
    public final void continueRoomEnter(Room room, EnterRoomExtra enterRoomExtra, Runnable runnable) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.a.continueRoomEnter(room, enterRoomExtra, runnable);
    }

    @Override // com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView
    public final void hideWidget(boolean z, boolean z2, IMultiCameraView.Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.a.getMultiCamera().hideWidget(z, z2, source);
    }

    @Override // X.C04QX
    public final void onActivityResult(int i, int i2, Intent intent) {
        NewAudienceInteractionFragment newAudienceInteractionFragment = this.a;
        newAudienceInteractionFragment.getFragment();
        newAudienceInteractionFragment.onActivityResult(i, i2, intent);
    }

    @Override // com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView
    public final void reloadWidget(boolean z, boolean z2, IMultiCameraView.Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.a.getMultiCamera().reloadWidget(z, z2, source);
    }
}
