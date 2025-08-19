package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0rMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1589770rMa {
    public boolean LIZIZ;
    public final int LIZ = C1591610rPY.LIZLLL();
    public final List<IBaseLiveMessage> LIZJ = new ArrayList();

    public abstract boolean LIZ();

    public abstract void LIZIZ(IMessageManager iMessageManager, C1589620rML c1589620rML);

    public AbstractC1589770rMa(IRoom iRoom) {
        if (iRoom != null) {
            IRoomAuthStatus roomAuthStatus = iRoom.getRoomAuthStatus();
            if (roomAuthStatus != null) {
                roomAuthStatus.isEnableFirstFetchHistory();
            }
            IRoomAuthStatus roomAuthStatus2 = iRoom.getRoomAuthStatus();
            if (roomAuthStatus2 != null) {
                roomAuthStatus2.isEnableLoadMoreHistory();
            }
        }
    }
}
