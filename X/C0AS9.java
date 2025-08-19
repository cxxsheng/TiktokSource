package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.RecommendSearchBar__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AS9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AS9 {
    public static C0AS8 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AS8 c0as8 = new C0AS8();
        RecommendSearchBar__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RecommendSearchBar__ProtoDecoder.meta_tab_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0as8.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RecommendSearchBar__ProtoDecoder.meta_bg_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0as8.backgroundImage = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RecommendSearchBar__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0as8.content = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c0as8;
    }
}
