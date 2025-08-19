package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.model.LuckyBoxRushResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASW {
    public static C0ASX LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ASX c0asx = new C0ASX();
        LuckyBoxRushResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LuckyBoxRushResult__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0asx.LIZLLL = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LuckyBoxRushResult__ProtoDecoder.meta_expired;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0asx.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LuckyBoxRushResult__ProtoDecoder.meta_gift_guide;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0asx.LJIIIZ = (C0ASZ) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LuckyBoxRushResult__ProtoDecoder.meta_succeed;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0asx.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LuckyBoxRushResult__ProtoDecoder.meta_cash_count;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0asx.LJFF = ((Long) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LuckyBoxRushResult__ProtoDecoder.meta_gift_name;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0asx.LJIIIIZZ = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LuckyBoxRushResult__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0asx.LJII = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LuckyBoxRushResult__ProtoDecoder.meta_diamond_count;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c0asx.LJ = ((Long) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LuckyBoxRushResult__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c0asx.LIZJ = (ImageModel) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = LuckyBoxRushResult__ProtoDecoder.meta_box_type;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c0asx.LJI = ((Integer) dataNode.get(interfaceC21252217zR10)).intValue();
        }
        return c0asx;
    }
}
