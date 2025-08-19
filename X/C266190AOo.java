package X;

import com.bytedance.android.live.base.model.gift.ExhibitionGiftItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266190AOo {
    public static InterfaceC21248117ym LIZIZ() {
        return ExhibitionGiftItem__ProtoDecoder.META;
    }

    public static C266200AOp LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266200AOp c266200AOp = new C266200AOp();
        ExhibitionGiftItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ExhibitionGiftItem__ProtoDecoder.meta_gift;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266200AOp.LIZ = (C266240AOt) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ExhibitionGiftItem__ProtoDecoder.meta_lighted_threshold;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266200AOp.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ExhibitionGiftItem__ProtoDecoder.meta_received_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266200AOp.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ExhibitionGiftItem__ProtoDecoder.meta_is_lighted;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c266200AOp.LIZLLL = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ExhibitionGiftItem__ProtoDecoder.meta_naming_user;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c266200AOp.LJ = (C266180AOn) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ExhibitionGiftItem__ProtoDecoder.meta_advanced_task;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c266200AOp.LJFF = (C260860A4b) dataNode.get(interfaceC21252217zR6);
        }
        return c266200AOp;
    }
}
