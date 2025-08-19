package X;

import com.bytedance.android.livesdkapi.message.PatternRef;
import com.bytedance.android.livesdkapi.message.TextPieceGift;
import com.bytedance.android.livesdkapi.message.TextPieceGift__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265980ANt {
    public static InterfaceC21248117ym LIZIZ() {
        return TextPieceGift__ProtoDecoder.META;
    }

    public static TextPieceGift LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TextPieceGift textPieceGift = new TextPieceGift();
        ((ReflectiveFlexDataNode) textPieceGift.getDataNode()).setupFieldValueMapFrom(dataNode);
        TextPieceGift__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TextPieceGift__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            textPieceGift.giftId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TextPieceGift__ProtoDecoder.meta_name_ref;
        if (dataNode.contains(interfaceC21252217zR2)) {
            textPieceGift.nameRef = (PatternRef) dataNode.get(interfaceC21252217zR2);
        }
        return textPieceGift;
    }
}
