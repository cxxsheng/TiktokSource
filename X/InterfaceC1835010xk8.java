package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0xk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1835010xk8 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "createSource", required = true)
    String getCreateSource();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "extraDict", required = true)
    String getExtraDict();

    @XBridgeParamField(isGetter = true, keyPath = "groupCreateType", required = true)
    String getGroupCreateType();

    @XBridgeParamField(isGetter = true, keyPath = "groupDesc", required = false)
    String getGroupDesc();

    @XBridgeParamField(isGetter = true, keyPath = "groupIcon", required = false)
    String getGroupIcon();

    @XBridgeParamField(isGetter = true, keyPath = "groupName", required = false)
    String getGroupName();

    @XBridgeParamField(isGetter = true, keyPath = "style", required = true)
    String getStyle();
}
