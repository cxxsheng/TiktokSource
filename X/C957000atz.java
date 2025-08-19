package X;

import com.bytedance.android.live.base.model.user.LynxContainer;
import com.bytedance.android.live.base.model.user.LynxContainer__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957000atz {
    public static LynxContainer LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LynxContainer lynxContainer = new LynxContainer();
        LynxContainer__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LynxContainer__ProtoDecoder.meta_scheme;
        if (dataNode.contains(interfaceC21252217zR)) {
            lynxContainer.scheme = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LynxContainer__ProtoDecoder.meta_extra_json;
        if (dataNode.contains(interfaceC21252217zR2)) {
            lynxContainer.extraJson = (String) dataNode.get(interfaceC21252217zR2);
        }
        return lynxContainer;
    }
}
