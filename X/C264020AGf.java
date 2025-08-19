package X;

import com.bytedance.android.livesdkapi.depend.model.live.im.ConsultInfo;
import com.bytedance.android.livesdkapi.depend.model.live.im.ConsultInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264020AGf {
    public static InterfaceC21248117ym LIZIZ() {
        return ConsultInfo__ProtoDecoder.META;
    }

    public static ConsultInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ConsultInfo consultInfo = new ConsultInfo();
        ConsultInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ConsultInfo__ProtoDecoder.meta_consult_role;
        if (dataNode.contains(interfaceC21252217zR)) {
            consultInfo.roles = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ConsultInfo__ProtoDecoder.meta_biz_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            consultInfo.info = (String) dataNode.get(interfaceC21252217zR2);
        }
        return consultInfo;
    }
}
