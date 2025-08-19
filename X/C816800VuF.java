package X;

import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.FeedBottomModuleMonitorAB;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VuF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816800VuF {
    public static final boolean LIZ = ((Boolean) FeedBottomModuleMonitorAB.LIZ.getValue()).booleanValue();

    public static void LIZ(final String type, final Map map) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(map, "map");
        if (LIZ && !map.isEmpty()) {
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.01wv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ApmAgent.monitorEvent("feed_bottom_module_monitor", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", type))), new JSONObject(map), null);
                }
            });
        }
    }
}
