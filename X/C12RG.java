package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12RG, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RG {
    public static C12RH LIZIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return C12RH.LJIIJ.get(type);
    }

    public static C12RH LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ConcurrentHashMap<String, C12RH> concurrentHashMap = C12RH.LJIIJ;
        C12RH c12rh = concurrentHashMap.get(type);
        if (c12rh == null) {
            C12RH c12rh2 = new C12RH(type);
            concurrentHashMap.put(type, c12rh2);
            return c12rh2;
        }
        return c12rh;
    }

    public static void LIZJ(final boolean z) {
        Iterator<Map.Entry<String, C12RH>> it = C12RH.LJIIJ.entrySet().iterator();
        while (it.hasNext()) {
            final C12RH value = it.next().getValue();
            value.LJFF = false;
            value.LJIIIIZZ.post(new Runnable() { // from class: X.12RK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    QmiHandler.removeCallbacksAndMessages2(value.LJIIIIZZ, null);
                    if (z) {
                        C12RH c12rh = value;
                        C19797812Rh c19797812Rh = c12rh.LJI;
                        if (c19797812Rh != null) {
                            WorldTechMonitor.LIZ.perfStatistics(c12rh.LIZ, c19797812Rh);
                        }
                        C12RH.LJIIJ.remove(value.LIZ);
                    }
                    value.LJIIIZ = null;
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stop: ");
                    sb.append(value.LIZ);
                    sb.append(", perfData: ");
                    sb.append(value.LJI);
                    LogUtil.LIZ("WorldPerfMonitor", StringBuilderCache.release(sb));
                }
            });
        }
        C12RH.LJIIJ.clear();
    }
}
