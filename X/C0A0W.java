package X;

import com.bytedance.android.livesdk.message.model.KtvUserSingingHotMessage;
import com.bytedance.android.livesdk.message.model.KtvUserSingingHotMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0W, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0W {
    public static InterfaceC21248117ym LIZIZ() {
        return KtvUserSingingHotMessage__ProtoDecoder.META;
    }

    public static KtvUserSingingHotMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        KtvUserSingingHotMessage ktvUserSingingHotMessage = new KtvUserSingingHotMessage();
        ((ReflectiveFlexDataNode) ktvUserSingingHotMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        KtvUserSingingHotMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = KtvUserSingingHotMessage__ProtoDecoder.meta_song_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            ktvUserSingingHotMessage.songId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = KtvUserSingingHotMessage__ProtoDecoder.meta_hot;
        if (dataNode.contains(interfaceC21252217zR2)) {
            ktvUserSingingHotMessage.hot = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = KtvUserSingingHotMessage__ProtoDecoder.meta_hot_level;
        if (dataNode.contains(interfaceC21252217zR3)) {
            ktvUserSingingHotMessage.hotLevel = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = KtvUserSingingHotMessage__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            ktvUserSingingHotMessage.userId = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = KtvUserSingingHotMessage__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            ktvUserSingingHotMessage.openId = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = KtvUserSingingHotMessage__ProtoDecoder.meta_hot_status;
        if (dataNode.contains(interfaceC21252217zR6)) {
            ktvUserSingingHotMessage.hotStatus = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = KtvUserSingingHotMessage__ProtoDecoder.meta_level2_threshold;
        if (dataNode.contains(interfaceC21252217zR7)) {
            ktvUserSingingHotMessage.level2_thresHold = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = KtvUserSingingHotMessage__ProtoDecoder.meta_level3_threshold;
        if (dataNode.contains(interfaceC21252217zR8)) {
            ktvUserSingingHotMessage.level3_thresHold = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = KtvUserSingingHotMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR9)) {
            ktvUserSingingHotMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR9);
        }
        return ktvUserSingingHotMessage;
    }
}
