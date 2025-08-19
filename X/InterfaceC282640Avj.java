package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPageFragmentConstant;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;

/* renamed from: X.0Avj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC282640Avj extends ILiveRoomPageFragmentConstant {
    void G6(Bundle bundle, Bundle bundle2);

    void H8(long j, ExternalRoomExitReason externalRoomExitReason);

    String JU();

    boolean LJJJJL();

    C078C LLJLIL();

    void Pn();

    InterfaceC1121404Kb QG();

    void Td();

    boolean bM();

    void d7(C776450URc c776450URc, String str);

    void e7(String str);

    C04OO f7();

    void forceSmoothExit();

    C04K2 g7();

    InterfaceC275220Ajl getCurrentFragment();

    int getCurrentPosition();

    InterfaceC282640Avj getRealAction();

    void gi(String str);

    void h7();

    boolean isNestedOutside();

    void jA(C04OO c04oo);

    void nc(C04K2 c04k2);

    void onUserLeaveHint();

    void prePrepare(String str);

    void prePullStream(boolean z, String str);

    void rw(C273730AhM c273730AhM);

    Fragment self();

    void setNestedOutside(boolean z);

    void stopRoom(String str);

    void tN(Room room);

    void updateRoomSession(long j);

    void updateStartTimeForLog(long j);
}
