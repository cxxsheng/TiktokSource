package X;

import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;

/* renamed from: X.0AfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272600AfX extends C0BC0<C1161304Zk, LiveContext> {
    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "PlayerDnsOptInitTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        InterfaceC442770HHs interfaceC442770HHsDnsOptimizer = LivePlayer.playerService().dnsOptimizer();
        if (interfaceC442770HHsDnsOptimizer != null) {
            interfaceC442770HHsDnsOptimizer.sync();
        }
    }
}
