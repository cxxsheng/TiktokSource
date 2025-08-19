package X;

import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.android.live.base.model.user.ProfileTagContent_BgColor__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ats, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956930ats {
    public static ProfileTagContent.BgColor LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileTagContent.BgColor bgColor = new ProfileTagContent.BgColor();
        ProfileTagContent_BgColor__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileTagContent_BgColor__ProtoDecoder.meta_bg_color_start;
        if (dataNode.contains(interfaceC21252217zR)) {
            bgColor.bgColorStart = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileTagContent_BgColor__ProtoDecoder.meta_bg_color_end;
        if (dataNode.contains(interfaceC21252217zR2)) {
            bgColor.bgColorEnd = (String) dataNode.get(interfaceC21252217zR2);
        }
        return bgColor;
    }
}
