package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0ow4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1496450ow4 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "actionList", nestedClassType = InterfaceC1496460ow5.class, required = true)
    List<InterfaceC1496460ow5> getActionList();

    @XBridgeStringEnum(option = {"closed"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "actionType", required = true)
    String getActionType();
}
