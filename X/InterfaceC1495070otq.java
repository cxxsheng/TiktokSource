package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0otq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495070otq extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "useCache", required = true)
    Number getUseCache();

    @XBridgeParamField(isGetter = false, keyPath = "useCache", required = true)
    void setUseCache(Number number);
}
