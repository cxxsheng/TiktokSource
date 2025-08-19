package X;

import com.bytedance.android.livesdk.chatroom.model.NotifyHighlightContent;
import com.bytedance.android.livesdk.chatroom.model.NotifyHighlightContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09d7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2456209d7 {
    public static InterfaceC21248117ym LIZIZ() {
        return NotifyHighlightContent__ProtoDecoder.META;
    }

    public static NotifyHighlightContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        NotifyHighlightContent notifyHighlightContent = new NotifyHighlightContent();
        NotifyHighlightContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = NotifyHighlightContent__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            notifyHighlightContent.content = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = NotifyHighlightContent__ProtoDecoder.meta_need_high_light;
        if (dataNode.contains(interfaceC21252217zR2)) {
            notifyHighlightContent.needHighlight = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return notifyHighlightContent;
    }
}
