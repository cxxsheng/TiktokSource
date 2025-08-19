package X;

import com.bytedance.android.livesdk.chatroom.model.interact.ShowGuidelineResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.ShowGuidelineResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267020ARt {
    public static ShowGuidelineResponse LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ShowGuidelineResponse showGuidelineResponse = new ShowGuidelineResponse();
        ((ReflectiveFlexDataNode) showGuidelineResponse.getDataNode()).setupFieldValueMapFrom(dataNode);
        ShowGuidelineResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShowGuidelineResponse__ProtoDecoder.meta_show_guideline_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            showGuidelineResponse.showGuidelineCount = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return showGuidelineResponse;
    }
}
