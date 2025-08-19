package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.model.OfficialBoxMeta__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21233117wM {
    public static C21233217wN LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C21233217wN c21233217wN = new C21233217wN();
        OfficialBoxMeta__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OfficialBoxMeta__ProtoDecoder.meta_title_desc;
        if (dataNode.contains(interfaceC21252217zR)) {
            c21233217wN.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OfficialBoxMeta__ProtoDecoder.meta_content_count_desc;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c21233217wN.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OfficialBoxMeta__ProtoDecoder.meta_animation_desc;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c21233217wN.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = OfficialBoxMeta__ProtoDecoder.meta_content_amount_desc;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c21233217wN.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = OfficialBoxMeta__ProtoDecoder.meta_before_unpack_desc;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c21233217wN.LJ = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = OfficialBoxMeta__ProtoDecoder.meta_success_unpack_desc;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c21233217wN.LJFF = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = OfficialBoxMeta__ProtoDecoder.meta_fail_unpack_desc;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c21233217wN.LJI = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = OfficialBoxMeta__ProtoDecoder.meta_ad_image;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c21233217wN.LJII = (IImageModel) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = OfficialBoxMeta__ProtoDecoder.meta_im_desc;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c21233217wN.LJIIIIZZ = (String) dataNode.get(interfaceC21252217zR9);
        }
        return c21233217wN;
    }
}
