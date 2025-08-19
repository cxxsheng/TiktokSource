package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdk.landscapeslide.LiveRoomOrientation;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import io.reactivex.functions.Consumer;

/* renamed from: X.04JT, reason: invalid class name */
/* loaded from: classes23.dex */
public interface C04JT extends InterfaceC282640Avj, InterfaceC1128304Ms, C04ZY, C04MR, C04OQ, InterfaceC1445020nb7 {
    void Bp(boolean z);

    void EV0();

    void RG(ILivePlayerClient iLivePlayerClient);

    void V4(String str, boolean z);

    void bT0();

    LiveRoomOrientation getLiveRoomOrientation();

    LiveVerticalViewPager getViewPager();

    void hp0(ContainerScrollLifecycle containerScrollLifecycle, Integer num, Integer num2);

    void o31(View view);

    void onWidgetLoaded();

    <T> void registerRxBus(Class<T> cls, Consumer<T> consumer);

    Bundle sx();
}
