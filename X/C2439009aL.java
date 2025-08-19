package X;

import com.bytedance.android.livesdk.message.model.ag.StatsParam;
import com.bytedance.android.livesdk.message.model.ag.StatsParam__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09aL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2439009aL {
    public static InterfaceC21248117ym LIZIZ() {
        return StatsParam__ProtoDecoder.META;
    }

    public static StatsParam LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        StatsParam statsParam = new StatsParam();
        StatsParam__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = StatsParam__ProtoDecoder.meta_ep_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            statsParam.ep_id = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = StatsParam__ProtoDecoder.meta_sec_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            statsParam.sec_id = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = StatsParam__ProtoDecoder.meta_r_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            statsParam.r_id = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return statsParam;
    }
}
