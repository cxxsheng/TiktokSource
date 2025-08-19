package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ggY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1179310ggY extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "patch_data", required = true)
    String getPatchData();

    @XBridgeParamField(isGetter = false, keyPath = "patch_data", required = true)
    void setPatchData(String str);
}
