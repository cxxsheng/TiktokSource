package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.GradeIcon__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264150AGs {
    public static InterfaceC21248117ym LIZIZ() {
        return GradeIcon__ProtoDecoder.META;
    }

    public static C264160AGt LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C264160AGt c264160AGt = new C264160AGt();
        GradeIcon__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GradeIcon__ProtoDecoder.meta_icon_diamond;
        if (dataNode.contains(interfaceC21252217zR)) {
            c264160AGt.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GradeIcon__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c264160AGt.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GradeIcon__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c264160AGt.LIZJ = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GradeIcon__ProtoDecoder.meta_level_str;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c264160AGt.LIZ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c264160AGt;
    }
}
