package X;

import com.bytedance.android.livesdkapi.depend.model.live.TeamTask__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMY {
    public static InterfaceC21248117ym LIZIZ() {
        return TeamTask__ProtoDecoder.META;
    }

    public static C0AMZ LIZ(FlexDataNode dataNode) {
        Map<String, C0AND> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AMZ c0amz = new C0AMZ();
        TeamTask__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TeamTask__ProtoDecoder.meta_config;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0amz.LIZ = (C0AMV) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TeamTask__ProtoDecoder.meta_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR2);
        } else {
            if (c0amz.LIZIZ == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return c0amz;
        }
        c0amz.LIZIZ = linkedHashMap;
        return c0amz;
    }
}
