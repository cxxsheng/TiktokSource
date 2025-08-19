package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0oyc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498030oyc extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "selectedUserList", primitiveClassType = String.class, required = true)
    List<String> getSelectedUserList();

    @XBridgeParamField(isGetter = false, keyPath = "selectedUserList", primitiveClassType = String.class, required = true)
    void setSelectedUserList(List<String> list);
}
