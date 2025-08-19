package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.livesdk.message.model.LinkMicPositionListChangeContent;
import com.bytedance.android.livesdk.message.model.LinkMicPositionListChangeContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09W2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09W2 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicPositionListChangeContent__ProtoDecoder.META;
    }

    public static LinkMicPositionListChangeContent LIZ(FlexDataNode dataNode) {
        List<LinkmicPositionItem> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicPositionListChangeContent linkMicPositionListChangeContent = new LinkMicPositionListChangeContent();
        ((ReflectiveFlexDataNode) linkMicPositionListChangeContent.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicPositionListChangeContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicPositionListChangeContent__ProtoDecoder.meta_positions;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (linkMicPositionListChangeContent.positions == null) {
                arrayList = new ArrayList<>();
            }
            return linkMicPositionListChangeContent;
        }
        linkMicPositionListChangeContent.positions = arrayList;
        return linkMicPositionListChangeContent;
    }
}
