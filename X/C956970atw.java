package X;

import com.bytedance.android.live.base.model.user.DslTemplate;
import com.bytedance.android.live.base.model.user.DslTemplate__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956970atw {
    public static DslTemplate LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        DslTemplate dslTemplate = new DslTemplate();
        DslTemplate__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DslTemplate__ProtoDecoder.meta_template;
        if (dataNode.contains(interfaceC21252217zR)) {
            dslTemplate.template = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DslTemplate__ProtoDecoder.meta_template_hash;
        if (dataNode.contains(interfaceC21252217zR2)) {
            dslTemplate.template_hash = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DslTemplate__ProtoDecoder.meta_data;
        if (dataNode.contains(interfaceC21252217zR3)) {
            dslTemplate.data = (String) dataNode.get(interfaceC21252217zR3);
        }
        return dslTemplate;
    }
}
