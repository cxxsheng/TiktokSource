package X;

import com.bytedance.android.live.base.model.user.ProfileTextPiece;
import com.bytedance.android.live.base.model.user.ProfileTextPieceImage;
import com.bytedance.android.live.base.model.user.ProfileTextPieceString;
import com.bytedance.android.live.base.model.user.ProfileTextPiece__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957300auT {
    public static ProfileTextPiece LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileTextPiece profileTextPiece = new ProfileTextPiece();
        ProfileTextPiece__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileTextPiece__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileTextPiece.type = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileTextPiece__ProtoDecoder.meta_alignment;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileTextPiece.alignment = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileTextPiece__ProtoDecoder.meta_string_value;
        if (dataNode.contains(interfaceC21252217zR3)) {
            profileTextPiece.stringValue = (ProfileTextPieceString) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfileTextPiece__ProtoDecoder.meta_image_value;
        if (dataNode.contains(interfaceC21252217zR4)) {
            profileTextPiece.imageValue = (ProfileTextPieceImage) dataNode.get(interfaceC21252217zR4);
        }
        return profileTextPiece;
    }
}
