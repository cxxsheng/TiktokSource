package X;

import com.bytedance.android.livesdk.message.linker.AnchorLinkmicInfo;
import com.bytedance.android.livesdk.message.linker.AnchorLinkmicInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A7H, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A7H {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorLinkmicInfo__ProtoDecoder.META;
    }

    public static AnchorLinkmicInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AnchorLinkmicInfo anchorLinkmicInfo = new AnchorLinkmicInfo();
        ((ReflectiveFlexDataNode) anchorLinkmicInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        AnchorLinkmicInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorLinkmicInfo__ProtoDecoder.meta_use_backup_stream;
        if (dataNode.contains(interfaceC21252217zR)) {
            anchorLinkmicInfo.isUseBackup = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorLinkmicInfo__ProtoDecoder.meta_linkmic_id_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            anchorLinkmicInfo.linkmicIdStr = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorLinkmicInfo__ProtoDecoder.meta_rtc_ext_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            anchorLinkmicInfo.rtcExtInfo = (String) dataNode.get(interfaceC21252217zR3);
        }
        return anchorLinkmicInfo;
    }
}
