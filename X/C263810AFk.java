package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.BurstInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263810AFk {
    public static InterfaceC21248117ym LIZIZ() {
        return BurstInfo__ProtoDecoder.META;
    }

    public static C263800AFj LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C263800AFj c263800AFj = new C263800AFj();
        BurstInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BurstInfo__ProtoDecoder.meta_burst_time_remain_seconds;
        if (dataNode.contains(interfaceC21252217zR)) {
            c263800AFj.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BurstInfo__ProtoDecoder.meta_property_definition_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c263800AFj.LIZJ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BurstInfo__ProtoDecoder.meta_multiple;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c263800AFj.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BurstInfo__ProtoDecoder.meta_property_icon;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c263800AFj.LIZLLL = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return c263800AFj;
    }
}
