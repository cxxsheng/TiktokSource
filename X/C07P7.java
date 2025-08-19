package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;

/* renamed from: X.07P7, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07P7 {
    String LIZ(DataCenter dataCenter);

    void LIZIZ(ILivePlayerClient iLivePlayerClient, String str, NextLiveData<Boolean> nextLiveData, Map<String, String> map, DataCenter dataCenter);

    String LIZJ();

    boolean LIZLLL(DataCenter dataCenter);

    Disposable LJ(AbstractC904960ZVj abstractC904960ZVj);

    boolean LJFF(LiveMode liveMode);

    boolean LJI(DataCenter dataCenter);

    boolean LJII(CameraPaidInfo cameraPaidInfo, String str);

    long LJIIIIZZ(IRoom iRoom);

    boolean LJIIIZ(long j, Room room);

    String LJIIJ(DataCenter dataCenter);

    CameraPaidInfo LJIIJJI(DataCenter dataCenter);

    boolean LJIIL(DataCenter dataCenter);

    C289860BHp<Boolean> LJIILIIL();

    void LJIILJJIL(IRoom iRoom, Map<String, String> map);

    void LJIILL(VSCameraInfo vSCameraInfo, Map map);

    boolean LJIILLIIL(IRoom iRoom, Bundle bundle);

    String LJIIZILJ(List<Integer> list);

    VSCameraInfo LJIJ(DataCenter dataCenter);

    boolean LJIJI(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7);

    boolean LJIJJ(Bundle bundle);

    long LJIJJLI(long j, DataCenter dataCenter);

    boolean LJIL(PaidLiveData paidLiveData, String str);

    long LJJ(DataCenter dataCenter);
}
