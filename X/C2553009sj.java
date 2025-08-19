package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.RoomMessageGiftExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2553009sj {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomMessageGiftExtra__ProtoDecoder.META;
    }

    public static C2553109sk LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2553109sk c2553109sk = new C2553109sk();
        RoomMessageGiftExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomMessageGiftExtra__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2553109sk.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomMessageGiftExtra__ProtoDecoder.meta_gift_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2553109sk.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomMessageGiftExtra__ProtoDecoder.meta_gift_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2553109sk.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).toString();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomMessageGiftExtra__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2553109sk.LIZLLL = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomMessageGiftExtra__ProtoDecoder.meta_webp_image;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2553109sk.LJ = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomMessageGiftExtra__ProtoDecoder.meta_group_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2553109sk.LJFF = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomMessageGiftExtra__ProtoDecoder.meta_client_gift_source;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2553109sk.LJI = ((Integer) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RoomMessageGiftExtra__ProtoDecoder.meta_describe;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2553109sk.LJII = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = RoomMessageGiftExtra__ProtoDecoder.meta_diamond_count;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2553109sk.LJIIIIZZ = ((Long) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        return c2553109sk;
    }
}
