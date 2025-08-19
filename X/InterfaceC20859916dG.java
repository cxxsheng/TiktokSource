package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.16dG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20859916dG extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "sendResult", nestedClassType = InterfaceC20860016dH.class, required = true)
    List<InterfaceC20860016dH> getSendResult();

    @XBridgeParamField(isGetter = false, keyPath = "sendResult", nestedClassType = InterfaceC20860016dH.class, required = true)
    void setSendResult(List<? extends InterfaceC20860016dH> list);
}
