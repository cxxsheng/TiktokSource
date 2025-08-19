package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1891307Me {
    public final InterfaceC1892007Ml LIZ;
    public final DataCenter LIZIZ;
    public IRoom LIZJ;

    public boolean LIZ() {
        return true;
    }

    public void LIZIZ() {
    }

    public void LIZJ() {
    }

    public abstract List<C07MS> LIZLLL();

    public AbstractC1891307Me(InterfaceC1892007Ml session) {
        IRoom iRoom;
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ = session;
        DataCenter dataCenter = session.getDataCenter();
        this.LIZIZ = dataCenter;
        if (dataCenter != null) {
            C079C.LIZ(dataCenter, false);
            C079C.LIZJ(dataCenter, true);
            iRoom = (IRoom) dataCenter.get("data_room");
        } else {
            iRoom = null;
        }
        this.LIZJ = iRoom;
    }
}
