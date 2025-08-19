package X;

import android.view.View;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.nio.ByteBuffer;

/* renamed from: X.05yW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1569705yW {
    void disposePlayControlTimer();

    void getOrientationSwitch();

    View getToolbarCloseView();

    boolean interceptCloseRoom(Runnable runnable, boolean z);

    boolean isHideInteractLayout();

    void notifySeiForMonitor(String str);

    void onBinarySei(ByteBuffer byteBuffer);

    void onPageScrollStateChanged(int i);

    void onSei(String str);

    void onUpdateEnterRoomInfo(EnterRoomInfoResult enterRoomInfoResult);

    void postOnViewModulePrepared(Runnable runnable);

    void setInteractionVisibility();

    void updateLiveMode(LiveMode liveMode);
}
