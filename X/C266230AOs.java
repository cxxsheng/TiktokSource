package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.gift.ExhibitionGiftStruct__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266230AOs {
    public static InterfaceC21248117ym LIZIZ() {
        return ExhibitionGiftStruct__ProtoDecoder.META;
    }

    public static C266240AOt LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266240AOt c266240AOt = new C266240AOt();
        ExhibitionGiftStruct__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ExhibitionGiftStruct__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266240AOt.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ExhibitionGiftStruct__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266240AOt.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ExhibitionGiftStruct__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266240AOt.LIZJ = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ExhibitionGiftStruct__ProtoDecoder.meta_diamond_count;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c266240AOt.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ExhibitionGiftStruct__ProtoDecoder.meta_unlighted_image;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c266240AOt.LJ = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        return c266240AOt;
    }
}
