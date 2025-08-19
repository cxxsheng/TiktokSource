package X;

import android.app.Activity;
import com.bytedance.android.livesdk.chatroom.preinflate.TetrisPreInflateTask;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;

/* renamed from: X.04TA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04TA extends C0BC0<C1161304Zk, LiveContext> {
    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "LayerPreloadOptTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        Activity activity = LJI().LJIIJJI;
        if (activity != null) {
            TetrisPreInflateTask.LIZ(activity);
        }
    }
}
