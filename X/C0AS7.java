package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.BaseSearchBar;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalsSearchBar__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AS7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AS7 {
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0ASA, com.bytedance.android.livesdk.chatroom.interact.model.BaseSearchBar] */
    public static C0ASA LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ?? r2 = new BaseSearchBar() { // from class: X.0ASA
        };
        RivalsSearchBar__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RivalsSearchBar__ProtoDecoder.meta_bg_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            r2.backgroundImage = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RivalsSearchBar__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            r2.content = (String) dataNode.get(interfaceC21252217zR2);
        }
        return r2;
    }
}
