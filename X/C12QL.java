package X;

import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12QL, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12QL {
    public static final C12QL LIZ = new C12QL();

    public final void LIZIZ(Map map) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("pageName", "world_loading"));
        if (map != null) {
            mapMutableMapOf.put("props", map);
        }
        LIZ("changePage", mapMutableMapOf, null);
    }

    public final void LIZLLL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZ("engineLaunchFail", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)), null);
    }

    public final void LJ(int i) {
        LIZ("notifyDeviceDowngrade", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("level", Integer.valueOf(i))), null);
    }

    public final void onContainerLifeEvent(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ("onContainerLifeEvent", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event", event)), null);
    }

    public final void LIZJ(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ("engineEvent", MapsKt__MapsKt.mapOf(TuplesKt.to("event", event), TuplesKt.to("data", str)), null);
    }

    public static void LIZ(String target, Map map, VBridgeCallback vBridgeCallback) {
        Intrinsics.checkNotNullParameter(target, "target");
        VBridgeManager.call(VBridgeManager.TUNNEL_FE, target, map, vBridgeCallback);
    }

    public static void LJFF(float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        LIZ("onCloudGameStutter", MapsKt__MapsKt.mapOf(TuplesKt.to("fps", Float.valueOf(f)), TuplesKt.to("delay_time", Float.valueOf(f2)), TuplesKt.to("block_time", Float.valueOf(f3))), null);
    }
}
