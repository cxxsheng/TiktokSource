package X;

import com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLS {
    public static boolean LIZ() {
        boolean z;
        if (new SSettingKey<Boolean>() { // from class: X.0Oq0
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && new SSettingKey<Boolean>() { // from class: X.0OqK
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        boolean zLIZ = NewStartLiveFragmentConfig.LIZ(null);
        if (z && zLIZ) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (!LIZ()) {
            ALogger.i("LiveProByteSinkManager", "LIVE_LIVEPRO_DUAL_DEVICE_ENTRANCE_ENABLE: false");
            return false;
        }
        if (!ServiceManager.LJFF(InterfaceC647480PLb.class)) {
            ServiceManager.registerService(InterfaceC647480PLb.class, new C0PMD());
        }
        if (!ServiceManager.LJFF(InterfaceC20862516dg.class)) {
            ServiceManager.registerService(InterfaceC20862516dg.class, new C0PLT());
        }
        ALogger.i("LiveProByteSinkManager", "initService success");
        return true;
    }

    public static LiveProByteSinkManager LIZIZ(String liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        if (UGCMonitor.TYPE_VIDEO.equals(liveMode)) {
            Iterator<LiveProByteSinkManager> it = LiveProByteSinkManager.LJIIIIZZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                LiveProByteSinkManager next = it.next();
                if (Intrinsics.areEqual(next.LIZ, "broadcast_page")) {
                    ALogger.i("LiveProByteSinkManager", "has broadcast manager");
                    return next;
                }
            }
            ALogger.i("LiveProByteSinkManager", "not has broadcast manager");
            return null;
        }
        return null;
    }

    public static LiveProByteSinkManager LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LiveProByteSinkManager liveProByteSinkManager = new LiveProByteSinkManager(scene);
        CopyOnWriteArrayList<LiveProByteSinkManager> copyOnWriteArrayList = LiveProByteSinkManager.LJIIIIZZ;
        copyOnWriteArrayList.add(liveProByteSinkManager);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene: ");
        sb.append(scene);
        sb.append(", managerList = ");
        sb.append(copyOnWriteArrayList.size());
        ALogger.i("LiveProByteSinkManager", StringBuilderCache.release(sb));
        return liveProByteSinkManager;
    }
}
