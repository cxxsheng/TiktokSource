package X;

import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Aek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272110Aek extends C0BC0<C1161304Zk, LiveContext> {
    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "OwnerReleaseHandlerTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        ((InterfaceC273690AhI) LJI().LIZ(InterfaceC273690AhI.class)).jW0(123, LJI().LJIILIIL.getString(R.string.__res_0x7f11a4a1));
        ((C271890AeO) LJI().LIZIZ("RoomSessionTaskConst_live_room_container_data")).LJJ.exitRoom();
    }
}
