package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ProfileImageFormat;
import com.bytedance.android.live.base.model.user.ProfileTextPieceImage;
import com.bytedance.android.live.base.model.user.ProfileTextPieceImage__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957310auU {
    public static ProfileTextPieceImage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileTextPieceImage profileTextPieceImage = new ProfileTextPieceImage();
        ProfileTextPieceImage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileTextPieceImage__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileTextPieceImage.imageModel = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileTextPieceImage__ProtoDecoder.meta_image_format;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileTextPieceImage.imageFormat = (ProfileImageFormat) dataNode.get(interfaceC21252217zR2);
        }
        return profileTextPieceImage;
    }
}
