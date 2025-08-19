package X;

import android.content.res.Configuration;
import android.view.View;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* renamed from: X.04K2, reason: invalid class name */
/* loaded from: classes23.dex */
public interface C04K2 {
    void LIZ(long j);

    void LIZIZ(int i, String str);

    void LIZJ(int i, String str);

    void LIZLLL(boolean z);

    void LJ(int i, String str);

    void LJFF();

    void LJI();

    void LJII();

    void LJIIIIZZ();

    void LJIIIZ(View view, View view2);

    void LJIIJ(String str, String str2);

    void LJIIJJI();

    void LJIIL(boolean z, View view, View view2, View view3);

    void LJIILIIL();

    void LJIILJJIL(long j, EndReason endReason);

    void LJIILL(long j);

    void LJIILLIIL(Boolean bool);

    void LJIIZILJ(String str);

    void LJIJ(Room room);

    void LJIJI(Room room);

    void LJIJJ(long j, EndReason endReason);

    void onConfigurationChanged(Configuration configuration);

    void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent);
}
