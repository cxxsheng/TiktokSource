package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.gift.relay.model.GiftRelayInfo_GiftRelayRule__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267130ASe {
    public static C267140ASf LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C267140ASf c267140ASf = new C267140ASf();
        GiftRelayInfo_GiftRelayRule__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GiftRelayInfo_GiftRelayRule__ProtoDecoder.meta_desc_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            c267140ASf.LJ = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GiftRelayInfo_GiftRelayRule__ProtoDecoder.meta_group;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c267140ASf.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GiftRelayInfo_GiftRelayRule__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c267140ASf.LIZLLL = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GiftRelayInfo_GiftRelayRule__ProtoDecoder.meta_gift_label_icon;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c267140ASf.LJFF = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GiftRelayInfo_GiftRelayRule__ProtoDecoder.meta_gap_desc;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c267140ASf.LIZ = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = GiftRelayInfo_GiftRelayRule__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c267140ASf.LIZJ = ((Long) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        return c267140ASf;
    }
}
