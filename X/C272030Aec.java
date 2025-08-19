package X;

import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;

/* renamed from: X.0Aec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C272030Aec extends C0BC0<C1161304Zk, LiveContext> {
    @Override // X.InterfaceC2270431Dn4
    public String taskID() {
        return "SimpleSessionComponentsReleaseTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public void run() {
        C271460Adh.LJFF(LJI().LJIILJJIL, RoomParamsConsumeStage.LIVEROOM_DESTROY);
        C1905007Rl.LIZ = false;
        C1905007Rl.LIZJ = false;
        C1905007Rl.LIZIZ = null;
    }
}
