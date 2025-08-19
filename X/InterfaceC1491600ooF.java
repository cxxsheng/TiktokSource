package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ooF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491600ooF extends XBaseResultModel {
    @XBridgeIntEnum(option = {0, 1})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "id_existed", required = true)
    Number getId_existed();

    @XBridgeParamField(isGetter = true, keyPath = "info", required = true)
    Object getInfo();

    @XBridgeIntEnum(option = {0, 1})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "id_existed", required = true)
    void setId_existed(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "info", required = true)
    void setInfo(Object obj);
}
