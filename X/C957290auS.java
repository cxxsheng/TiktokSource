package X;

import com.bytedance.android.live.base.model.user.ProfileTextFormat;
import com.bytedance.android.live.base.model.user.ProfileTextPieceString;
import com.bytedance.android.live.base.model.user.ProfileTextPieceString__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957290auS {
    public static ProfileTextPieceString LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileTextPieceString profileTextPieceString = new ProfileTextPieceString();
        ProfileTextPieceString__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileTextPieceString__ProtoDecoder.meta_format;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileTextPieceString.format = (ProfileTextFormat) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileTextPieceString__ProtoDecoder.meta_string_value;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileTextPieceString.value = (String) dataNode.get(interfaceC21252217zR2);
        }
        return profileTextPieceString;
    }
}
