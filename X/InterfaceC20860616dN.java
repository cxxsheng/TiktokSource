package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.16dN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20860616dN extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "groupInfoList", nestedClassType = InterfaceC20860716dO.class, required = true)
    List<InterfaceC20860716dO> getGroupInfoList();

    @XBridgeParamField(isGetter = false, keyPath = "groupInfoList", nestedClassType = InterfaceC20860716dO.class, required = true)
    void setGroupInfoList(List<? extends InterfaceC20860716dO> list);
}
