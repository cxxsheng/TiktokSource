package X;

import com.bytedance.android.live.base.model.user.AuthorReputation;
import com.bytedance.android.live.base.model.user.ProfileText;
import com.bytedance.android.live.base.model.user.WindowHeaderInfo;
import com.bytedance.android.live.base.model.user.WindowHeaderInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0au8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957090au8 {
    public static WindowHeaderInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        WindowHeaderInfo windowHeaderInfo = new WindowHeaderInfo();
        WindowHeaderInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WindowHeaderInfo__ProtoDecoder.meta_window_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            windowHeaderInfo.windowName = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WindowHeaderInfo__ProtoDecoder.meta_reputation;
        if (dataNode.contains(interfaceC21252217zR2)) {
            windowHeaderInfo.reputation = (AuthorReputation) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = WindowHeaderInfo__ProtoDecoder.meta_window_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            windowHeaderInfo.windowUrl = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = WindowHeaderInfo__ProtoDecoder.meta_jump_guide_info;
        if (dataNode.contains(interfaceC21252217zR4)) {
            windowHeaderInfo.jumpGuideInfo = (ProfileText) dataNode.get(interfaceC21252217zR4);
        }
        return windowHeaderInfo;
    }
}
