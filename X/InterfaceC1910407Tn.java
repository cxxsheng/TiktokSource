package X;

import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* renamed from: X.07Tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1910407Tn extends C07VH, Comparable<InterfaceC1910407Tn> {
    void LJL(IRoom iRoom);

    void LJZL();

    Boolean NV();

    boolean O00();

    PaidSceneViewEntry Pv0();

    C07U5 RL0();

    void ZI(C1912007Ud c1912007Ud);

    void Ze(long j);

    <T extends InterfaceC1893907Ne> T getAbility(Class<? extends InterfaceC1893907Ne> cls);

    PaidSceneEnum getSceneEnum();

    int k81();

    void nE0(Room room);

    void onDestroy();

    void onInit();

    PaidSceneState pn0();

    void u20(Class<? extends InterfaceC1893907Ne> cls, InterfaceC1893907Ne interfaceC1893907Ne);
}
