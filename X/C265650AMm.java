package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265650AMm {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerKickOutContent__ProtoDecoder.META;
    }

    public static LinkerKickOutContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerKickOutContent linkerKickOutContent = new LinkerKickOutContent();
        ((ReflectiveFlexDataNode) linkerKickOutContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerKickOutContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerKickOutContent__ProtoDecoder.meta_from_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerKickOutContent.fromUserId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerKickOutContent__ProtoDecoder.meta_paid_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkerKickOutContent.paid_count = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerKickOutContent__ProtoDecoder.meta_link_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkerKickOutContent.link_duration = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerKickOutContent__ProtoDecoder.meta_kick_out_source;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkerKickOutContent.kickOutSource = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkerKickOutContent__ProtoDecoder.meta_from_open_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkerKickOutContent.fromUserOpenId = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkerKickOutContent__ProtoDecoder.meta_switch_to_silence;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkerKickOutContent.switchToSilence = (Boolean) dataNode.get(interfaceC21252217zR6);
        }
        return linkerKickOutContent;
    }
}
