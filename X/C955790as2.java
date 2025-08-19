package X;

import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin_SuitShopEnterButton__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0as2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955790as2 {
    public static ProfileCustomSkin.SuitShopEnterButton LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileCustomSkin.SuitShopEnterButton suitShopEnterButton = new ProfileCustomSkin.SuitShopEnterButton();
        ProfileCustomSkin_SuitShopEnterButton__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileCustomSkin_SuitShopEnterButton__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            suitShopEnterButton.text = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileCustomSkin_SuitShopEnterButton__ProtoDecoder.meta_text_color;
        if (dataNode.contains(interfaceC21252217zR2)) {
            suitShopEnterButton.color = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileCustomSkin_SuitShopEnterButton__ProtoDecoder.meta_bg_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            suitShopEnterButton.bgColor = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfileCustomSkin_SuitShopEnterButton__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR4)) {
            suitShopEnterButton.schema = (String) dataNode.get(interfaceC21252217zR4);
        }
        return suitShopEnterButton;
    }
}
