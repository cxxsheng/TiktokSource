package X;

import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* renamed from: X.05yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1569905yY extends InterfaceC1129004Mz {
    void continueRoomEnter(Room room, EnterRoomExtra enterRoomExtra, Runnable runnable);

    InterfaceC1569705yW getAction();

    InterfaceC1569805yX getFragment();

    IMultiCameraView getMultiCamera();

    void hideFloatFragment();

    boolean isPortraitView();

    void notifyOrientationChange(PadOrientation padOrientation);

    @Override // X.InterfaceC1129004Mz
    boolean onBackPressed();

    void onScreenRotation();

    void stopInteractionLoad();
}
