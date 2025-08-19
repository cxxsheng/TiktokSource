package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0xpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1838320xpT extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizExtension", required = false)
    Map<String, Object> getBizExtension();

    @XBridgeParamField(isGetter = true, keyPath = "createSource", required = true)
    String getCreateSource();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "groupCreateType", required = true)
    String getGroupCreateType();

    @XBridgeParamField(isGetter = true, keyPath = "groupDesc", required = false)
    String getGroupDesc();

    @XBridgeParamField(isGetter = true, keyPath = "groupIcon", required = false)
    String getGroupIcon();

    @XBridgeParamField(isGetter = true, keyPath = "groupName", required = false)
    String getGroupName();

    @XBridgeParamField(isGetter = true, keyPath = "uidList", primitiveClassType = String.class, required = true)
    List<String> getUidList();
}
