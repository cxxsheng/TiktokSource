package X;

import com.bytedance.android.livesdk.chatroom.model.NotifyHighlightContent;
import com.bytedance.android.livesdk.message.model.NotifyHighlightInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09d5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2456009d5 {
    public static InterfaceC21248117ym LIZIZ() {
        return NotifyHighlightInfo__ProtoDecoder.META;
    }

    public static C2456109d6 LIZ(FlexDataNode dataNode) {
        List<NotifyHighlightContent> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2456109d6 c2456109d6 = new C2456109d6();
        NotifyHighlightInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = NotifyHighlightInfo__ProtoDecoder.meta_high_light_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2456109d6.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = NotifyHighlightInfo__ProtoDecoder.meta_contents;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (c2456109d6.LIZIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c2456109d6;
        }
        c2456109d6.LIZIZ = arrayList;
        return c2456109d6;
    }
}
