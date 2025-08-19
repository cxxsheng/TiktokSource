package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;

/* renamed from: X.0AfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272570AfU extends C0BC0<C1161304Zk, LiveContext> {
    public final C1454360nqB LJI = null;

    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "PrivacyLeakDectorInitTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        C1454360nqB c1454360nqB;
        C1161304Zk c1161304ZkLJI = LJI();
        if (c1161304ZkLJI != null && (c1454360nqB = this.LJI) != null) {
            c1454360nqB.LIZ((FragmentActivity) c1161304ZkLJI.LJIIJJI);
        }
    }
}
