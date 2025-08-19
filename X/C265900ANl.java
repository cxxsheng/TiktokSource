package X;

import com.bytedance.android.live.liveinteract.multianchor.model.ListUserContent;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserContent__ProtoDecoder;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicAudienceContent;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicContent;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265900ANl {
    public static InterfaceC21248117ym LIZIZ() {
        return ListUserContent__ProtoDecoder.META;
    }

    public static ListUserContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ListUserContent listUserContent = new ListUserContent();
        ((ReflectiveFlexDataNode) listUserContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        ListUserContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ListUserContent__ProtoDecoder.meta_linkmic_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            listUserContent.linkmicContent = (ListUserLinkmicContent) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ListUserContent__ProtoDecoder.meta_linkmic_audience_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            listUserContent.mLinkmicAudienceContent = (ListUserLinkmicAudienceContent) dataNode.get(interfaceC21252217zR2);
        }
        return listUserContent;
    }
}
