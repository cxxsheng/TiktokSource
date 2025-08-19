package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager;
import com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalCameraService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLN, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLN {
    public static LiveExternalByteSinkManager LIZ() {
        Iterator<LiveExternalByteSinkManager> it = LiveExternalByteSinkManager.LJIILLIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            LiveExternalByteSinkManager next = it.next();
            if (Intrinsics.areEqual(next.LIZ, "broadcast_page")) {
                ALogger.i("LiveExternalByteSinkManager", "has broadcast manager");
                return next;
            }
        }
        ALogger.i("LiveExternalByteSinkManager", "not has broadcast manager");
        return null;
    }

    public static boolean LIZIZ() {
        LiveExternalByteSinkManager.LJIIZILJ = "external_camera";
        if (Intrinsics.areEqual("external_camera", "external_camera") && !C06KB.LIZ.getValue().LIZLLL()) {
            return false;
        }
        if (!ServiceManager.LJFF(C0PLK.class)) {
            ServiceManager.registerService(C0PLK.class, new LiveExternalCameraService());
        }
        if (!ServiceManager.LJFF(InterfaceC312150C5i.class)) {
            ServiceManager.registerService(InterfaceC312150C5i.class, new InterfaceC312150C5i() { // from class: X.0PLO
                @Override // X.InterfaceC312150C5i
                public final boolean LLFZ() {
                    C0PLW liveByteCastSinkService;
                    IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                    if (iBroadcastService == null || (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) == null) {
                        return false;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(liveByteCastSinkService.getCurrentScene(), "external_camera");
                    if (!C06KB.LIZ.getValue().LIZJ() || !liveByteCastSinkService.isConnected() || !zAreEqual) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC312150C5i
                public final boolean isConnected() {
                    C0PLW liveByteCastSinkService;
                    IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                    if (iBroadcastService == null || (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) == null) {
                        return false;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(liveByteCastSinkService.getCurrentScene(), "external_camera");
                    if (!C06KB.LIZ.getValue().LIZLLL() || !liveByteCastSinkService.isConnected() || !zAreEqual) {
                        return false;
                    }
                    return true;
                }
            });
        }
        ALogger.i("LiveExternalByteSinkManager", "initService success");
        return true;
    }

    public static LiveExternalByteSinkManager LIZJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LiveExternalByteSinkManager liveExternalByteSinkManager = new LiveExternalByteSinkManager(scene);
        CopyOnWriteArrayList<LiveExternalByteSinkManager> copyOnWriteArrayList = LiveExternalByteSinkManager.LJIILLIIL;
        copyOnWriteArrayList.add(liveExternalByteSinkManager);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene: ");
        sb.append(scene);
        sb.append(", managerList = ");
        sb.append(copyOnWriteArrayList.size());
        ALogger.i("LiveExternalByteSinkManager", StringBuilderCache.release(sb));
        return liveExternalByteSinkManager;
    }
}
