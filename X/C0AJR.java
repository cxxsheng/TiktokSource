package X;

import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelExtraInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJR {
    public static InterfaceC21248117ym LIZIZ() {
        return OfficialChannelExtraInfo__ProtoDecoder.META;
    }

    public static C06WB LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C06WB c06wb = new C06WB();
        OfficialChannelExtraInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OfficialChannelExtraInfo__ProtoDecoder.meta_show_start_ts;
        if (dataNode.contains(interfaceC21252217zR)) {
            c06wb.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OfficialChannelExtraInfo__ProtoDecoder.meta_showlist_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c06wb.LJ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OfficialChannelExtraInfo__ProtoDecoder.meta_showlist_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c06wb.LIZLLL = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = OfficialChannelExtraInfo__ProtoDecoder.meta_showlist_schema;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c06wb.LIZIZ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c06wb;
    }
}
