package X;

import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_NormalPaidLinkmicMigrateToPlayContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09z8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2592709z8 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_NormalPaidLinkmicMigrateToPlayContent__ProtoDecoder.META;
    }

    public static LinkMicGuideMessage.NormalPaidLinkmicMigrateToPlayContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicGuideMessage.NormalPaidLinkmicMigrateToPlayContent normalPaidLinkmicMigrateToPlayContent = new LinkMicGuideMessage.NormalPaidLinkmicMigrateToPlayContent();
        ((ReflectiveFlexDataNode) normalPaidLinkmicMigrateToPlayContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicGuideMessage_NormalPaidLinkmicMigrateToPlayContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicGuideMessage_NormalPaidLinkmicMigrateToPlayContent__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            normalPaidLinkmicMigrateToPlayContent.toast = (String) dataNode.get(interfaceC21252217zR);
        }
        return normalPaidLinkmicMigrateToPlayContent;
    }
}
