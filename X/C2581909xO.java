package X;

import com.bytedance.android.live.base.model.data.ShareItemStyle;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareResponseData__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09xO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2581909xO {
    public static C2582009xP LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2582009xP c2582009xP = new C2582009xP();
        ItemShareResponseData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ItemShareResponseData__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2582009xP.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ItemShareResponseData__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2582009xP.LIZ = (IText) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ItemShareResponseData__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2582009xP.LIZJ = (IPublicAreaCommon) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ItemShareResponseData__ProtoDecoder.meta_item_style;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2582009xP.LIZIZ = (ShareItemStyle) dataNode.get(interfaceC21252217zR4);
        }
        return c2582009xP;
    }
}
