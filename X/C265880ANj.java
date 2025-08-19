package X;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkMicIdInfo;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkMicIdInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265880ANj {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorLinkMicIdInfo__ProtoDecoder.META;
    }

    public static AnchorLinkMicIdInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AnchorLinkMicIdInfo anchorLinkMicIdInfo = new AnchorLinkMicIdInfo();
        ((ReflectiveFlexDataNode) anchorLinkMicIdInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        AnchorLinkMicIdInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorLinkMicIdInfo__ProtoDecoder.meta_use_backup_stream;
        if (dataNode.contains(interfaceC21252217zR)) {
            anchorLinkMicIdInfo.useBackupStream = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorLinkMicIdInfo__ProtoDecoder.meta_main_linkmic_id_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            anchorLinkMicIdInfo.mainLinkMicId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorLinkMicIdInfo__ProtoDecoder.meta_backup_linkmic_id_str;
        if (dataNode.contains(interfaceC21252217zR3)) {
            anchorLinkMicIdInfo.backupLinkMicId = (String) dataNode.get(interfaceC21252217zR3);
        }
        return anchorLinkMicIdInfo;
    }
}
