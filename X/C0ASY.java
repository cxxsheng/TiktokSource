package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.model.LuckyBoxRushResult_GiftGuide__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASY {
    public static C0ASZ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ASZ c0asz = new C0ASZ();
        LuckyBoxRushResult_GiftGuide__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LuckyBoxRushResult_GiftGuide__ProtoDecoder.meta_prop_def_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0asz.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LuckyBoxRushResult_GiftGuide__ProtoDecoder.meta_gift_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0asz.LIZJ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LuckyBoxRushResult_GiftGuide__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0asz.LIZ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LuckyBoxRushResult_GiftGuide__ProtoDecoder.meta_gift_image;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0asz.LIZLLL = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LuckyBoxRushResult_GiftGuide__ProtoDecoder.meta_coin_animation;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0asz.LJFF = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LuckyBoxRushResult_GiftGuide__ProtoDecoder.meta_gift_name;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0asz.LJ = (String) dataNode.get(interfaceC21252217zR6);
        }
        return c0asz;
    }
}
