package X;

import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.04Zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1160604Zd extends C0BC0<C1161304Zk, LiveContext> {
    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "LiveSessionAdLoggerInitTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
    public final List<String> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("RoomSessionTaskConst_SessionInitProviderAndExtraTask");
        return arrayList;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        if (!LJI().LJIILLIIL) {
            C271640Adz.LIZ(LJI().LJIIIIZZ);
        }
    }
}
