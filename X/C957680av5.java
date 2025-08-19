package X;

import com.bytedance.android.live.base.model.user.ProfileImageFormat;
import com.bytedance.android.live.base.model.user.ProfileImageFormat__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0av5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957680av5 {
    public static ProfileImageFormat LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileImageFormat profileImageFormat = new ProfileImageFormat();
        ProfileImageFormat__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileImageFormat__ProtoDecoder.meta_is_image_fillet;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileImageFormat.isImageFillet = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileImageFormat__ProtoDecoder.meta_image_fillet;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileImageFormat.imageRadius = ((Float) dataNode.get(interfaceC21252217zR2)).floatValue();
        }
        return profileImageFormat;
    }
}
