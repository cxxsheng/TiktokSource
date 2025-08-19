package X;

import com.bytedance.android.livesdk.message.linker.ChangePlayModeData;
import com.bytedance.android.livesdk.message.linker.LinkerChangePlayModeContent;
import com.bytedance.android.livesdk.message.linker.LinkerChangePlayModeContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VD {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerChangePlayModeContent__ProtoDecoder.META;
    }

    public static LinkerChangePlayModeContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerChangePlayModeContent linkerChangePlayModeContent = new LinkerChangePlayModeContent();
        ((ReflectiveFlexDataNode) linkerChangePlayModeContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerChangePlayModeContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerChangePlayModeContent__ProtoDecoder.meta_change_play_mode_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerChangePlayModeContent.changePlayModeData = (ChangePlayModeData) dataNode.get(interfaceC21252217zR);
        }
        return linkerChangePlayModeContent;
    }
}
