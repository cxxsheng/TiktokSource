package X;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.live.platformplayer.widget.SeiCallback;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.room.api.IRoomInteractionLifecycleObserver;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.04QX, reason: invalid class name */
/* loaded from: classes23.dex */
public interface C04QX extends SeiCallback {
    public static final String LLILZ = "AbsInteractionFragment";

    void addOnKeyEventListener(DialogInterface.OnKeyListener onKeyListener);

    void addOnTouchEventListener(View.OnTouchListener onTouchListener);

    void addRadioStateCallback(RadioStateCallback radioStateCallback);

    void adjustMatchRoomForPad(PadOrientation padOrientation);

    void continueRoomEnter(Room room, EnterRoomExtra enterRoomExtra, Runnable runnable);

    void disposePlayControlTimer();

    FrameLayout getAnchorStickerContainerView();

    FragmentManager getChildFragmentManager();

    View getOrientationSwitch();

    View getToolbarCloseView();

    void hideFloatFragment();

    void hideInteractionView();

    boolean interceptCloseRoom(Runnable runnable, boolean z);

    boolean isAdded();

    boolean isAudienceLandscape();

    boolean isAudiencePortrait();

    boolean isHideInteractLayout();

    boolean isPortraitView();

    boolean isScreenPortrait();

    void loadLiveStreamData();

    void notifySeiForMonitor(String str);

    void onActivityResult(int i, int i2, Intent intent);

    void onOuterPageScrollStateChanged(int i);

    void onPageScrollStateChanged(int i);

    void onScreenRotation();

    void onSurfaceRenderReady();

    void onUpdateEnterRoomInfo(EnterRoomInfoResult enterRoomInfoResult);

    void postOnViewModulePrepared(Runnable runnable);

    void registerInteractionListener(IRoomInteractionLifecycleObserver iRoomInteractionLifecycleObserver);

    void removeOnKeyEventListener(DialogInterface.OnKeyListener onKeyListener);

    void removeOnTouchEventListener(View.OnTouchListener onTouchListener);

    Fragment self();

    void setAnchorFlingCallback(C061O c061o);

    void setArguments(Bundle bundle);

    void setData(DataCenter dataCenter, boolean z, AbstractC1554105w0 abstractC1554105w0, EnterRoomExtra enterRoomExtra);

    void setDataContext(RoomContext roomContext);

    void setInteractionVisibility();

    void setLiveBroadcastFragment(C061U c061u);

    void setLiveMode(LiveMode liveMode);

    void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs);

    void setLiveVideoClientFactory(InterfaceC316240CLb interfaceC316240CLb);

    void setNestedOutside(boolean z);

    void setRoomLogger(C04R9 c04r9);

    void show(FragmentManager fragmentManager, String str);

    void showNow(FragmentManager fragmentManager, String str);

    void stopInteractionLoad();

    void stopLive();

    void switchRecordEnable(boolean z);

    void unloadWidgetIfNecessary();

    void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2);
}
