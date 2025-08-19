package X;

import com.bytedance.android.livesdkapi.depend.model.live.LivePlayTagInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGZ {
    public static InterfaceC21248117ym LIZIZ() {
        return LivePlayTagInfo__ProtoDecoder.META;
    }

    public static C263970AGa LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C263970AGa c263970AGa = new C263970AGa();
        LivePlayTagInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LivePlayTagInfo__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            c263970AGa.LIZIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LivePlayTagInfo__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c263970AGa.LIZJ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LivePlayTagInfo__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c263970AGa.LIZLLL = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c263970AGa;
    }
}
