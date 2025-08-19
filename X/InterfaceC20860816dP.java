package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.16dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20860816dP extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationIdList", primitiveClassType = String.class, required = true)
    List<String> getConversationIdList();
}
