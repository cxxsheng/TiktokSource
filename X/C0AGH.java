package X;

import com.bytedance.android.livesdk.chatroom.model.DecorationTextAuditResult;
import com.bytedance.android.livesdk.chatroom.model.DecorationTextAuditResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGH {
    public static InterfaceC21248117ym LIZIZ() {
        return DecorationTextAuditResult__ProtoDecoder.META;
    }

    public static DecorationTextAuditResult LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        DecorationTextAuditResult decorationTextAuditResult = new DecorationTextAuditResult();
        ((ReflectiveFlexDataNode) decorationTextAuditResult.getDataNode()).setupFieldValueMapFrom(dataNode);
        DecorationTextAuditResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DecorationTextAuditResult__ProtoDecoder.meta_can_edit;
        if (dataNode.contains(interfaceC21252217zR)) {
            decorationTextAuditResult.isCanEdit = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DecorationTextAuditResult__ProtoDecoder.meta_prompt;
        if (dataNode.contains(interfaceC21252217zR2)) {
            decorationTextAuditResult.prompt = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DecorationTextAuditResult__ProtoDecoder.meta_audit_nopass_warn;
        if (dataNode.contains(interfaceC21252217zR3)) {
            decorationTextAuditResult.auditNotPassWarnText = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = DecorationTextAuditResult__ProtoDecoder.meta_audit_status;
        if (dataNode.contains(interfaceC21252217zR4)) {
            decorationTextAuditResult.auditStatus = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        return decorationTextAuditResult;
    }
}
