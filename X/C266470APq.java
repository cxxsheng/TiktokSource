package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.RoomOwner__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266470APq {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomOwner__ProtoDecoder.META;
    }

    public static C266480APr LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266480APr c266480APr = new C266480APr();
        RoomOwner__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomOwner__ProtoDecoder.meta_right_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266480APr.LIZLLL = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomOwner__ProtoDecoder.meta_left_color;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266480APr.LIZJ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomOwner__ProtoDecoder.meta_brand_store_title;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266480APr.LJFF = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomOwner__ProtoDecoder.meta_sub_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c266480APr.LIZIZ = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomOwner__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c266480APr.LIZ = (IImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomOwner__ProtoDecoder.meta_anchor_industry_type;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c266480APr.LJ = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        return c266480APr;
    }
}
