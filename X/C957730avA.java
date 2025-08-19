package X;

import com.bytedance.android.live.base.model.user.SaasBaseInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0avA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957730avA {
    public static C957720av9 LIZ(FlexDataNode dataNode) {
        Map<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C957720av9 c957720av9 = new C957720av9();
        SaasBaseInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SaasBaseInfo__ProtoDecoder.meta_host_nickname;
        if (dataNode.contains(interfaceC21252217zR)) {
            c957720av9.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = SaasBaseInfo__ProtoDecoder.meta_xigua_uid;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c957720av9.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = SaasBaseInfo__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR3);
        } else {
            if (c957720av9.LIZJ == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return c957720av9;
        }
        c957720av9.LIZJ = linkedHashMap;
        return c957720av9;
    }
}
