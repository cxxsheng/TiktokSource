package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.message.TextPieceImage;
import com.bytedance.android.livesdkapi.message.TextPieceImage__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266010ANw {
    public static InterfaceC21248117ym LIZIZ() {
        return TextPieceImage__ProtoDecoder.META;
    }

    public static TextPieceImage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TextPieceImage textPieceImage = new TextPieceImage();
        ((ReflectiveFlexDataNode) textPieceImage.getDataNode()).setupFieldValueMapFrom(dataNode);
        TextPieceImage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TextPieceImage__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            textPieceImage.imageModel = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TextPieceImage__ProtoDecoder.meta_scaling_rate;
        if (dataNode.contains(interfaceC21252217zR2)) {
            textPieceImage.scalingRate = ((Float) dataNode.get(interfaceC21252217zR2)).floatValue();
        }
        return textPieceImage;
    }
}
