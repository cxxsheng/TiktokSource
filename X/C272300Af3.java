package X;

import com.bytedance.android.livesdk.chatroom.ui.LoadingDelayUtil;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;

/* renamed from: X.0Af3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272300Af3 extends C0BC0<C1161304Zk, LiveContext> {
    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "PerformanceUiOptTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        C273260Agb value = C273320Agh.LIZ.getValue();
        LoadingDelayUtil.init(value.LIZ, value.LIZIZ);
    }
}
