package X;

import com.bytedance.android.livesdk.chatroom.interact.model.LinkmicSetting;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkmicSetting__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A00, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A00 {
    public static LinkmicSetting LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkmicSetting linkmicSetting = new LinkmicSetting();
        ((ReflectiveFlexDataNode) linkmicSetting.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkmicSetting__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkmicSetting__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkmicSetting.content = (LinkmicSetting.SettingContent) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkmicSetting__ProtoDecoder.meta_key;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkmicSetting.key = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkmicSetting__ProtoDecoder.meta_value;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkmicSetting.value = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return linkmicSetting;
    }
}
