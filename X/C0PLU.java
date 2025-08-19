package X;

import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLU {
    public static boolean LIZ() {
        Boolean value = C0PLY.LIZ.getValue();
        Intrinsics.checkNotNull(value);
        return value.booleanValue();
    }

    public static boolean LIZJ() {
        if (!LIZ()) {
            ALogger.i("LiveProGameByteSinkManager", "LIVE_LIVEPRO_DUAL_DEVICE_ENTRANCE_ENABLE: false");
            return false;
        }
        if (!ServiceManager.LJFF(InterfaceC647480PLb.class)) {
            ServiceManager.registerService(InterfaceC647480PLb.class, new C0PMD());
        }
        if (!ServiceManager.LJFF(InterfaceC20862516dg.class)) {
            ServiceManager.registerService(InterfaceC20862516dg.class, new C0PLT());
        }
        ALogger.i("LiveProGameByteSinkManager", "initService success");
        return true;
    }

    public static LiveProGameByteSinkManager LIZIZ(String liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        if ("game".equals(liveMode)) {
            Iterator<LiveProGameByteSinkManager> it = LiveProGameByteSinkManager.LJIIJ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                LiveProGameByteSinkManager next = it.next();
                if (Intrinsics.areEqual(next.LIZ, "broadcast_page")) {
                    ALogger.i("LiveProGameByteSinkManager", "has broadcast manager");
                    return next;
                }
            }
            ALogger.i("LiveProGameByteSinkManager", "not has broadcast manager");
            return null;
        }
        return null;
    }

    public static LiveProGameByteSinkManager LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LiveProGameByteSinkManager liveProGameByteSinkManager = new LiveProGameByteSinkManager(scene);
        CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
        copyOnWriteArrayList.add(liveProGameByteSinkManager);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene: ");
        sb.append(scene);
        sb.append(", gameManagerList = ");
        sb.append(copyOnWriteArrayList.size());
        ALogger.i("LiveProGameByteSinkManager", StringBuilderCache.release(sb));
        return liveProGameByteSinkManager;
    }
}
