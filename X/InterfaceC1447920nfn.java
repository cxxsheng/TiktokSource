package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog;
import com.bytedance.android.live.broadcast.utils.PauseCountdownHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.Observable;
import java.util.Map;

/* renamed from: X.0nfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1447920nfn {
    Observable<C1449230nhu<Room>> LIZ();

    IllegalReviewDialog LIZIZ(Context context, AbstractC1450820nkT abstractC1450820nkT);

    void LIZJ(Context context, String str);

    Fragment LIZLLL(InterfaceC15942065x interfaceC15942065x, Bundle bundle);

    void LJ();

    void LJFF();

    C1461640o1v LJI(long j, Context context, InterfaceC1447900nfl interfaceC1447900nfl);

    C647720PLz LJII(InterfaceC639450Ovs interfaceC639450Ovs);

    C1452260nmn LJIIIIZZ(long j, DataCenter dataCenter);

    PauseCountdownHelper LJIIIZ(DataCenter dataCenter);

    C1450070njG createLiveBroadcastFragment(C0QK2 c0qk2, InterfaceC15942065x interfaceC15942065x, Bundle bundle);

    void enterStableModel(boolean z, String str);

    void exitStableModel(String str);

    Observable<C12M5<Room>> fetchContinueRoomWithPb();

    Map<String, String> getRestartContinueLogExtra();

    Room getRestartContinueRoom();

    C1456020nsr getStableManager(DataCenter dataCenter);

    Class<? extends Widget> getStartLiveVisibilityTransformWidgetClass();

    void handleAnchorPerformanceLevel(int i);

    void openStableModeDialog(String str);

    Observable<C941030aUE<Object>> reportRoomEvent(int i, long j, int i2, String str);
}
