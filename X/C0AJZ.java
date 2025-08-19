package X;

import com.bytedance.android.livesdkapi.message.TextPieceHeart;
import com.bytedance.android.livesdkapi.message.TextPieceHeart__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJZ {
    public static InterfaceC21248117ym LIZIZ() {
        return TextPieceHeart__ProtoDecoder.META;
    }

    public static TextPieceHeart LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TextPieceHeart textPieceHeart = new TextPieceHeart();
        ((ReflectiveFlexDataNode) textPieceHeart.getDataNode()).setupFieldValueMapFrom(dataNode);
        TextPieceHeart__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TextPieceHeart__ProtoDecoder.meta_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            textPieceHeart.color = (String) dataNode.get(interfaceC21252217zR);
        }
        return textPieceHeart;
    }
}
