package X;

import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.livesdkapi.message.TextPieceGift;
import com.bytedance.android.livesdkapi.message.TextPieceHeart;
import com.bytedance.android.livesdkapi.message.TextPieceImage;
import com.bytedance.android.livesdkapi.message.TextPiecePatternRef;
import com.bytedance.android.livesdkapi.message.TextPieceUser;
import com.bytedance.android.livesdkapi.message.TextPiece__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266000ANv {
    public static InterfaceC21248117ym LIZIZ() {
        return TextPiece__ProtoDecoder.META;
    }

    public static TextPiece LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TextPiece textPiece = new TextPiece();
        ((ReflectiveFlexDataNode) textPiece.getDataNode()).setupFieldValueMapFrom(dataNode);
        TextPiece__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TextPiece__ProtoDecoder.meta_string_value;
        if (dataNode.contains(interfaceC21252217zR)) {
            textPiece.stringValue = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TextPiece__ProtoDecoder.meta_gift_value;
        if (dataNode.contains(interfaceC21252217zR2)) {
            textPiece.giftValue = (TextPieceGift) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TextPiece__ProtoDecoder.meta_image_value;
        if (dataNode.contains(interfaceC21252217zR3)) {
            textPiece.imageValue = (TextPieceImage) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TextPiece__ProtoDecoder.meta_value_ref;
        if (dataNode.contains(interfaceC21252217zR4)) {
            textPiece.refKey = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TextPiece__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR5)) {
            textPiece.type = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = TextPiece__ProtoDecoder.meta_pattern_ref_value;
        if (dataNode.contains(interfaceC21252217zR6)) {
            textPiece.patternRefValue = (TextPiecePatternRef) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = TextPiece__ProtoDecoder.meta_heart_value;
        if (dataNode.contains(interfaceC21252217zR7)) {
            textPiece.heartValue = (TextPieceHeart) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = TextPiece__ProtoDecoder.meta_user_value;
        if (dataNode.contains(interfaceC21252217zR8)) {
            textPiece.userValue = (TextPieceUser) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = TextPiece__ProtoDecoder.meta_format;
        if (dataNode.contains(interfaceC21252217zR9)) {
            textPiece.format = (TextFormat) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = TextPiece__ProtoDecoder.meta_schema_key;
        if (dataNode.contains(interfaceC21252217zR10)) {
            textPiece.schemaKey = (String) dataNode.get(interfaceC21252217zR10);
        }
        return textPiece;
    }
}
