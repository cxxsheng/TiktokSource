package X;

import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin_TagUI__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0av7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957700av7 {
    public static ProfileCustomSkin.TagUI LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileCustomSkin.TagUI tagUI = new ProfileCustomSkin.TagUI();
        ProfileCustomSkin_TagUI__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileCustomSkin_TagUI__ProtoDecoder.meta_word_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            tagUI.wordColor = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileCustomSkin_TagUI__ProtoDecoder.meta_background_color;
        if (dataNode.contains(interfaceC21252217zR2)) {
            tagUI.backgroundColor = (String) dataNode.get(interfaceC21252217zR2);
        }
        return tagUI;
    }
}
