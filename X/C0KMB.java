package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KMB, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KMB extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    Object getData();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "dataType", required = true)
    @XBridgeStringEnum(option = {"arraybuffer", "base64", "string"})
    String getDataType();

    @XBridgeParamField(isGetter = true, keyPath = "socketTaskID", required = true)
    String getSocketTaskID();
}
