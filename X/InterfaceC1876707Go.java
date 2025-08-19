package X;

import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import java.util.Map;

/* renamed from: X.07Go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1876707Go {
    boolean LIZ(DataCenter dataCenter);

    long LIZIZ(DataCenter dataCenter);

    void LIZJ(List<Long> list, long j, long j2, DataCenter dataCenter);

    VSCameraInfo LIZLLL(long j, DataCenter dataCenter);

    boolean LJFF(DataCenter dataCenter);

    C1886707Kk LJII(DataCenter dataCenter);

    boolean LJIIIIZZ(long j, Long l, IRoom iRoom, boolean z);

    List<Long> LJIIIZ(IRoom iRoom, DataCenter dataCenter);

    boolean LJIIJ(long j, long j2);

    boolean LJIIJJI(DataCenter dataCenter);

    void LJIILIIL(DataCenter dataCenter);

    VSCameraInfo LJIILJJIL(long j, Room room);

    boolean LJIILL(DataCenter dataCenter);

    VSCameraInfo LJIILLIIL(DataCenter dataCenter);

    VSCameraInfo LJIIZILJ(Room room);

    String LJIJ(long j, IRoom iRoom);

    long LJIJI(IRoom iRoom, Long l);

    VSCameraInfo LJIJJ(IRoom iRoom);

    boolean LJIL(long j, DataCenter dataCenter);

    void LJJ(DataCenter dataCenter, Map<String, String> map);

    IBaseStreamUrl LJJI(DataCenter dataCenter);

    boolean LJJIFFI(DataCenter dataCenter);

    boolean LJJII(Room room, Long l);
}
