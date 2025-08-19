package X;

import com.bytedance.android.livesdk.message.model.RoomNoticeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2477009gT {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomNoticeMessage__ProtoDecoder.META;
    }

    public static C2477109gU LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2477109gU c2477109gU = new C2477109gU();
        RoomNoticeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomNoticeMessage__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2477109gU.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomNoticeMessage__ProtoDecoder.meta_review_pass;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2477109gU.b = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomNoticeMessage__ProtoDecoder.meta_intro;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2477109gU.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomNoticeMessage__ProtoDecoder.meta_notice_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2477109gU.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomNoticeMessage__ProtoDecoder.meta_review_fail_text;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2477109gU.e = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomNoticeMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2477109gU.g = (PublicAreaCommon) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomNoticeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2477109gU.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return c2477109gU;
    }
}
