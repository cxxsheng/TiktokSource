package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0m9H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1389320m9H extends XBaseResultModel {
    @XBridgeIntEnum(option = {1, 2, 3})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "publishState", required = true)
    Number getPublishState();

    @XBridgeIntEnum(option = {1, 2, 3})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "publishState", required = true)
    void setPublishState(Number number);
}
