package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.message.TextPieceUser;
import com.bytedance.android.livesdkapi.message.TextPieceUser__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266040ANz {
    public static InterfaceC21248117ym LIZIZ() {
        return TextPieceUser__ProtoDecoder.META;
    }

    public static TextPieceUser LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TextPieceUser textPieceUser = new TextPieceUser();
        ((ReflectiveFlexDataNode) textPieceUser.getDataNode()).setupFieldValueMapFrom(dataNode);
        TextPieceUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TextPieceUser__ProtoDecoder.meta_left_additional_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            textPieceUser.leftAdditionalContent = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TextPieceUser__ProtoDecoder.meta_with_colon;
        if (dataNode.contains(interfaceC21252217zR2)) {
            textPieceUser.withColon = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TextPieceUser__ProtoDecoder.meta_self_show_real_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            textPieceUser.selfShowRealName = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TextPieceUser__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR4)) {
            textPieceUser.user = (IBaseUser) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TextPieceUser__ProtoDecoder.meta_right_additional_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            textPieceUser.rightAdditionalContent = (String) dataNode.get(interfaceC21252217zR5);
        }
        return textPieceUser;
    }
}
