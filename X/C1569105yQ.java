package X;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.ui.framework.NewAnchorInteractionFragment;
import com.bytedance.android.livesdk.room.api.IRoomInteractionLifecycleObserver;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05yQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1569105yQ implements C04QX, InterfaceC1439640nSR, InterfaceC1439650nSS, InterfaceC1129004Mz {
    public final NewAnchorInteractionFragment a;

    @Override // X.C04QX
    public final boolean isAudienceLandscape() {
        return false;
    }

    @Override // X.C04QX
    public final boolean isAudiencePortrait() {
        return false;
    }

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
    public final void disposePlayControlTimer() {
        throw new RuntimeException("[disposePlayControlTimer] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final View getOrientationSwitch() {
        throw new RuntimeException("[getOrientationSwitch] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final View getToolbarCloseView() {
        throw new RuntimeException("[getToolbarCloseView] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final void hideFloatFragment() {
        this.a.hideFloatFragment();
    }

    @Override // X.C04QX
    public final void hideInteractionView() {
        throw new RuntimeException("[hideInteractionView] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final boolean isHideInteractLayout() {
        throw new RuntimeException("[isHideInteractLayout] method not support, anchor not support");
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
        throw new RuntimeException("[onScreenRotation] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final void onSurfaceRenderReady() {
        this.a.onSurfaceRenderReady();
    }

    @Override // X.C04QX
    public final void setInteractionVisibility() {
        throw new RuntimeException("[setInteractionVisibility] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final void stopInteractionLoad() {
        throw new RuntimeException("[stopInteractionLoad] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final void stopLive() {
        this.a.stopLive();
    }

    @Override // X.C04QX
    public final void unloadWidgetIfNecessary() {
        this.a.unloadWidgetIfNecessary();
    }

    @Override // X.C04QX
    public final FrameLayout getAnchorStickerContainerView() {
        InterfaceC1569405yT action = this.a.getAction();
        if (action != null) {
            return action.getAnchorStickerContainerView();
        }
        return null;
    }

    @Override // X.C04QX
    public final FragmentManager getChildFragmentManager() {
        NewAnchorInteractionFragment newAnchorInteractionFragment = this.a;
        newAnchorInteractionFragment.getFragment();
        return newAnchorInteractionFragment.getChildFragmentManager();
    }

    @Override // X.C04QX
    public final boolean isAdded() {
        NewAnchorInteractionFragment newAnchorInteractionFragment = this.a;
        newAnchorInteractionFragment.getFragment();
        return newAnchorInteractionFragment.isAdded();
    }

    @Override // X.C04QX
    public final Fragment self() {
        NewAnchorInteractionFragment newAnchorInteractionFragment = this.a;
        newAnchorInteractionFragment.getFragment();
        return newAnchorInteractionFragment.self();
    }

    @Override // X.C04QX
    public final void adjustMatchRoomForPad(PadOrientation padOrientation) {
        throw new RuntimeException("[adjustMatchRoomForPad] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final void notifySeiForMonitor(String str) {
        throw new RuntimeException("[notifySeiForMonitor] method not support, anchor not support");
    }

    @Override // com.bytedance.android.live.platformplayer.widget.SeiCallback
    public final void onBinarySei(ByteBuffer byteBuffer) {
        throw new RuntimeException("[onBinarySei] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final void onPageScrollStateChanged(int i) {
        throw new RuntimeException("[onPageScrollStateChanged] method not support, anchor not support");
    }

    @Override // com.bytedance.android.live.platformplayer.widget.SeiCallback
    public final void onSei(String str) {
        throw new RuntimeException("[onSei] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final void setLiveMode(LiveMode liveMode) {
        throw new RuntimeException("[setLiveMode] method not support, use InitParams");
    }

    @Override // X.C04QX
    public final void addOnKeyEventListener(DialogInterface.OnKeyListener onKeyListener) {
        InterfaceC1569405yT action;
        if (onKeyListener != null && (action = this.a.getAction()) != null) {
            action.addOnKeyEventListener(onKeyListener);
        }
    }

    @Override // X.C04QX
    public final void addOnTouchEventListener(View.OnTouchListener onTouchListener) {
        InterfaceC1569405yT action;
        if (onTouchListener != null && (action = this.a.getAction()) != null) {
            action.addOnTouchEventListener(onTouchListener);
        }
    }

    @Override // X.C04QX
    public final void addRadioStateCallback(RadioStateCallback radioStateCallback) {
        InterfaceC1569405yT action;
        if (radioStateCallback != null && (action = this.a.getAction()) != null) {
            action.addRadioStateCallback(radioStateCallback);
        }
    }

    @Override // X.InterfaceC1439640nSR
    public final void faceDetectHintView(boolean z) {
        InterfaceC1569405yT action = this.a.getAction();
        if (action != null) {
            action.faceDetectHintView(z);
        }
    }

    @Override // X.C04QX
    public final void onUpdateEnterRoomInfo(EnterRoomInfoResult roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        throw new RuntimeException("[onUpdateEnterRoomInfo] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final void postOnViewModulePrepared(Runnable runnable) {
        InterfaceC1569405yT action = this.a.getAction();
        if (action != null) {
            action.postOnViewModulePrepared(runnable);
        }
    }

    @Override // X.C04QX
    public final void removeOnKeyEventListener(DialogInterface.OnKeyListener onKeyListener) {
        InterfaceC1569405yT action;
        if (onKeyListener != null && (action = this.a.getAction()) != null) {
            action.removeOnKeyEventListener(onKeyListener);
        }
    }

    @Override // X.C04QX
    public final void removeOnTouchEventListener(View.OnTouchListener onTouchListener) {
        InterfaceC1569405yT action;
        if (onTouchListener != null && (action = this.a.getAction()) != null) {
            action.removeOnTouchEventListener(onTouchListener);
        }
    }

    @Override // X.C04QX
    public final void setAnchorFlingCallback(C061O c061o) {
        InterfaceC1569405yT action;
        if (c061o != null && (action = this.a.getAction()) != null) {
            action.setAnchorFlingCallback(c061o);
        }
    }

    @Override // X.C04QX
    public final void setArguments(Bundle bundle) {
        NewAnchorInteractionFragment newAnchorInteractionFragment = this.a;
        newAnchorInteractionFragment.getFragment();
        newAnchorInteractionFragment.setArguments(bundle);
    }

    @Override // X.C04QX
    public final void setLiveBroadcastFragment(C061U c061u) {
        InterfaceC1569405yT action;
        if (c061u != null && (action = this.a.getAction()) != null) {
            action.setLiveBroadcastFragment(c061u);
        }
    }

    @Override // X.C04QX
    public final void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs) {
        InterfaceC1569405yT action;
        if (interfaceC639450Ovs != null && (action = this.a.getAction()) != null) {
            action.setLiveStream(interfaceC639450Ovs);
        }
    }

    @Override // X.C04QX
    public final void setLiveVideoClientFactory(InterfaceC316240CLb interfaceC316240CLb) {
        InterfaceC1569405yT action;
        if (interfaceC316240CLb != null && (action = this.a.getAction()) != null) {
            action.setLiveVideoClientFactory(interfaceC316240CLb);
        }
    }

    @Override // X.C04QX
    public final void switchRecordEnable(boolean z) {
        InterfaceC1569405yT action = this.a.getAction();
        if (action != null) {
            action.switchRecordEnable(z);
        }
    }

    public C1569105yQ(C1569305yS createParams) {
        Intrinsics.checkNotNullParameter(createParams, "createParams");
        NewAnchorInteractionFragment newAnchorInteractionFragment = new NewAnchorInteractionFragment();
        newAnchorInteractionFragment.setInitParams(createParams);
        this.a = newAnchorInteractionFragment;
    }

    @Override // X.C04QX
    public final boolean interceptCloseRoom(Runnable runnable, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        throw new RuntimeException("[interceptCloseRoom] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final void show(FragmentManager fragmentManager, String str) {
        NewAnchorInteractionFragment newAnchorInteractionFragment = this.a;
        newAnchorInteractionFragment.getFragment();
        newAnchorInteractionFragment.show(fragmentManager, str);
    }

    @Override // X.InterfaceC1439650nSS
    public final void showFilterName(String str, boolean z) {
        InterfaceC1569405yT action = this.a.getAction();
        if (action != null) {
            action.showFilterName(str, z);
        }
    }

    @Override // X.C04QX
    public final void showNow(FragmentManager fragmentManager, String str) {
        NewAnchorInteractionFragment newAnchorInteractionFragment = this.a;
        newAnchorInteractionFragment.getFragment();
        newAnchorInteractionFragment.showNow(fragmentManager, str);
    }

    @Override // X.C04QX
    public final void continueRoomEnter(Room room, EnterRoomExtra enterRoomExtra, Runnable runnable) {
        Intrinsics.checkNotNullParameter(room, "room");
        throw new RuntimeException("[continueRoomEnter] method not support, anchor not support");
    }

    @Override // X.C04QX
    public final void onActivityResult(int i, int i2, Intent intent) {
        NewAnchorInteractionFragment newAnchorInteractionFragment = this.a;
        newAnchorInteractionFragment.getFragment();
        newAnchorInteractionFragment.onActivityResult(i, i2, intent);
    }

    @Override // X.C04QX
    public final void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2) {
        InterfaceC1569405yT action = this.a.getAction();
        if (action != null) {
            action.updateSmallIllegalDialog(z, charSequence, charSequence2);
        }
    }
}
