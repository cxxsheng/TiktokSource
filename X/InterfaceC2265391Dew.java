package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.1Dew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2265391Dew extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "containerId", required = true)
    String getContainerId();

    @XBridgeParamField(isGetter = true, keyPath = "docId", required = true)
    String getDocId();

    @XBridgeParamField(isGetter = true, keyPath = "itemStatus", required = false)
    Object getItemStatus();

    @XBridgeParamField(isGetter = true, keyPath = "rawData", required = false)
    Object getRawData();

    @XBridgeParamField(isGetter = true, keyPath = "updateLogData", required = false)
    Object getUpdateLogData();
}
