package X;

import android.os.Bundle;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;

/* renamed from: X.04TB, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04TB extends C0BC0<C1161304Zk, LiveContext> {
    public final boolean LJI;

    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "PlayerPrePullStreamTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        C04NF livePlayerOptimizer;
        C1161304Zk c1161304ZkLJI = LJI();
        if (c1161304ZkLJI != null && !C04TD.LIZ.getValue().booleanValue() && !C04TC.LIZ.getValue().booleanValue() && !this.LJI) {
            Bundle bundle = c1161304ZkLJI.LJIILJJIL;
            if (bundle != null) {
                bundle.putBoolean("is_LiveRoomFragment", true);
            }
            IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
            if (iPullStreamService != null && (livePlayerOptimizer = iPullStreamService.getLivePlayerOptimizer()) != null) {
                ((C04T5) livePlayerOptimizer).LIZJ(c1161304ZkLJI.LIZLLL, c1161304ZkLJI.LJIILJJIL);
            }
        }
    }

    public C04TB(boolean z) {
        this.LJI = z;
    }
}
