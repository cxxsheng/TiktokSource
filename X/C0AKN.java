package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKN {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveNearbyTVInfo__ProtoDecoder.META;
    }

    public static LiveNearbyTVInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LiveNearbyTVInfo liveNearbyTVInfo = new LiveNearbyTVInfo();
        ((ReflectiveFlexDataNode) liveNearbyTVInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        LiveNearbyTVInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveNearbyTVInfo__ProtoDecoder.meta_state_desc;
        if (dataNode.contains(interfaceC21252217zR)) {
            liveNearbyTVInfo.statesDesc = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveNearbyTVInfo__ProtoDecoder.meta_is_idle;
        if (dataNode.contains(interfaceC21252217zR2)) {
            liveNearbyTVInfo.isIdle = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return liveNearbyTVInfo;
    }
}
