package X;

import com.bytedance.android.live.base.model.Category__ProtoDecoder;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AG2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AG2 {
    public static InterfaceC21248117ym LIZIZ() {
        return Category__ProtoDecoder.META;
    }

    public static C0AG3 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AG3 c0ag3 = new C0AG3();
        Category__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Category__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ag3.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = Category__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ag3.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = Category__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ag3.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = Category__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ag3.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c0ag3;
    }
}
