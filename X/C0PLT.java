package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLT implements InterfaceC20862516dg {
    @Override // X.InterfaceC20862516dg
    public final boolean LJJIJIIJIL() {
        InterfaceC647480PLb interfaceC647480PLb = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
        if (interfaceC647480PLb != null) {
            return interfaceC647480PLb.LJJIJIIJIL();
        }
        return false;
    }

    @Override // X.InterfaceC20862516dg
    public final boolean j1() {
        String currentScene;
        C0PLW liveByteCastSinkService;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            currentScene = liveByteCastSinkService.getCurrentScene();
        } else {
            currentScene = null;
        }
        CopyOnWriteArrayList<LiveProByteSinkManager> copyOnWriteArrayList = LiveProByteSinkManager.LJIIIIZZ;
        if (C0PLS.LIZIZ(UGCMonitor.TYPE_VIDEO) != null && Intrinsics.areEqual(currentScene, "douyin_camera")) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20862516dg
    public final boolean LJJIIJ(String str) {
        InterfaceC647480PLb interfaceC647480PLb = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
        if (interfaceC647480PLb != null) {
            return interfaceC647480PLb.LJJIIJ("pk");
        }
        return false;
    }
}
