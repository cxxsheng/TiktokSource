package X;

import com.bytedance.android.livesdkapi.message.TextPiecePatternRef;
import com.bytedance.android.livesdkapi.message.TextPiecePatternRef__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265990ANu {
    public static InterfaceC21248117ym LIZIZ() {
        return TextPiecePatternRef__ProtoDecoder.META;
    }

    public static TextPiecePatternRef LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TextPiecePatternRef textPiecePatternRef = new TextPiecePatternRef();
        ((ReflectiveFlexDataNode) textPiecePatternRef.getDataNode()).setupFieldValueMapFrom(dataNode);
        TextPiecePatternRef__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TextPiecePatternRef__ProtoDecoder.meta_key;
        if (dataNode.contains(interfaceC21252217zR)) {
            textPiecePatternRef.key = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TextPiecePatternRef__ProtoDecoder.meta_default_pattern;
        if (dataNode.contains(interfaceC21252217zR2)) {
            textPiecePatternRef.defaultPattern = (String) dataNode.get(interfaceC21252217zR2);
        }
        return textPiecePatternRef;
    }
}
