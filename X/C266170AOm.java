package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.gift.ExhibitionUser__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266170AOm {
    public static InterfaceC21248117ym LIZIZ() {
        return ExhibitionUser__ProtoDecoder.META;
    }

    public static C266180AOn LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266180AOn c266180AOn = new C266180AOn();
        ExhibitionUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ExhibitionUser__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266180AOn.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ExhibitionUser__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266180AOn.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ExhibitionUser__ProtoDecoder.meta_user_id_str;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266180AOn.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ExhibitionUser__ProtoDecoder.meta_open_id_str;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c266180AOn.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ExhibitionUser__ProtoDecoder.meta_nickname;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c266180AOn.LJ = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ExhibitionUser__ProtoDecoder.meta_avatar;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c266180AOn.LJFF = (ImageModel) dataNode.get(interfaceC21252217zR6);
        }
        return c266180AOn;
    }
}
