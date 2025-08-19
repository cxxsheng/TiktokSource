package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04QD, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04QD extends C04Q7<LiveContext> {
    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        IHostLiveLocalLife iHostLiveLocalLife;
        C271670Ae2 c271670Ae2;
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY && (iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class)) != null && context.LJ != null) {
            try {
                c271670Ae2 = (C271670Ae2) context.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.lo.SessionLocalLifeBusiness", "con4sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                c271670Ae2 = null;
            }
            int i = 1;
            if (c271670Ae2 != null) {
                i = 1 + c271670Ae2.LJJIJLIJ;
            }
            iHostLiveLocalLife.notifyWatchedRoomCount(context.LJ, i);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }
}
