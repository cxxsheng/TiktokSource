package X;

import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.07PA, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07PA {
    boolean Ag();

    Map<PaidSceneEnum, InterfaceC1910407Tn> Bg();

    void Cg(IRoom iRoom, InterfaceC1732806jj interfaceC1732806jj);

    boolean Dg(PaidSceneEnum paidSceneEnum, List<? extends PaidSceneEnum> list);

    void Eg();

    long Fg(long j, boolean z);

    boolean Gg(PaidSceneEnum paidSceneEnum);

    boolean Hg(PaidSceneEnum paidSceneEnum);

    void Ig(Map<String, String> map);

    String Jg(PaidSceneEnum paidSceneEnum);

    <T extends InterfaceC16035069m> T Kg(Class<? extends InterfaceC16035069m> cls);

    void LIZ(String str, Function0<Unit> function0);

    void LIZIZ(IRoom iRoom, EnterExtra enterExtra);

    C07P7 LIZJ();

    void LIZLLL(PaidSceneViewEntry paidSceneViewEntry, boolean z);

    void LLIFFJFJJ(Function0<Unit> function0);

    void Lg(Class<? extends InterfaceC16035069m> cls, InterfaceC16035069m interfaceC16035069m);

    Map<String, String> Ng(PaidSceneEnum paidSceneEnum);

    Map<PaidSceneEnum, InterfaceC1910407Tn> Og();

    <T extends InterfaceC1910407Tn> T Pg(PaidSceneEnum paidSceneEnum);

    Map<String, String> Qg(PaidSceneEnum paidSceneEnum);

    C07PH Rg();

    void Ze(long j);

    boolean ch();

    PaidSceneViewEntry getPaidSceneViewEntry();

    boolean hg(PaidInteractEntry paidInteractEntry);

    boolean isDefault();

    boolean isPaidCamera();

    boolean isPaidReplay();

    int jg(PaidSceneEnum paidSceneEnum);

    void kg(C1912007Ud c1912007Ud, Room room);

    C1876507Gm lg();

    void logTempMaskShow();

    boolean mg(PaidSceneEnum paidSceneEnum);

    InterfaceC1162204Zt<PaidSceneState> ng(PaidSceneEnum paidSceneEnum);

    void og(boolean z);

    String pg(PaidSceneEnum paidSceneEnum);

    void qg(Map<String, String> map);

    C07U5 rg(PaidSceneEnum paidSceneEnum);

    boolean sg();

    boolean ug();

    void vg(Function0 function0);

    boolean wg(long j);

    String xg(PaidSceneEnum paidSceneEnum);

    void yg(PaidSceneEnum paidSceneEnum, Map<String, String> map, boolean z, Episode episode);

    void zg(boolean z);
}
