package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALL {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerSysKickOutContent__ProtoDecoder.META;
    }

    public static LinkerSysKickOutContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerSysKickOutContent linkerSysKickOutContent = new LinkerSysKickOutContent();
        LinkerSysKickOutContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerSysKickOutContent__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerSysKickOutContent.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerSysKickOutContent__ProtoDecoder.meta_toast_msg;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkerSysKickOutContent.LIZLLL = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerSysKickOutContent__ProtoDecoder.meta_kick_out_source;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkerSysKickOutContent.kickOutSource = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerSysKickOutContent__ProtoDecoder.meta_linkmic_id_str;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkerSysKickOutContent.LIZJ = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkerSysKickOutContent__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkerSysKickOutContent.LIZIZ = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkerSysKickOutContent__ProtoDecoder.meta_reason_toast;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkerSysKickOutContent.LJ = (String) dataNode.get(interfaceC21252217zR6);
        }
        return linkerSysKickOutContent;
    }
}
