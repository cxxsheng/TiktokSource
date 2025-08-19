package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.Feature__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NFA;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s91, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619800s91 {
    public static C1619810s92 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619810s92 c1619810s92 = new C1619810s92();
        Feature__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Feature__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619810s92.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = Feature__ProtoDecoder.meta_feature_source;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1619810s92.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = Feature__ProtoDecoder.meta_feature_timeliness;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1619810s92.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = Feature__ProtoDecoder.meta_refresh_interval;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1619810s92.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = Feature__ProtoDecoder.meta_feature_value;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c1619810s92.LJ = (C1620580sAH) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = Feature__ProtoDecoder.meta_feature_type;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c1619810s92.LJFF = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = Feature__ProtoDecoder.meta_nfa_info;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c1619810s92.LJI = (NFA) dataNode.get(interfaceC21252217zR7);
        }
        return c1619810s92;
    }
}
