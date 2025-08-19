package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventureCardInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventureCardInfo__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventureFont;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265350ALi {
    public static InterfaceC21248117ym LIZIZ() {
        return AdventureCardInfo__ProtoDecoder.META;
    }

    public static AdventureCardInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AdventureCardInfo adventureCardInfo = new AdventureCardInfo();
        ((ReflectiveFlexDataNode) adventureCardInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        AdventureCardInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AdventureCardInfo__ProtoDecoder.meta_card_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            adventureCardInfo.cardId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AdventureCardInfo__ProtoDecoder.meta_card_unique_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            adventureCardInfo.cardUniqueId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AdventureCardInfo__ProtoDecoder.meta_card_unique_id_str;
        if (dataNode.contains(interfaceC21252217zR3)) {
            adventureCardInfo.cardUniqueIdStr = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AdventureCardInfo__ProtoDecoder.meta_from_stage_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            adventureCardInfo.fromStageId = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AdventureCardInfo__ProtoDecoder.meta_background;
        if (dataNode.contains(interfaceC21252217zR5)) {
            adventureCardInfo.background = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AdventureCardInfo__ProtoDecoder.meta_pair_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            adventureCardInfo.pairId = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = AdventureCardInfo__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR7)) {
            adventureCardInfo.title = (AdventureFont) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = AdventureCardInfo__ProtoDecoder.meta_timestamp;
        if (dataNode.contains(interfaceC21252217zR8)) {
            adventureCardInfo.timestamp = (AdventureFont) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = AdventureCardInfo__ProtoDecoder.meta_paired_user_nickname_color;
        if (dataNode.contains(interfaceC21252217zR9)) {
            adventureCardInfo.nickNameColor = (String) dataNode.get(interfaceC21252217zR9);
        }
        return adventureCardInfo;
    }
}
