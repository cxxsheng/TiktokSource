package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.071v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18384071v extends AbstractC1943307ca {
    @Override // X.AbstractC1943307ca, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1943307ca
    public final Map<String, String> Ig() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_replay", "0"));
    }

    @Override // X.AbstractC1943307ca
    public final WRDSManager Kg(DataCenter dataCenter) {
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI == null) {
            return null;
        }
        return c07jvLJIJI.LJJIFFI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1943307ca
    public final InterfaceC1702406ep<InterfaceC1607800rpf> Jg(DataCenter dataCenter) {
        InterfaceC1702406ep interfaceC1702406epLJJIIJZLJL;
        InterfaceC1702406ep interfaceC1702406epSl1;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null) {
            interfaceC1702406epLJJIIJZLJL = c07jvLJIJI.LJJIIJZLJL();
        } else {
            interfaceC1702406epLJJIIJZLJL = null;
        }
        if ((interfaceC1702406epLJJIIJZLJL instanceof InterfaceC1702406ep) && interfaceC1702406epLJJIIJZLJL != null) {
            return interfaceC1702406epLJJIIJZLJL;
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null) {
            interfaceC1702406epSl1 = replayDataContextLIZIZ.sl1();
        } else {
            interfaceC1702406epSl1 = null;
        }
        if (!(interfaceC1702406epSl1 instanceof InterfaceC1702406ep)) {
            return null;
        }
        return interfaceC1702406epSl1;
    }

    @Override // X.AbstractC1943307ca
    public final void Lg(String name, String eventType, Map map) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        AnonymousClass0701.LJIIJJI().LJIILL(name, "live", eventType, "live_detail", MapsKt__MapsKt.toMap(map));
    }
}
