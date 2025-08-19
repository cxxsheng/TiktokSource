package X;

import com.bytedance.android.livesdkapi.depend.model.live.InteractOpenExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGL {
    public static InterfaceC21248117ym LIZIZ() {
        return InteractOpenExtra__ProtoDecoder.META;
    }

    public static C0AGM LIZ(FlexDataNode dataNode) {
        Map<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AGM c0agm = new C0AGM();
        InteractOpenExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InteractOpenExtra__ProtoDecoder.meta_debug_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (c0agm.LIZ == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return c0agm;
        }
        c0agm.LIZ = linkedHashMap;
        return c0agm;
    }
}
