package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventureFont;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventureFont__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALO {
    public static InterfaceC21248117ym LIZIZ() {
        return AdventureFont__ProtoDecoder.META;
    }

    public static AdventureFont LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AdventureFont adventureFont = new AdventureFont();
        ((ReflectiveFlexDataNode) adventureFont.getDataNode()).setupFieldValueMapFrom(dataNode);
        AdventureFont__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AdventureFont__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            adventureFont.text = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AdventureFont__ProtoDecoder.meta_color;
        if (dataNode.contains(interfaceC21252217zR2)) {
            adventureFont.color = (String) dataNode.get(interfaceC21252217zR2);
        }
        return adventureFont;
    }
}
