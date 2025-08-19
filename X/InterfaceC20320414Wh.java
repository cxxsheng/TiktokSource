package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.14Wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20320414Wh extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "eduType", required = false)
    String getEduType();

    @XBridgeParamField(isGetter = false, keyPath = "eduType", required = false)
    void setEduType(String str);
}
